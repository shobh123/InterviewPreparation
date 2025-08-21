import { Component, inject } from '@angular/core';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { ApiService } from '../../services/api.service';

@Component({
	selector: 'app-collections',
	standalone: true,
	imports: [MatCardModule, MatButtonModule],
	template: `
	  <mat-card>
	    <mat-card-title>Collections Framework</mat-card-title>
	    <mat-card-content>
	      <button mat-raised-button color="primary" (click)="load()">List Example</button>
	      <pre>{{ text }}</pre>
	    </mat-card-content>
	  </mat-card>
	`,
})
export class CollectionsComponent {
	private readonly api = inject(ApiService);
	text = '';
	load() { this.api.getCollectionsList().subscribe(t => this.text = t as any); }
}