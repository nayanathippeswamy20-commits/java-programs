package day3;

public class Operators {
	public static void main(String[] args) {
		System.out.println("------Arithmetic oprators-------");
		int n1=50;
		int n2=30;
		System.out.println("Addition " + (n1 + n2));
		System.out.println("subtraction " + (n1 - 12));
		System.out.println("Multiplication " + (n2 * 3));
		System.out.println("Division " + (n2 / 10));
		System.out.println("Modulus " + (n2 % 3));
		
		System.out.println("------Assignment oprators-------");
		int x=10;
		x+=5;
		System.out.println("value of x : " + x);
		x-=3;
		System.out.println("value of x : " + x);
		x/=2;
		System.out.println("value of x : " + x);
		x*=3;
		System.out.println("value of x : " + x);
		
		System.out.println("-------Comparision operators-------");
		int a=10;
		int b=20;
		System.out.println(a<b);
		System.out.println(a<=5);
		System.out.println(b>a);
		System.out.println(b>=50);
		System.out.println(a!=b);
		
		System.out.println("-------Logical operators-------");
		int p=1;
		int q=2;
		boolean result = p<q && p==1;
		System.out.println(result);
		System.out.println(p<=4 || q==10);
		System.out.println(!true);
		System.out.println(!false);
		
		System.out.println("-------Unary operators-------");
		int n=20;
		int m=n++ + n-- + ++n +n++ + n-- + ++n - --n;
		System.out.println(n);
		System.out.println(m);
		
		System.out.println("-------Ternary operators-------");
		int number1=200;
		int number2=300;
		int max=number1 > number2 ? number1 : number2;
		System.out.println("maximum of " + number1 + " & " + number2 + " is " + max);
		
		}


}
