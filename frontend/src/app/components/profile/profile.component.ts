import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AuthService } from '../../services/auth.service';
import { RentalService } from '../../services/rental.service';

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './profile.component.html',
  styleUrl: './profile.component.css'
})
export class ProfileComponent implements OnInit {
  user: any;
  rentals: any[] = [];

  constructor(
    private authService: AuthService,
    private rentalService: RentalService
  ) { }

  ngOnInit(): void {
    this.user = this.authService.getUser();
    if (this.user) {
      this.rentalService.getRentalsByUserId(this.user.id).subscribe({
        next: (data) => {
          this.rentals = data;
        },
        error: (err) => {
          console.error('Error fetching rentals', err);
        }
      });
    }
  }
}
