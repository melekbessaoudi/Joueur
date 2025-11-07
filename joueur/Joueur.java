package joueur;

public class Joueur {
	String nom;
	String prenom;
	char sexe;
	int nbpartis;
	String niveau;
public Joueur(String nom,String prenom,char sexe, int nbpartis){
	this.nom=nom;
	this.prenom=prenom;
	this.sexe=sexe;
	this.nbpartis=nbpartis;	
}
public String niveau(){
	if(this.nbpartis>100) {
		return "professionel";
	}
		System.out.println("le joueur:"+nom+prenom);
	return "amateur";
}
public static void autoriser(Joueur j1,Joueur j2) {
	if(j1.sexe!=j2.sexe) {
		System.out.println("nom autorisés:sexe defferent");
	}
	else if(!j1.niveau().equals(j2.niveau())) {
		System.out.println("nom autorisés:niveau defferent");
	}
	else {
		System.out.println("autorisés");
	}
	
}
}