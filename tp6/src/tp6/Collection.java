package tp6;

class Collection {
	  public static void afficherSurfacesAssiettes(Ustensile[] us) {
			double sommesurface = 0 ; 
			for(int i = 0 ; i< us.length ; i++) {
				
				Assiette a=(Assiette)us[i];
				sommesurface+=a.calculersurface();
			}
		  }
		  systeme.out.println("le surfaceAssiette totale = " + sommesurface ) ;
		  }
	  public static void afficherValeurTotale (Ustensile[] us) {
			   
			   double sommevaleur = 0 ; 
			   for (int i = 0 ;i<us.length ; i++) {
				   sommevaleur+=us[i].AssietteCarree(); 
			   }
			   systeme.out.println("le valeur total" + sommevaleur +"dinars"); 
			   }		 
	 static void afficherCuilleres(Ustensile[] us) { 
			 int nbCuilleres = 0;
			 for (int i = 0; i < us.length; i++) {
			 if (us[i] instanceof cuillere) {
			      nbCuilleres ++ ; 
			 }
			 System.out.println("Il y a " + nbCuilleres + " cuillères.");
			 

		}
	
	public static void main(String[] args) {
		 Ustensile[] us = new Ustensile[5];
		 us[0] = new AssietteRonde(1926, 8.4);
		 us[1] = new Cuillere(1881, 7.3);
		 us[2] = new AssietteCarree(1935, 5.6);
		 us[3] = new Cuillere(1917, 8.8);
		 us[4] = new AssietteRonde(1837, 5.4);
		 afficherCuilleres(us);
		 afficherSurfaceAssiettes(us);
		 afficherValeurTotale(us);
	}
	}


