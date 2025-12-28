import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { AdminLogin } from '../models/admin-login';
import { AdminloginService } from '../services/adminlogin.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-admin-login',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './admin-login.component.html',
  styleUrl: './admin-login.component.css'
})
export class AdminLoginComponent {
adm:AdminLogin=new AdminLogin()
constructor(private ads:AdminloginService ,private router:Router)
{

}
submitdata()
{
  this.ads.login(this.adm.emailid,this.adm.password).subscribe(data=>{
    if(data.length>0)
    {
alert("Admin login successful")
localStorage.setItem("aemailid",this.adm.emailid)
this.router.navigate(["/"])
    }
  })
}
}
