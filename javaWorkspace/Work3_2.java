package project;
import java.util.*;
public class Work3_2 {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("type your password here:");
	        String password = scanner.nextLine(); // 获取用户输入的整行密码
	        
	        // 使用 length() 获取密码字符个数，并进行条件判断
	        if (password.length() < 6) {
	            System.out.println("Password is too short and not secure!");
	        } else {
	            System.out.println("Password format meets the requirements!");
	        }
	        
	        scanner.close(); // 关闭扫描器
	}
}
