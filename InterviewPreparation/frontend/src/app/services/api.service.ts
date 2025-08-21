import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ApiService {
	private readonly http = inject(HttpClient);

	getHello(): Observable<any> {
		return this.http.get('/hello');
	}

	// Java topics
	getJavaPrimitiveVsNonPrimitive(): Observable<string> {
		return this.http.get('/api/java/primitive-vs-nonprimitive', { responseType: 'text' });
	}

	// OOPs topics
	getOopsClassObject(): Observable<string> {
		return this.http.get('/oops/class-object', { responseType: 'text' });
	}

	// Threads topics
	getThreadCreation(): Observable<string> {
		return this.http.get('/thread/states', { responseType: 'text' });
	}

	// Collections topics
	getCollectionsList(): Observable<string> {
		return this.http.get('/api/list', { responseType: 'text' });
	}
}