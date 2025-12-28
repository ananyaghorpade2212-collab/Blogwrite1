import { Routes } from "@angular/router";
import { HomeComponent } from "./home/home.component";
import { BlogWritingComponent } from "./blog-writing/blog-writing.component";
import { RegisterComponent } from "./register/register.component";
import { ContactUsComponent } from "./contact-us/contact-us.component";
import { UserProfileComponent } from "./user-profile/user-profile.component";
import { AdminLoginComponent } from "./admin-login/admin-login.component";
import { NavbarComponent } from "./navbar/navbar.component";
import { UserloginComponent } from "./userlogin/userlogin.component";


export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'register', component: RegisterComponent },
  { path: 'blogwriting', component: BlogWritingComponent },
  { path: 'contactus', component: ContactUsComponent },
  { path: 'userprofile', component: UserProfileComponent },
  { path: 'adminlogin', component: AdminLoginComponent },
  { path: 'userlogin', component: UserloginComponent }


];