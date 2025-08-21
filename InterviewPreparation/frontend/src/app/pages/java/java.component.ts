import { Component, inject, signal } from '@angular/core';
import { MatCardModule } from '@angular/material/card';
import { MatListModule } from '@angular/material/list';
import { MatButtonModule } from '@angular/material/button';
import { AsyncPipe } from '@angular/common';
import { ApiService } from '../../services/api.service';

@Component({
	selector: 'app-java',
	standalone: true,
	imports: [MatCardModule, MatListModule, MatButtonModule, AsyncPipe],
	template: `
	  <mat-card>
	    <mat-card-title>Java Concepts</mat-card-title>
	    <mat-card-content>
	      <mat-list>
	        <mat-list-item>Strings and immutability</mat-list-item>
	        <mat-list-item>Concurrency primitives</mat-list-item>
	        <mat-list-item>Streams API</mat-list-item>
	      </mat-list>
	      <button mat-button color="primary" (click)="loadPrimitiveVsNonPrimitive()">Primitive vs Non-Primitive</button>
	      <pre>{{ javaText() }}</pre>
	    </mat-card-content>
	  </mat-card>
	`,
})
export class JavaComponent {
	private readonly api = inject(ApiService);
	javaText = signal<string>('');
	loadPrimitiveVsNonPrimitive() {
		this.api.getJavaPrimitiveVsNonPrimitive().subscribe(t => this.javaText.set(t));
	}
}