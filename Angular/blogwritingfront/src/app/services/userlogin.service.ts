import { Injectable } from '@angular/core';
import url from './serverurl';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { UserLogin } from '../models/user-login';
@Injectable({
  providedIn: 'root'
})
export class UserLoginService {

  constructor(private http: HttpClient) { }
  getallemps(): Observable<UserLogin[]> {
    return this.http.get<UserLogin[]>(url + "/userlogin")
  }
  addem(ad: UserLogin): Observable<UserLogin> {
    return this.http.post<UserLogin>(url + "/userlogin", ad)
  }
  del(id: any): Observable<any> {
    return this.http.delete(url + "/userlogin/+id")
  }
  update(id: any, ad: UserLogin): Observable<UserLogin> {
    return this.http.put<UserLogin>(url + "/userlogin/" + id, ad)
  }
  search(id: any): Observable<UserLogin> {
    return this.http.get<UserLogin>(url + "/userlogin/" + id)
  }

}
