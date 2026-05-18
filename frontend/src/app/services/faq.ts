import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import {Article} from '../model/article';


@Injectable({
  providedIn: 'root'
})
export class FaqService {
  private apiUrl = 'http://localhost:8080/api/faq';

  constructor(private http: HttpClient) { }

  getArticles(lang: string): Observable<Article[]> {
    return this.http.get<Article[]>(`${this.apiUrl}?lang=${lang}`);
  }
}
