import { Component, inject } from '@angular/core';
import { PlanetasService } from '../services/planetas-service';
import { PlanetList, Result } from '../model/planet';
import { Observable } from 'rxjs';
import { AsyncPipe } from '@angular/common';


@Component({
  imports: [AsyncPipe],
  selector: 'app-planet-detail',
  styleUrl: './planet-detail.css',
  templateUrl: './planet-detail.html',
})
export class PlanetDetail {

  private planetasService = inject(PlanetasService);

  planetasDetalle$: Observable<Result> = 
  this.planetasService.getPlanet1();
}
