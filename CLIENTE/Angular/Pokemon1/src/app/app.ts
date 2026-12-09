import { Component, OnInit } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Observable } from 'rxjs';
import { PokemonService } from './services/pokemon-service';
import { PokemonList } from './model/PokemonList';
import { AsyncPipe } from '@angular/common';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, AsyncPipe],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {

  pokemonList$= new Observable<PokemonList>();
  constructor(private pokemonService:PokemonService){}

  ngOnInit(): void {
    this.pokemonList$ = this.pokemonService.getPokemonList();
  }

}
