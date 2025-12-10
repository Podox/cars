import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { PaymentService } from '../../services/payment.service';

@Component({
  selector: 'app-payment',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './payment.component.html',
  styleUrl: './payment.component.css'
})
export class PaymentComponent implements OnInit {
  reservationId: string | null = null;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private paymentService: PaymentService
  ) { }

  ngOnInit(): void {
    this.reservationId = this.route.snapshot.paramMap.get('reservationId');
  }

  onSubmit() {
    if (!this.reservationId) return;

    const payment = {
      rentalId: +this.reservationId,
      amount: 100 // Mock amount
    };

    this.paymentService.processPayment(payment).subscribe({
      next: () => {
        alert('Payment successful!');
        this.router.navigate(['/profile']);
      },
      error: (err) => {
        alert('Payment failed');
        console.error(err);
      }
    });
  }
}
