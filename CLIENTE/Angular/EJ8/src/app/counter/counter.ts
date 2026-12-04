import { Component } from '@angular/core';

@Component({
  imports: [],
  selector: 'app-counter',
  styleUrl: './counter.css',
  templateUrl: './counter.html',
})
export class Counter {
  counter: number = 10;

  sumar(){
    this.counter++;
  }
  restar(){
    this.counter--;
  }
  reset(){
    this.counter = 10;
  }
}
