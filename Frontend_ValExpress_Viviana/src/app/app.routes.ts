import {Routes} from '@angular/router';
export const routes: Routes = [{path:'',redirectTo:'envios',pathMatch:'full'},{path:'envios',loadChildren:()=>import('./features/envios/envios.routes').then(m=>m.ESTUDIANTES_ROUTES)},{path:'**',redirectTo:'envios'}];
