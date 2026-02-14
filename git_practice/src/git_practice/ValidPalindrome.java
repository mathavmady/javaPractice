package git_practice;

import java.util.Scanner;

public class ValidPalindrome {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String a=sc.nextLine();
		String s=a.toLowerCase();
		String s1="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(Character.isLetterOrDigit(ch)) {
				s1+=ch;
			}
		}
		System.out.println(s1);
		String rev="";
		for(int i=s1.length()-1;i>=0;i--) {
			char c=s1.charAt(i);
			rev+=c;
		}
		if(s1.equals(rev)) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not palindrome");
		}
	}

}
