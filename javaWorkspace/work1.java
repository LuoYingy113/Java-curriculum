package project;

public class work1 {

	public static void main(String[] args) {
		int a=0;//define an integer variable “a”, with value 0 for now
		System.out.println(a);//check it’s value: 0
		a++;//means the value of “a” for now on becomes the last value of “a” +1 (which is 0+1=1)
		System.out.println(a);//should be 1
		a--;//“a” for now on becomes the last “a” -1 (which is 1-1=0)
		a=a+10;//“a” for now on becomes the last “a” +10(0+10=10)
		a+=10;// same as a=a+10 (10+10=20)
		System.out.println(a);//should be 20
		a*=100;
		a%=3;
		System.out.println(a);

	}

}
