import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { CarService } from '../../services/car.service';
import { RentalService } from '../../services/rental.service';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-reservation',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './reservation.component.html',
  styleUrl: './reservation.component.css'
})
export class ReservationComponent implements OnInit {
  car: any;
  startDate = '';
  endDate = '';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private carService: CarService,
    private rentalService: RentalService,
    private authService: AuthService
  ) { }

  ngOnInit(): void {
    const carId = this.route.snapshot.paramMap.get('carId');
    if (carId) {
      this.carService.getCarById(+carId).subscribe(data => this.car = data);
    }
  }

  onSubmit() {
    const user = this.authService.getUser();
    if (!user) {
      alert('Please login to make a reservation');
      this.router.navigate(['/login']);
      return;
    }

    const rental = {
      userId: user.id,
      carId: this.car.id,
      startDate: this.startDate,
      endDate: this.endDate
    };

    this.rentalService.createRental(rental).subscribe({
      next: (response) => {
        alert('Reservation created! Proceeding to payment.');
        this.router.navigate(['/payment', response.id]);
      },
      error: (err) => {
        alert('Reservation failed');
        console.error(err);
      }
    });
  }
}
