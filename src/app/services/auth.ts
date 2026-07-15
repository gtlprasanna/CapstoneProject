import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class Auth {

  private apiUrl = 'http://localhost:8080/auth';

  constructor(private http: HttpClient) { }

  login(data: any): Observable<string> {
    return this.http.post(this.apiUrl + '/login', data, {
      responseType: 'text'
    });
  }

  register(data: any): Observable<string> {
    return this.http.post(this.apiUrl + '/register', data, {
      responseType: 'text'
    });
  }
}