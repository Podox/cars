import { Routes } from '@angular/router';
import { HomeComponent } from './components/home/home.component';
import { LoginComponent } from './components/login/login.component';
import { RegisterComponent } from './components/register/register.component';
import { CarListComponent } from './components/car-list/car-list.component';
import { ReservationComponent } from './components/reservation/reservation.component';
import { PaymentComponent } from './components/payment/payment.component';
import { ProfileComponent } from './components/profile/profile.component';

export const routes: Routes = [
    { path: '', component: HomeComponent },
    { path: 'login', component: LoginComponent },
    { path: 'register', component: RegisterComponent },
    { path: 'cars', component: CarListComponent },
    { path: 'reservation/:carId', component: ReservationComponent },
    { path: 'payment/:reservationId', component: PaymentComponent },
    { path: 'profile', component: ProfileComponent },
    { path: '**', redirectTo: '' }
];
