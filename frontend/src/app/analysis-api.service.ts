import {inject, Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';

export interface CreateAnalysisRequest {
  cvText: string;
  jobOfferText: string;
}

export interface AnalysisResponse {
  id: string;
  createdAt: string;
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
  coverageScore: number | null;
  requirements: RequirementMatch[];
  suggestions: string[];
}

export interface AnalysisDetailsResponse {
  id: string;
  cvText: string;
  jobDescription: string;
  createdAt: string;
  report: AnalysisReportResponse | null;
}

export interface AnalysisPageResponse {
  content: AnalysisResponse[];
  page: number;
  size: number;
  totalElements: number;
  totalPages: number;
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

  findAll(page: number = 0, size: number = 10): Observable<AnalysisPageResponse> {
    return this.http.get<AnalysisPageResponse>(`/api/analysis?page=${page}&size=${size}`);
  }

  deleteById(id: string): Observable<void> {
    return this.http.delete<void>(`/api/analysis/${id}`);
  }
}
