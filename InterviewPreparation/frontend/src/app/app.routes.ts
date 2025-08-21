import { Routes } from '@angular/router';

export const routes: Routes = [
	{ path: '', loadComponent: () => import('./pages/home/home.component').then(m => m.HomeComponent) },
	{ path: 'hello', loadComponent: () => import('./pages/hello/hello.component').then(m => m.HelloComponent) },
	{ path: 'java', loadComponent: () => import('./pages/java/java.component').then(m => m.JavaComponent) },
	{ path: 'oops', loadComponent: () => import('./pages/oops/oops.component').then(m => m.OopsComponent) },
	{ path: 'threads', loadComponent: () => import('./pages/threads/threads.component').then(m => m.ThreadsComponent) },
	{ path: 'collections', loadComponent: () => import('./pages/collections/collections.component').then(m => m.CollectionsComponent) },
	{ path: '**', redirectTo: '' },
];
