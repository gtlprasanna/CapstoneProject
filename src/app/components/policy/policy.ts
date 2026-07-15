import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';

import { Policy } from '../../services/policy';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-policy',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './policy.html',
  styleUrl: './policy.css'
})
export class PolicyComponent implements OnInit {

  policies: any[] = [];

  policy={
    policyId:0,
    policyNumber:'',
    policyName:'',
    coverageAmount:0,
    premium:0,
    startDate:'',
    endDate:'',
    description:''
  };

  constructor(private policyService: Policy) { }

  ngOnInit(): void {
    this.loadPolicies();
  }

  loadPolicies() {
    this.policyService.getAllPolicies().subscribe({
      next: (data) => {
        this.policies = [...data];
      },
      error: (err) => {
      console.log(err);
      }
    });
  }

  addPolicy() {

  if (this.policy.policyId > 0) {

    this.policyService.updatePolicy(this.policy.policyId, this.policy).subscribe({

      next: () => {
        alert("Policy Updated Successfully");
        this.resetForm();
        this.loadPolicies();
      },

      error: (err) => {
        console.log(err);
        alert("Failed to update policy");
      }

    });

  } else {

    this.policyService.addPolicy(this.policy).subscribe({

      next: () => {
        alert("Policy Added Successfully");
        this.resetForm();
        this.loadPolicies();
      },

      error: (err) => {
        console.log(err);
        alert("Failed to add policy");
      }

    });

  }

}

  resetForm() {

  this.policy = {
    policyId: 0,
    policyNumber: '',
    policyName: '',
    coverageAmount: 0,
    premium: 0,
    startDate: '',
    endDate: '',
    description: ''
  };

}


  editPolicy(p: any) {

  this.policy = {
    policyId: p.policyId,
    policyNumber: p.policyNumber,
    policyName: p.policyName,
    coverageAmount: p.coverageAmount,
    premium: p.premium,
    startDate: p.startDate,
    endDate: p.endDate,
    description: p.description
  };

}



}
