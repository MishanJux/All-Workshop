import java.util.Scanner;

public class GpaToGrade

{

	public static void main(String a[])

	{

		Scanner sc = new Scanner(System.in);

		

		System.out.println("gpa checker by me");

		System.out.print("put ur gpa here = ");

		

		double num = sc.nextDouble();

		

		//multiply by 10 to avoid decimal issue

		int n = (int)(num*10);

		

		String ans = "not set";

		

		if(n<0){

			ans = "bad number";

		}

		

		if(n>40){

			ans = "bad number";

		}

		

		if(n>=0 && n<=11){

			ans = "F - fail";

		}

		

		if(n>=12 && n<=15){

			ans = "D";

		}

		

		if(n>=16 && n<=19){

			ans = "D+";

		}

		

		if(n>=20 && n<=23){

			ans = "C";

		}

		

		if(n>=24 && n<=27){

			ans = "C+";

		}

		

		if(n>=28 && n<=31){

			ans = "B";

		}

		

		if(n>=32 && n<=35){

			ans = "B+";

		}

		

		if(n>=36 && n<=40){

			ans = "A";

		}

		

		System.out.println("==========");

		System.out.println("gpa "+num);

		System.out.println("grade "+ans);

		System.out.println("==========");

	}

}