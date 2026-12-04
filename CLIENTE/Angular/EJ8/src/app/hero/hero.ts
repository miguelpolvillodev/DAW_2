import { Component } from '@angular/core';

@Component({
  imports: [],
  selector: 'app-hero',
  styleUrl: './hero.css',
  templateUrl: './hero.html',
})
export class Hero {

  nombre: string = "Hulk";
  edad: number = 32;
  

  cambiarNombre(){
    this.nombre = "Spiderman"
  }

  cambiarEdad(){
    this.edad = 18;
  }
}
