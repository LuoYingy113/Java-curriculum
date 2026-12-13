package project;
import java.util.*;
public class Work2_3 {
		public static void main(String args[]){
			Scanner scr = new Scanner(System.in);
			int s=0;
			int p=0;
			int n=0;
		   	for(int i=0;i<10;i++){
		int a = scr.nextInt();
		if(a>0) p++;
		if(a<0) n++;
		}
		System.out.println(s/10);
		System.out.println("positive"+p);
		System.out.println("negative"+n);
		scr.close();
		}

}
