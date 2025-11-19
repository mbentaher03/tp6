package tp6;

import java.time.LocalDate;

class AssietteRonde extends Assiette {
  protected double rayon ; 
  
  public AssietteRonde (double rayon , int annee)
  {
	  super(annee);
	  this.rayon = rayon ; 
  }
  public double AssietteRonde ()
  {
	  return 3.14*this.rayon*this.rayon ; 
  }
  public double caluclervaleur() {
	  int anneeActuelle = LocalDate.now().getYear();
	  double valeur=0;
	  if(anneeActuelle - this.annee<50) {
		  valeur+=(anneeActuelle - this.annee)-50;
	  }else
		  valeur+=0;
	  return valeur ; 
  }
}
