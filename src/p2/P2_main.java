package p2;

public class P2_main {
public static void main( String [] args) {
	
	

	int [] numbers = {-1, -34, -2, -1};
	int max = 2;
	int minIndex =1;
	
	if (numbers.length == 0) {
		max = 0;
		minIndex = 0;
	}
	
	
	max = numbers[0];
	minIndex = 0;
	for (int i = 0; i < numbers.length; i++) {
	if (numbers[i] > max) {
		minIndex = i;
		max= numbers[i];
	}
	}
	
	System.out.println("max hat den Wert " + max);
	System.out.println("minIndex hat den Wert " + minIndex);
// "Array: " + Arrays.toString(numbers)); 
}

}