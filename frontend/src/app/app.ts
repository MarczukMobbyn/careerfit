import { Component, signal, inject } from '@angular/core';
import {FormsModule} from '@angular/forms';
import {AnalysisApiService, AnalysisDetailsResponse,AnalysisPageResponse} from './analysis-api.service';
import {finalize, switchMap} from 'rxjs';
import {DatePipe} from '@angular/common';


@Component({
  imports: [FormsModule, DatePipe],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
  standalone: true
})
export class App {
  private readonly analysisApi = inject(AnalysisApiService);
  cvText = "";
  jobOfferText = "";
  isLoading = signal(false);
  errorMessage = signal('');
  analysis: AnalysisDetailsResponse | null = null;
  activeTab = signal<'analysis' | 'history'>('analysis');
  history = signal<AnalysisPageResponse | null>(null);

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

  loadHistory(page: number = 0): void {
    if (this.isLoading()) {
      return;
    }

    this.activeTab.set('history');
    this.isLoading.set(true);
    this.errorMessage.set('');

    this.analysisApi.findAll(page, 10)
      .pipe(
        finalize(() => this.isLoading.set(false))
      )
      .subscribe({
        next: (response) => {
          this.history.set(response);
        },
        error: () => {
          this.errorMessage.set(
            'Nie udało się pobrać historii analiz.'
          );
        }
      });
  }

  openAnalysis(id: string): void {
    if (this.isLoading()) {
      return;
    }

    this.isLoading.set(true);
    this.errorMessage.set('');

    this.analysisApi.findById(id)
      .pipe(
        finalize(() => this.isLoading.set(false))
      )
      .subscribe({
        next: (details) => {
          this.analysis = details;
          this.cvText = details.cvText;
          this.jobOfferText = details.jobDescription;
          this.activeTab.set('analysis');
        },
        error: () => {
          this.errorMessage.set(
            'Nie udało się otworzyć analizy.'
          );
        }
      });
  }

  deleteAnalysis(id: string): void {
    if (this.isLoading()) {
      return;
    }

    if (!confirm('Czy na pewno chcesz usunąć tę analizę?')) {
      return;
    }

    const currentPage = this.history()?.page ?? 0;
    const itemsCount = this.history()?.content.length ?? 0;

    const targetPage =
      itemsCount === 1 && currentPage > 0
        ? currentPage - 1
        : currentPage;

    this.isLoading.set(true);
    this.errorMessage.set('');

    this.analysisApi.deleteById(id)
      .pipe(
        switchMap(() => {
          if (this.analysis?.id === id) {
            this.analysis = null;
            this.cvText = '';
            this.jobOfferText = '';
          }

          return this.analysisApi.findAll(targetPage, 10);
        }),
        finalize(() => this.isLoading.set(false))
      )
      .subscribe({
        next: (response) => {
          this.history.set(response);
        },
        error: () => {
          this.errorMessage.set(
            'Nie udało się usunąć analizy lub odświeżyć historii.'
          );
        }
      });
  }
}
