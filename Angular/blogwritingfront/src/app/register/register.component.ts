import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Register } from '../models/register';
import { RegisterService } from '../services/register.service';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './register.component.html',
  styleUrl: './register.component.css'
})
export class RegisterComponent {
  reg: Register = new Register()
  blogname = "blogWriting"



  constructor(private rs: RegisterService, private route: ActivatedRoute) {
    this.blogname = route.snapshot.params["blogname"]
  }
  submitdata() {
    this.rs.addem(this.reg).subscribe(data => {
      if (data != null) {
        alert("Registration is successfull")

      }


    })
  }
}

