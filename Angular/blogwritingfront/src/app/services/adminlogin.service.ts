import { Injectable } from '@angular/core';
import url from './serverurl';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AdminLogin } from '../models/admin-login';
@Injectable({
  providedIn: 'root'
})
export class AdminloginService {

  constructor(private http: HttpClient) { }
  getallemps(): Observable<AdminLogin[]> {
    return this.http.get<AdminLogin[]>(url + "/adminlogin")
  }
  addem(ad: AdminLogin): Observable<AdminLogin> {
    return this.http.post<AdminLogin>(url + "/adminlogin", ad)
  }
  del(id: any): Observable<any> {
    return this.http.delete(url + "/adminlogin/+id")
  }
  update(id: any, ad: AdminLogin): Observable<AdminLogin> {
    return this.http.put<AdminLogin>(url + "/adminlogin/" + id, ad)
  }
  search(id: any): Observable<AdminLogin> {
    return this.http.get<AdminLogin>(url + "/adminlogin/" + id)
  }
  login(em: any, ps: any):Observable<AdminLogin[]>
  {
    return this.http.get<AdminLogin[]>(url + "/adminlogin/" + em+ "/" + "ps")
  }
}
