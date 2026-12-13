package project;

public class Work3_3 {
	public static void main(String args[]){
		int[] numbers = {12, 45, 7, 89, 23, 56};
		int max=0;
		for(int i=0;i<numbers.length;i++) {
			System.out.println(numbers[i]);
			if(max<numbers[i]) {
				max=numbers[i];
			}
		}
		System.out.println(max);
	}
}
