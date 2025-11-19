package tp6;

abstract class Assiette extends Ustensile {

	public Assiette(int annee) {
		super(annee);
	}
	abstract double calculersurface();
	abstract double AssietteCarree() ; 

}
