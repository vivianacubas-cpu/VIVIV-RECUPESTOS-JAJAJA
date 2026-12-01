import {Component,OnInit} from '@angular/core';
import {CommonModule} from '@angular/common';
import {FormsModule,NgForm} from '@angular/forms';
import {EnvioService} from '../services/envio.service';
import {Envio} from '../interfaces/envio';
@Component({selector:'app-envios',standalone:true,imports:[CommonModule,FormsModule],templateUrl:'./envios.page.html'})
export class EnviosPage implements OnInit {
 lista:Envio[]=[]; buscar=''; ubicacion=''; get filtrados(){return this.lista.filter(e=>[e.codigo,e.destinatario,e.documento].join(' ').toLowerCase().includes(this.buscar.toLowerCase()) && [e.departamento,e.provincia,e.distrito].join(' ').toLowerCase().includes(this.ubicacion.toLowerCase()));} mensaje='';
 nuevo():Envio{return {codigo: '',remitente: '',destinatario: '',documento: '',telefono: '',peso : 1,tipoServicio: 'Normal',departamento: '',provincia: '',distrito: '',direccion: '',estadoEnvio: 'Pendiente',activo:true};}
 e=this.nuevo();
 constructor(public s:EnvioService){}
 ngOnInit(){this.cargar();}
 cargar(){this.s.listar().subscribe({next:r=>this.lista=r,error:()=>this.mensaje='Error al conectar con el backend'});}
 guardar(f:NgForm){if(f.invalid)return;const req=this.e.id?this.s.editar(this.e):this.s.registrar(this.e);req.subscribe({next:()=>{this.e=this.nuevo();f.resetForm(this.e);this.mensaje='Guardado';this.cargar();},error:()=>this.mensaje='No se pudo guardar. Revisa los datos o código duplicado.'});}
 editar(e:Envio){this.e={...e};}
 cambiar(e:Envio){this.s.estado(e).subscribe({next:()=>this.cargar(),error:()=>this.mensaje='Error al cambiar estado'});}
 importar(event:Event){const f=(event.target as HTMLInputElement).files?.[0];if(f)this.s.importar(f).subscribe({next:()=>{this.mensaje='CSV importado';this.cargar();},error:()=>this.mensaje='CSV invalido o código duplicado'});}
}
