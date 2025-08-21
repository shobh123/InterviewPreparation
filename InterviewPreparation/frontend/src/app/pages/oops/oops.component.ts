import { Component, inject, signal } from '@angular/core';
import { MatCardModule } from '@angular/material/card';
import { MatListModule } from '@angular/material/list';
import { MatButtonModule } from '@angular/material/button';
import { ApiService } from '../../services/api.service';

@Component({
	selector: 'app-oops',
	standalone: true,
	imports: [MatCardModule, MatListModule, MatButtonModule],
	template: `
	  <mat-card>
	    <mat-card-title>OOPs Concepts</mat-card-title>
	    <mat-card-content>
	      <mat-list>
	        <mat-list-item>Class and Object</mat-list-item>
	        <mat-list-item>Inheritance</mat-list-item>
	        <mat-list-item>Polymorphism</mat-list-item>
	        <mat-list-item>Abstraction</mat-list-item>
	        <mat-list-item>Encapsulation</mat-list-item>
	      </mat-list>
	      <button mat-raised-button color="primary" (click)="loadClassObject()">Class vs Object</button>
	      <pre>{{ text }}</pre>
	    </mat-card-content>
	  </mat-card>
	`,
})
export class OopsComponent {
	private readonly api = inject(ApiService);
	text = '';
	loadClassObject() { this.api.getOopsClassObject().subscribe(t => this.text = t as any); }
}