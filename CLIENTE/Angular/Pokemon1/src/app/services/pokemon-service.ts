import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { PokemonList } from '../model/PokemonList';

@Service()
export class PokemonService {

    private apiUrl = 'https://pokeapi.co/api/v2/pokemon?offset=10&limit=20';
    private http = inject(HttpClient);

    getPokemonList(){
        return this.http.get<PokemonList>(this.apiUrl);
    }
}
