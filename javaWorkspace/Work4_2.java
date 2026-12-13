package project;

public class Work4_2 {
	public static double average(int[] arr) {
        int sum = 0;
        
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        
        return (double) sum / arr.length;
    }

    public static void main(String[] args) {
        int[] temps = {21, 23, 20, 19, 25, 22};
        double avg = average(temps);
        System.out.println(avg);
    }
}