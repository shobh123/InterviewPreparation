import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatListModule } from '@angular/material/list';
import { AsyncPipe, JsonPipe } from '@angular/common';
import { ApiService } from '../../services/api.service';

@Component({
	selector: 'app-hello',
	standalone: true,
	imports: [CommonModule, MatCardModule, MatButtonModule, MatListModule, AsyncPipe, JsonPipe],
	template: `
	  <mat-card>
	    <mat-card-title>Hello API</mat-card-title>
	    <mat-card-content>
	      <button mat-raised-button color="primary" (click)="load()">Call /hello</button>
	      <div *ngIf="response | async as res" style="margin-top: 12px;">
	        <pre>{{ res | json }}</pre>
	      </div>
	    </mat-card-content>
	  </mat-card>
	`,
})
export class HelloComponent {
	private readonly api = inject(ApiService);
	response = this.api.getHello();
	load() { this.response = this.api.getHello(); }
}