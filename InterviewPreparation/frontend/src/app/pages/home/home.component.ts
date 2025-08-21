import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';

@Component({
	selector: 'app-home',
	standalone: true,
	imports: [RouterLink, MatCardModule, MatButtonModule],
	template: `
	  <div class="grid">
	    <mat-card class="card">
	      <mat-card-title>Hello API</mat-card-title>
	      <mat-card-content>Test the basic Hello endpoints.</mat-card-content>
	      <button mat-raised-button color="primary" [routerLink]="['/hello']">Open</button>
	    </mat-card>
	    <mat-card class="card">
	      <mat-card-title>Java</mat-card-title>
	      <mat-card-content>Java concepts with examples.</mat-card-content>
	      <button mat-raised-button color="primary" [routerLink]="['/java']">Open</button>
	    </mat-card>
	    <mat-card class="card">
	      <mat-card-title>OOPs</mat-card-title>
	      <mat-card-content>Object-oriented concepts and demos.</mat-card-content>
	      <button mat-raised-button color="primary" [routerLink]="['/oops']">Open</button>
	    </mat-card>
	    <mat-card class="card">
	      <mat-card-title>Threads</mat-card-title>
	      <mat-card-content>Threading and concurrency APIs.</mat-card-content>
	      <button mat-raised-button color="primary" [routerLink]="['/threads']">Open</button>
	    </mat-card>
	    <mat-card class="card">
	      <mat-card-title>Collections</mat-card-title>
	      <mat-card-content>Collections framework examples.</mat-card-content>
	      <button mat-raised-button color="primary" [routerLink]="['/collections']">Open</button>
	    </mat-card>
	  </div>
	`,
	styles: [`
	  .grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(260px, 1fr)); gap: 16px; }
	  .card { min-height: 160px; }
	`]
})
export class HomeComponent {}