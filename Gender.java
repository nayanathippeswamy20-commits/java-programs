package day5;

public class Gender {
	
	public static void main(String[] args) {
		String gender="Men";
		int age=21;
		if(gender=="Men")
		{
			if(age>=21)
			{
				System.out.println("He can get marry.");
				
			}
			else
			{
				System.out.println("Wait, You are not yet 21.");
			}
		}
		else if(gender=="Women")
		{
			if(age>=18)
			{
			System.out.println("She can get marry.");
		}
			else
		{
			System.out.println("Wait, You are not yet 18.");
		}
		}
		else
		{
			System.out.println("Invalid gender input.");
		}

	}
}
