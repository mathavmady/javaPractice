package git_practice;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ReverseNumber {
public static void main(String[] args) throws Exception{
	BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	int num=Integer.parseInt(br.readLine());
	int rev=0;
	while(num!=0) {
		int a=num%10;
		rev=rev*10+a;
		num/=10;
	}
	System.out.println("Reverse: "+rev);
}
}
