import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ClaimService {

  private apiUrl = 'http://localhost:8080/claims';

  constructor(private http: HttpClient) { }

  getAllClaims(): Observable<any> {
    return this.http.get(this.apiUrl);
  }

  submitClaim(claim: any): Observable<any> {
    return this.http.post(this.apiUrl, claim);
  }

  getCustomerClaims(customerId: number): Observable<any> {
    return this.http.get(`${this.apiUrl}/customer/${customerId}`);
  }

  updateClaimStatus(id: number, status: string): Observable<any> {
    return this.http.put(`${this.apiUrl}/${id}/${status}`, {});
  }

  getClaimsByCustomer(customerId: number) {
  return this.http.get<any[]>(
    `http://localhost:8080/claims/customer/${customerId}`
  );
}
}