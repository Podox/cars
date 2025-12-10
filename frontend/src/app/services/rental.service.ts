import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class RentalService {
  private apiUrl = 'http://localhost:8088/api/rentals'; // API Gateway URL

  constructor(private http: HttpClient) { }

  createRental(rental: any): Observable<any> {
    return this.http.post(this.apiUrl, rental);
  }

  getRentalsByUserId(userId: number): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/user/${userId}`);
  }
}
