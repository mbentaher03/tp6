package tp6;

import java.time.LocalDate;

class cuillere extends Ustensile{
  protected double longeur ; 
  
  public cuillere(int annee , double longeur) {
	  super(annee);
	  this.longeur = longeur ; 
  }
  
  public double calculervaleur() {
	  int anneeActuelle = LocalDate.now().getYear();
	  double valeur =0 ;
	  if(anneeActuelle -this.annee>50) {
		  valeur+=(anneeActuelle - this.annee)-50;
	  }else
		  valeur+=0; 
	  return valeur ;
  }
}
