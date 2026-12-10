import {inject, Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';

export interface CreateAnalysisRequest {
  cvText: string;
  jobOfferText: string;
}

export interface AnalysisResponse {
  id: string;
  cvText: string;
}

export interface RequirementMatch{
  requirement: string;
  offerEvidence: string;
  required: boolean;
  status: 'MATCHED' | 'UNCERTAIN' | 'NOT_FOUND';
  cvEvidence: string;
  explanation: string;
}

export interface AnalysisReportResponse {
  coverageScore: number;
  requirements: RequirementMatch[];
  suggestions: string[];
}

export interface AnalysisDetailsResponse {
  id: string;
  cvText: string;
  jobDescription: string;
  createdAt: string;
  report: AnalysisReportResponse;
}

@Injectable({
  providedIn: 'root'
})
export class AnalysisApiService {
  private readonly http = inject(HttpClient);

  createAnalysis(request: CreateAnalysisRequest): Observable<AnalysisResponse> {
    return this.http.post<AnalysisResponse>('/api/analysis', request);
  }

  findById(id: string): Observable<AnalysisDetailsResponse> {
    return this.http.get<AnalysisDetailsResponse>(`/api/analysis/${id}`);
  }
}
