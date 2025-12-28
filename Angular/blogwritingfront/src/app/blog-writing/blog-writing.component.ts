import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-blog-writing',
  templateUrl: './blog-writing.component.html',
  styleUrls: ['./blog-writing.component.css']
})
export class BlogWritingComponent {
  blogForm: FormGroup;

  constructor(private fb: FormBuilder) {
    this.blogForm = this.fb.group({
      title: ['', Validators.required],
      date: [new Date().toISOString().substring(0, 10), Validators.required],
      content: ['', Validators.required]
    });
  }

  onSubmit(): void {
    if (this.blogForm.valid) {
      const blogData = this.blogForm.value;
      console.log('Blog submitted:', blogData);
      alert('Blog submitted successfully!');
      // Reset form (preserving today's date)
      this.blogForm.reset({
        date: new Date().toISOString().substring(0, 10)
      });
    } else {
      alert('Please fill in all the fields.');
    }
  }
}
