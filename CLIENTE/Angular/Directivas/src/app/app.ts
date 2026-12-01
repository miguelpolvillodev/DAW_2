import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterOutlet } from '@angular/router';
import { Persona } from './model/persona';
import { Articulo } from './articulo/articulo';

@Component({
  selector: 'app-root',
  imports: [FormsModule, RouterOutlet, Articulo],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  protected readonly title = signal('Alta de usuario');

  mensaje: string = '';
  nombre: string = '';
  apellidos: string = '';

  personas: Persona[] = [
    { nombre: 'Miguel', apellidos: 'Polvillo', edad: 27 },
    { nombre: 'Pablo', apellidos: 'Atalao', edad: 20 },
  ];

  darAlta() {
    if (this.nombre != '') {
      this.mensaje = 'Alta correcta del usuario ' + this.nombre;
    }
  }

  mayores30(): Persona[] {
    return this.personas.filter((p) => p.edad >= 30);
  }

  mensajeBoton: string = 'No ha seleccionado ningún botón';
  botones(evento: any) {
    if (evento.target.value == 'A') {
      this.mensajeBoton = 'Ha pulsado el boton A';
    }else if (evento.target.value == 'B'){
      this.mensajeBoton = 'Ha pulsado el boton B';
    }else if (evento.target.value == 'C'){
      this.mensajeBoton = 'Ha pulsado el boton C';
    }
    
  }
}
