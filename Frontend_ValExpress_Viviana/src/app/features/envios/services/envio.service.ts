import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Envio} from '../interfaces/envio';
@Injectable({providedIn:'root'})
export class EnvioService {
 url='/api/envios';
 constructor(private http:HttpClient){}
 listar(){return this.http.get<Envio[]>(this.url);}
 registrar(e:Envio){return this.http.post(this.url,e);}
 editar(e:Envio){return this.http.put(`${this.url}/${e.id}`,e);}
 estado(e:Envio){return this.http.patch(`${this.url}/${e.id}/${e.activo?'eliminar':'restaurar'}`,{});}
 importar(f:File){const data=new FormData();data.append('archivo',f);return this.http.post(this.url+'/importar',data);}
}
