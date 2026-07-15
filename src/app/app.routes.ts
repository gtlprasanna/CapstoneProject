import { Routes } from '@angular/router';

import { LoginComponent } from './components/login/login';
import {RegisterComponent} from './components/register/register';
import { AdminDashboardComponent } from './components/admin-dashboard/admin-dashboard';
import { PolicyComponent } from './components/policy/policy';
import { CustomerComponent } from './components/customer/customer';
import { ClaimComponent } from './components/claim/claim';
import {ViewPoliciesComponent} from './components/view-policies/view-policies';

export const routes: Routes = [

  { path: '', component: LoginComponent },

  {path: 'register', component: RegisterComponent},

  { path: 'admin', component: AdminDashboardComponent },

  { path: 'policies', component: PolicyComponent },

  { path: 'customers', component: CustomerComponent },

  { path: 'claims', component: ClaimComponent },

  { path: 'view-policies', component: ViewPoliciesComponent}

];