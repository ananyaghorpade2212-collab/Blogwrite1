import { Component } from '@angular/core';
import { Register } from '../models/register';
import { FormsModule } from '@angular/forms';
import { RegisterService } from '../services/register.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-userlogin',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './userlogin.component.html',
  styleUrl: './userlogin.component.css'
})
export class UserloginComponent {
  reg:Register=new Register()
  constructor(private rs:RegisterService,private router:Router)
  {

  }
submitdata()
{
this.rs.login(this.reg.emailid,this.reg.password).subscribe(data=>{
  if(data.length>0)
  {
    alert("Login Successful")
    localStorage.setItem("semailid",this.reg.emailid)
    localStorage.setItem("sname",data[0].name)
    this.router.navigate(["/"])
  }
  else
    alert("Invalid email id or password")
})
}

}
