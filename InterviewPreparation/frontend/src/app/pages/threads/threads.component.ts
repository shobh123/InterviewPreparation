import { Component, inject, signal } from '@angular/core';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { ApiService } from '../../services/api.service';

@Component({
	selector: 'app-threads',
	standalone: true,
	imports: [MatCardModule, MatButtonModule],
	template: `
	  <mat-card>
	    <mat-card-title>Threads & Concurrency</mat-card-title>
	    <mat-card-content>
	      <button mat-raised-button color="primary" (click)="load()">Creating a Thread</button>
	      <pre>{{ text }}</pre>
	    </mat-card-content>
	  </mat-card>
	`,
})
export class ThreadsComponent {
	private readonly api = inject(ApiService);
	text = '';
	load() { this.api.getThreadCreation().subscribe(t => this.text = t as any); }
}