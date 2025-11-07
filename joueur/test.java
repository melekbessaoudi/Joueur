package joueur;

public class test {
	public static void main (String[]args) {
		Joueur j1=new Joueur ("melek","bessoudi",'h',154);
		Joueur j2=new Joueur ("youssef","mejri",'h',154);
		System.out.println("niveau1:"+j1.niveau());
		System.out.println("niveau2:"+j2.niveau());
		Joueur.autoriser(j1, j2);
		
}
}
