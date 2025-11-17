package p1;

public class P1_main {
	public static void main (String [] args) {
		
		
/* Test
 * 
 * 	x++ oder x=x+1 ist äquivalent zueinander
 */
		
//als while Schleife (Aufgabenstellung) 		
		int x=0;
		while ( x <= 10 ) {
		x = x + 1;
		    System.out.println(x);
		}
		
		
// als for Schleife
for (int i=1; i <= 11; i++) {
	System.out.println(i);
}

// als do-while Schleife 
int y= 0;
do {
	y = y+1;
	System.out.println(y);
} while (y <= 10);
	}

}