package day5;

public class Nestedif {
	public static void main(String[] args) {
		int a=5;
		if(a<=10)
		{
			System.out.println("Inside enter if");
			if(a==5)
			{
				System.out.println("a is equal to 5");
			}
			else
			{
				System.out.println("a is not equal to 5");
			}
		}
		else
		{
			System.out.println("a is greater than 10");
		}

	}

}
