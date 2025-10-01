package MyAssignment_1;
import java.util.Scanner;
public class Traffic_1
{
	static int x,f,z,p,u,t,t1;
	static final int w=5000;
	String v;
	double w1,w2,w3,w4,w5,w6,w7,w8;
	
	public static void Vehicle_Set(int a)
	{
		System.out.println("\n");
		if(a==1)
		{
			System.out.println("Motor bike");
			System.out.println("\n");
		}
		else if(a==2)
		{
			System.out.println("Auto");
			System.out.println("\n");
		}
		else if(a==3)
		{
			System.out.println("Van");
			System.out.println("\n");
		}
		else
		{
			System.out.println("Lorry");
			System.out.println("\n");
		}
		
	}
	
	public static void Personal_Details(int b)
	{
		if(b==1)
		{
			System.out.println("Chassis Num : 12367829, 328978815, 43256901 \t Owner Name : S.RAHUL, R.RAMANA, K.VINUTHAN");
			System.out.println("\n");
		}
		else if(b==2)
		{
			System.out.println("Chassis Num : 22367823, 458978817, 54256946 \t Owner Name : A.SAMANTHE, W.KUMAR, T.RAJA");
			System.out.println("\n");
		}
		else if(b==3)
		{
			System.out.println("Chassis Num : 98667829, 558978815, 63256901 \t Owner Name : K.VIRAT, F.FAZAL, H.DAVID");
			System.out.println("\n");
		}
		else
		{
			System.out.println("Chassis Num : 76367829, 828978815, 73256901 \t Owner Name : M.DHONI, R.INSIKUTTY, T.RATHIKA");
			System.out.println("\n");
		}



	}
	
	public void Traffic_Authorities(int c)
	{
		if(c==1)
		{
			System.out.println("Licence valid till : 29/12, 30/11, 15/12 \t Emission Test valid till : 12/12, 15/11, 30/11");
			System.out.println("\n");
		}
		else if(c==2)
		{
			System.out.println("Licence valid till : 02/12, 22/11, 11/12 \t Emission Test valid till : 02/11, 12/11, 25/11");
			System.out.println("\n");
		}
		else if(c==3)
		{
			System.out.println("Licence valid till : 03/11, 09/11, 05/12 \t Emission Test valid till : 30/12, 22/11, 12/11");
			System.out.println("\n");
		}
		else
		{
			System.out.println("Licence valid till : 04/12, 03/11, 01/12 \t Emission Test valid till : 12/12, 10/11, 30/11");
			System.out.println("\n");
		}
		
		
		
	}
	
	Scanner a1=new Scanner(System.in);
		
	public void Fine_Clearence(int d)
	{
		
		System.out.print("How many weeks from arrested : ");
		f=a1.nextInt();
		System.out.println("\n");
		
		if(d==1)
		{
			z=f*3000;
		}
		else if(d==2)
		{
			z=f*4500;
		}
		else if(d==3)
		{
			z=f*7500;
		}
		else
		{
			z=f*9500;
		}
			System.out.println("Your vehicle fine is : " +z);
			System.out.println("\n");
		
		
	}
	
	public void Court_Judges_Payments(int e)
	{
		int l=25000,q=30000,r=40000,s=50000;
		
		System.out.print("How many times case was attended : ");
		u=a1.nextInt();
		System.out.println("\n");
		
		if(e==1)
		{
			t=l*u;
		}
		else if(e==2)
		{
			t=q*u;
		}
		else if(e==3)
		{
			t=r*u;
		}
		else
		{
			t=s*u;
		}
			
			t1=t+w;
			
			System.out.println("Judge's payment is : " +t);
			System.out.println("\t with allowance : " +t1);
			System.out.println("\n");
	}
	
	public void Arrested_Things(int i)
	{
		System.out.print("Vehicle owner name : ");
		v=a1.next();
		System.out.println("\n");
		
		if(i==1)
		{
			w1=25000*10/100;
			w5=z-w1;
			
			if(v.equals("S.RAHUL")||v.equals("s.rahul"))
			{
				System.out.println("Your arrested things : A watch(Red),A Phone(Sony xperia)");
				System.out.println("Government subsidy for Rehabilitation : "+w1);
				System.out.println("\n");
				System.out.println("Your final fine is : "+w5);
			}else if(v.equals("R.RAMANA")||v.equals("r.ramana"))
			{
				System.out.println("Your arrested things : A Laptop(Toshiba),A Phone(Samsung A02)");
				System.out.println("Government subsidy for Rehabilitation : "+w1);
				System.out.println("\n");
				System.out.println("Your final fine is : "+w5);
			}else
			{
				System.out.println("Your arrested things : A Laptop(Hp),A Phone(Redmi note 10 )");
				System.out.println("Government subsidy for Rehabilitation : "+w1);
				System.out.println("\n");
				System.out.println("Your final fine is : "+w5);
			}
		}
		else if(i==2)
		{
			w2=30000*15/100;
			w6=z-w2;
			if(v.equals("A.SAMANTHE")||v.equals("a.samanthe"))
			{
				System.out.println("Your arrested things : A watch(Blue),A Phone(Samsung M02)");
				System.out.println("Government subsidy for Rehabilitation : "+w2);
				System.out.println("\n");
				System.out.println("Your final fine is : "+w6);
			}else if(v.equals("W.KUMAR")||v.equals("w.kumar"))
			{
				System.out.println("Your arrested things : A watch(Apple),A Phone(Samsung A03s)");
				System.out.println("Government subsidy for Rehabilitation : "+w2);
				System.out.println("\n");
				System.out.println("Your final fine is : "+w6);
			}else
			{
				System.out.println("Your arrested things : A Laptop(Dell),A Phone(Samsung J2)");
				System.out.println("Government subsidy for Rehabilitation : "+w2);
				System.out.println("\n");
				System.out.println("Your final fine is : "+w6);
			}
		}
		else if(i==3)
		{
			w3=40000*20/100;
			w7=z-w3;
			if(v.equals("K.VIRAT")||v.equals("k.virat"))
			{
				System.out.println("Your arrested things : A Laptop(Lenovo),A Phone(Samsung Galaxy)");
				System.out.println("Government subsidy for Rehabilitation : "+w3);
				System.out.println("\n");
				System.out.println("Your final fine is : "+w7);
			}else if(v.equals("F.FAZAL")||v.equals("f.fazal"))
			{
				System.out.println("Your arrested things : A watch(Casio),A Phone(Poco M3)");
				System.out.println("Government subsidy for Rehabilitation : "+w3);
				System.out.println("\n");
				System.out.println("Your final fine is : "+w7);
			}else
			{
				System.out.println("Your arrested things : A Laptop(Samsung),A Phone(Redmi 9)");
				System.out.println("Government subsidy for Rehabilitation : "+w3);
				System.out.println("\n");
				System.out.println("Your final fine is : "+w7);
			}
		}
		else
		{
			w4=50000*25/100;
			w8=z-w4;
			if(v.equals("M.DHONI")||v.equals("m.dhoni"))
			{
				System.out.println("Your arrested things :  A watch(Apple),A Phone(Samsung A03s)");
				System.out.println("Government subsidy for Rehabilitation : "+w4);
				System.out.println("\n");
				System.out.println("Your final fine is : "+w8);
			}else if(v.equals("R.INSIKUTTY")||v.equals("r.insikutty"))
			{
				System.out.println("Your arrested things : A watch(Purple),A Phone(Sony xperia)");
				System.out.println("Government subsidy for Rehabilitation : "+w4);
				System.out.println("\n");
				System.out.println("Your final fine is : "+w8);
			}else
			{
				System.out.println("Your arrested things : A Laptop(Dell),A Phone(Huawei)");
				System.out.println("Government subsidy for Rehabilitation : "+w4);
				System.out.println("\n");
				System.out.println("Your final fine is : "+w8);
			}
		}
		
		
		
	}
	 
	
	
	
	



}
  