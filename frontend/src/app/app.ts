import { Component, signal, inject } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import {FormsModule} from '@angular/forms';
import {AnalysisApiService, AnalysisDetailsResponse} from './analysis-api.service';
import {finalize, switchMap} from 'rxjs';

@Component({
  imports: [FormsModule],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  private readonly analysisApi = inject(AnalysisApiService);
  cvText = "";
  jobOfferText = "";
  isLoading = signal(false);
  errorMessage = signal('');

  analysis: AnalysisDetailsResponse | null = null;

  analyze(): void {
    if (this.isLoading()) {
      return;
    }

    this.errorMessage.set('');

    if (!this.cvText.trim() || !this.jobOfferText.trim()) {
      this.errorMessage.set('Wypełnij CV i ofertę pracy.');
      return;
    }

    this.isLoading.set(true);
    this.analysis = null;

    //dane z formularza
    const request = {
      cvText: this.cvText,
      jobOfferText: this.jobOfferText
    };

    this.analysisApi.createAnalysis(request) //przygotuj POST
      .pipe(
        switchMap(createdAnalysis => {
          //po odpowiedzi POST pobierz szczegóły po ID
          return this.analysisApi.findById(createdAnalysis.id);
        }),
        finalize(() => {
          this.isLoading.set(false);
        })
      )
      .subscribe({
        next: (details) => {
          //zachowaj odpowiedź GET w komponencie
          this.analysis = details;
          console.log('Pobrana analiza:', details);
        },
        error: (error) => {
          this.errorMessage.set(
            'Nie udało się wykonać analizy. Sprawdź, czy backend jest uruchomiony.'
          );

          console.error('Nie udało się wykonać analizy:', error);
        }
      });
  }
}
