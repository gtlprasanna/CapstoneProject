import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Policy } from '../../services/policy';
import { ClaimService } from '../../services/claim';

@Component({
  selector: 'app-view-policies',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './view-policies.html',
  styleUrl: './view-policies.css'
})
export class ViewPoliciesComponent implements OnInit {

  policies: any[] = [];

  constructor(
    private policyService: Policy,
    private claimService: ClaimService
  ) {}

  ngOnInit(): void {
    this.loadPolicies();
  }

  loadPolicies() {
  this.policyService.getAllPolicies().subscribe({
    next: (data) => {
      console.log(data);
      this.policies = data;
      console.log(data[0]);
      console.log(data[0].policyNumber);
    },
    error: (err) => {
      console.log(err);
    }
  });
}


  submitClaim(policy: any) {

  const customerId = Number(localStorage.getItem('customerId'));

  const claim = {

    claimAmount: policy.coverageAmount,

    claimReason: 'Customer Claim',

    claimDate: new Date().toISOString().split('T')[0],

    status: 'PENDING',

    customer: {
      id: customerId
    },

    policy: {
      policyId: policy.policyId
    }

  };

  this.claimService.submitClaim(claim).subscribe({

    next: () => {
      alert('Claim Submitted Successfully');
    },

    error: (err) => {
      console.log(err);
      alert('Failed to submit claim');
    }

  });

}

}
