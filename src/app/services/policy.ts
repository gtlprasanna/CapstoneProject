import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class Policy {

  private apiUrl = 'http://localhost:8080/policies';

  constructor(private http: HttpClient) { }

  getAllPolicies(): Observable<any> {
    return this.http.get(this.apiUrl+'?t='+new Date().getTime());
  }

  addPolicy(policy: any): Observable<any> {
    return this.http.post(this.apiUrl, policy);
  }

  updatePolicy(id: number, policy: any): Observable<any> {
    return this.http.put(this.apiUrl + '/' + id, policy);
  }

  deletePolicy(id: number): Observable<any> {
    return this.http.delete(this.apiUrl + '/' + id, {
      responseType: 'text'
    });
  }
}