package tp6;

import java.time.LocalDate;

class AssietteCarree extends Assiette{
	 protected double cote ; 
  
  public AssietteCarree (double cote , int annee)
  {
	  super(annee);
	  this.cote = cote ; 
  }
  public double AssietteCarree ()
  {
	  return this.cote*this.cote ; 
  }
  public double caluclervaleur() {
	  int anneeActuelle = LocalDate.now().getYear();
	  double valeur=0;
	  if(anneeActuelle - this.annee<50) {
		  valeur+=((anneeActuelle - this.annee)-50)*5;
	  }else
		  valeur+=0;
	  return valeur ; 
  }
}
