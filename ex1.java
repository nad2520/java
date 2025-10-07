package tp2;
import java.util.Scanner;
public class ex1 {

	public static void main(String[] args) {
		int n;
		Scanner clavier= new Scanner(System.in);
		System.out.print("donner la taille n: ");
		n=clavier.nextInt();
		int[] t = new int[n];
		
		for (int i=0; i<n; i++) {
			System.out.println("t["+i+"]= ");
			t[i]=clavier.nextInt();
		}
		
		for (int i=0; i<n; i++) {
			System.out.print("|"+t[i]+"|");
		}
		
		System.out.println("donner un nombre x : ");
		int x=clavier.nextInt();
		int j = 0; // nouvel index
	        for (int i = 0; i < n; i++) {
	            if (t[i] != x) {
	                t[j] = t[i];
	                j++;
	            }
	        }
		
		System.out.println("");
		for (int i=0; i<j; i++) {
			System.out.print("|"+t[i]+"|");
		}
	}

}
