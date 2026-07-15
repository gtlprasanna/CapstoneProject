import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import {RouterLink} from '@angular/router';
import { Auth } from '../../services/auth';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class LoginComponent {

  email = '';
  password = '';

  constructor(
    private auth: Auth,
    private router: Router
  ) {}

  login() {

    const data = {
      email: this.email,
      password: this.password
    };

    this.auth.login(data).subscribe({

      next: (response: any) => {
        console.log("login response=",response);
  const data = response.split(':');

  const role = data[0];
  const id = data[1];

  console.log("login response=",response);
  console.log("role=",role);
  console.log("id=",id);
  localStorage.setItem('customerId', id);
  console.log("response=",response);
  console.log("stored customerid=",localStorage.getItem("customerId"));

  if (role === 'ADMIN') {
    this.router.navigate(['/admin']);
  }
  else if (role === 'CUSTOMER') {
    this.router.navigate(['/customers']);
  }
  else if (role === 'CLAIMS_OFFICER') {
    this.router.navigate(['/claims']);
  }
  else {
    alert(response);
  }

},

      error: () => {
        alert("Login Failed");
      }

    });

  }

}