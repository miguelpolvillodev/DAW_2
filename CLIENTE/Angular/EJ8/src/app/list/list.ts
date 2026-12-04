import { Component } from '@angular/core';

@Component({
  imports: [],
  selector: 'app-list',
  styleUrl: './list.css',
  templateUrl: './list.html',
})
export class List {
  arrayHeroes: string[] = ['Capitán América', 'Spiderman', 'Thor', 'Linterna Verde'];

  mensaje: string = 'No se ha borrado nada';
  borrado: string | undefined = '';
  
  borrarUltimo() {
    if (this.arrayHeroes.length > 0) {
      this.borrado = this.arrayHeroes.pop();
      this.mensaje = `Se ha borrado ${this.borrado}`;
    } else {
      this.mensaje = 'No quedan héroes que borrar';
    }
  }
}
