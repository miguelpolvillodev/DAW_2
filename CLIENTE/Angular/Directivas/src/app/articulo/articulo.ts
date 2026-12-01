import { Component } from '@angular/core';
import { IArticulo } from './model/IArticulo';
import { FormsModule } from '@angular/forms';
@Component({
  imports: [FormsModule],
  selector: 'app-articulo',
  styleUrl: './articulo.css',
  templateUrl: './articulo.html',
})
export class Articulo {
  articulos: IArticulo[] = [
    {nombre: "Pan", precio: 2.2, unidades: 3},
    {nombre: "Carne", precio: 5.5, unidades: 10},
    {nombre: "Donuts", precio: 3.1, unidades: 20},
  ]

  
  nombre: string = "";
  precio:number = 0;
  unidades:number = 0;

  crearArticulo(){
    let articuloNuevo: IArticulo = {nombre: this.nombre, precio: this.precio, unidades: this.unidades}
    this.articulos.push(articuloNuevo);
  }
}
