import { AsyncPipe } from '@angular/common';
import { Component, inject } from '@angular/core';
import { PlanetList } from '../model/planet';
import { PlanetasService } from '../services/planetas-service';
import { Observable } from 'rxjs';

@Component({
  imports: [AsyncPipe],
  selector: 'app-planet-list',
  styleUrl: './planet-list.css',
  templateUrl: './planet-list.html',
})
export class PlanetListComponent {

  private planetasService = inject(PlanetasService);

  planetas$: Observable<PlanetList> = 
  this.planetasService.getPlanets();

  
}
