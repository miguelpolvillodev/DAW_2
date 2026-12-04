import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterOutlet } from '@angular/router';
import { ComponenteHijo } from './componente-hijo/componente-hijo';

@Component({
  selector: 'app-root',
  imports: [FormsModule, RouterOutlet, ComponenteHijo],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('Componentes');

  nombre: string = "Miguel";
  nota: number = 10;

  nombreIn: string = "";
  notaIn: number | null = null;;

  nombreHijo: string = "";
  notaHijo: number | null = null;

  recibirNombre(valor: string){
    this.nombre= valor;
  }
  recibirNota(valor: number){
this.nota  = valor;
  }

  cambiarNombre(evento:any){
    this.nombre = this.nombreIn;
  }

  cambiarNota(evento:any){
    if(this.notaIn != null){
    this.nota = this.notaIn;
    }
  }
}
