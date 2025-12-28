import { Injectable } from '@angular/core';
import url from './serverurl';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ContactUs } from '../models/contact-us';
@Injectable({
  providedIn: 'root'
})
export class ContactUsService {

  constructor(private http: HttpClient) { }
  getallemps(): Observable<ContactUs[]> {
    return this.http.get<ContactUs[]>(url + "/contactus")
  }
  addem(ad: ContactUs): Observable<ContactUs> {
    return this.http.post<ContactUs>(url + "/contactus", ad)
  }
  del(id: any): Observable<any> {
    return this.http.delete(url + "/contactus/+id")
  }
  update(id: any, ad: ContactUs): Observable<ContactUs> {
    return this.http.put<ContactUs>(url + "/contactus/" + id, ad)
  }
  search(id: any): Observable<ContactUs> {
    return this.http.get<ContactUs>(url + "/contactus/" + id)
  }
  
}
