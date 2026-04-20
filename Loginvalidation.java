package day5;

public class Loginvalidation {
	
	public static void main(String[] args) {
		String id="admin";
		int password=12345;
		if(id=="admin")
		{
			System.out.println("Userid is valid");
			if(password==12345)
			{
			System.out.println("Password is valid");
			System.out.println("Login successful");
			
			}
			else
			{
				System.out.println("Password is invalid");
				System.out.println("Login unsuccessful");
			}
		}
		else
		{
			System.out.println("Userid is invalid");
			System.out.println("Login unsuccessful");
		}

	}


}
