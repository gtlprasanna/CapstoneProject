import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ClaimService } from '../../services/claim';

@Component({
  selector: 'app-claim',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './claim.html',
  styleUrls: ['./claim.css']
})
export class ClaimComponent implements OnInit {

  claims: any[] = [];

  claim = {
    customerId: '',
    claimAmount: '',
    claimReason: '',
    claimDate: ''
  };

  constructor(private claimService: ClaimService) {}


ngOnInit() {
  this.loadClaims();
}

loadClaims() {
  const customerId = Number(localStorage.getItem('customerId'));

  this.claimService.getClaimsByCustomer(customerId).subscribe({
    next: (data) => {
      console.log("customer id",customerId);
      console.log("ckaims",data);
      this.claims = data;
    },
    error: (err) => {
      console.log(err);
    }
  });
}


  submitClaim() {
    this.claimService.submitClaim(this.claim).subscribe(() => {
      alert('Claim Submitted Successfully');
      this.loadClaims();

      this.claim = {
        customerId: '',
        claimAmount: '',
        claimReason: '',
        claimDate: ''
      };
    });
  }
}
