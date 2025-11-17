package h1;

public class H1_main {
	public static void main (String[] args) {
		
		
	
		int [] myArray = {3, 4, 6 ,7, 1, 0, 17, 62, -1};
		
		
	

		for (int i = 0; i < myArray.length/2; i++) {
			int m = myArray[i];
			myArray[i] =myArray[myArray.length-i-1];
			myArray[myArray.length-i-1] = m;
			
			
		}
		
		for (int i = 0; i < myArray.length; i++) {
		    System.out.print(myArray[i] + " ");
		}
	}

}
