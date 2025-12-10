import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PaymentService {
  private apiUrl = 'http://localhost:8088/api/payments'; // API Gateway URL

  constructor(private http: HttpClient) { }

  processPayment(payment: any): Observable<any> {
    return this.http.post(this.apiUrl, payment);
  }
}
