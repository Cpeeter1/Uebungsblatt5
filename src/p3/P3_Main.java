package p3;

public class P3_Main {

	
	public static void main ( String [] args) {
		
		int [][] Matrix = {{1, 2, 3},
				{4, 5, 6},
				{7, 8, 9}}; 
		
		
		
		int summe = 4;
		
		summe = 0; 
		for (int i = 0; i < 3; i++) {
			summe = summe + Matrix [0][i];
			summe = summe + Matrix [1][i];
			summe = summe + Matrix [2][i];
		}	
			
		System.out.println ("Summe der Elemente " + summe);
		
		
		
		for (int i = 0; i < 3; i++) {
			Matrix [0][i] = Matrix [0][i] + 1;
			Matrix [1][i] = Matrix [1][i] + 1;
			Matrix [2][i] = Matrix [2][i] + 1;
		}
	
		for (int zeile = 0; zeile < Matrix.length; zeile++) {
		    for (int spalte = 0; spalte < Matrix[zeile].length; spalte++) {
		        System.out.print(Matrix[zeile][spalte] + " ");
	}
		System.out.println();	
		}
	
}
}
