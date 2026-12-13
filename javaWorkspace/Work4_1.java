package project;

public class Work4_1 {
	public static void main(String[] args) {
        int[] numbers = {12, 45, 7, 89, 23, 56};
        int target = 89;
        
        int targetIndex = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                targetIndex = i;
                break;
            }
        }

        if (targetIndex != -1) {
            System.out.println("index:" + targetIndex);
        } else {
            System.out.println("it's not in the array" + target);
        }
    }
}
