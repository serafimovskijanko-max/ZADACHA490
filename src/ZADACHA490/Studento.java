package ZADACHA490;

public class Studento {

	int index;
	String ime;
	static String fakultet= "ITS";
	
	Studento(int r,String n){
		index= r;
		ime=n;
	}
	
	void display() {
		System.out.println(index+""+ ime +""+ fakultet);
	}
	
	public static void main(String args[]) {
		Studento s1= new Studento(111,"Petar");
		Studento s2=new Studento(222,"Marko");
		
		s1.display();
		s2.display();
		
	}
}
