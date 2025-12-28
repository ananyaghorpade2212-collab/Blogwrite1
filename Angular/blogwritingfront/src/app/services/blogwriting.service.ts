import { Injectable } from '@angular/core';
import url from './serverurl';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { BlogWriting } from '../models/blog-writing';
@Injectable({
  providedIn: 'root'
})
export class BlogWritingService {

  constructor(private http: HttpClient) { }
  getallemps(): Observable<BlogWriting[]> {
    return this.http.get<BlogWriting[]>(url + "/blogwriting")
  }
  addem(ad: BlogWriting): Observable<BlogWriting> {
    return this.http.post<BlogWriting>(url + "blogwriting", ad)
  }
  del(id: any): Observable<any> {
    return this.http.delete(url + "/blogwriting/+id")
  }
  update(id: any, ad: BlogWriting): Observable<BlogWriting> {
    return this.http.put<BlogWriting>(url + "/blogwriting/" + id, ad)
  }
  search(id: any): Observable<BlogWriting> {
    return this.http.get<BlogWriting>(url + "/BlogWriting/" + id)
  }
  
}
