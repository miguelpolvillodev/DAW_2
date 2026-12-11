import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { Observable } from 'rxjs';
import { PlanetList, Result } from '../model/planet';

@Service()
export class PlanetasService {

    private http = inject(HttpClient);

    private url = 'https://swapi.dev/api/planets/?page=1'

    getPlanets(): Observable<PlanetList> {
        return this.http.get<PlanetList>(this.url);
    }

    getPlanet1(): Observable<Result>{
        return this.http.get<Result>('https://swapi.dev/api/planets/1/');
    }

}
