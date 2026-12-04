import { Component, EventEmitter, Input, Output } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  imports: [FormsModule],
  selector: 'app-componente-hijo',
  styleUrl: './componente-hijo.css',
  templateUrl: './componente-hijo.html',
})
export class ComponenteHijo {

  @Input()
  nombrePadre: string = "";

  @Input()
  notaPadre: number | null = null;

  @Output()
  enviadoNombre = new EventEmitter<string>();

  @Output()
  enviadoNota = new EventEmitter<number>();


  nombreInHijo: string = "";
  notaInHijo: number | null = null;

   enviarNombre(evento:any){
    this.enviadoNombre.emit(this.nombreInHijo);
  }

  enviarNota(evento:any){
    if(this.notaInHijo != null){
    this.enviadoNota.emit(this.notaInHijo);
    }
  }
}
