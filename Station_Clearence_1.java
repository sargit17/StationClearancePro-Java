import java.util.Scanner;
import MyAssignment_1.Traffic_1;
public class Station_Clearence_1  
{
	public static void main(String [] args)
	{
		
		int g,g1,g2,g3,g4,g5,g6;
		String f="Yes";
			Scanner obj=new Scanner(System.in);
			Traffic_1 ob=new Traffic_1();
			
		do
		{
			System.out.println("\n\n");
			System.out.println("\n********Welcome To My Program********");
			System.out.println("\n\n");
			System.out.println("\n 1st program is :- Full program");
			System.out.println("\n 2nd program is :- Personal details");
			System.out.println("\n 3rd program is :- Traffic Authorities");
			System.out.println("\n 4th program is :- Fine Clearence");
			System.out.println("\n 5th program is :- Court Judges Payments");
			System.out.println("\n 6th program is :- Arrested Things");
			System.out.println("\n\n 7th is :- END PROGRAM");
			System.out.println("\n");
			System.out.print("Input the Program number[1-7] : ");
			g=obj.nextInt();
			
			
			switch (g)
			{
				case 1:System.out.println("\n No1 Set Vehicle is: 'Motor Bike'");
			           System.out.println("\n No2 Set Vehicle is: 'Auto'");
			           System.out.println("\n No3 Set Vehicle is: 'Van'");
			           System.out.println("\n No4 Set Vehicle is: 'Lorry'");
			
			           System.out.println("\n");
			           System.out.print("Input the set number of vehicles[1-4] : ");
			           g1=obj.nextInt();
					   
				        ob.Vehicle_Set(g1);	
					    ob.Personal_Details(g1);
			            ob.Traffic_Authorities(g1);	
			            ob.Fine_Clearence(g1);		
			            ob.Court_Judges_Payments(g1);		
			            ob.Arrested_Things(g1);
						break;
				case 2: System.out.println("\n No1 Set Vehicle is: 'Motor Bike'");
			            System.out.println("\n No2 Set Vehicle is: 'Auto'");
			            System.out.println("\n No3 Set Vehicle is: 'Van'");
			            System.out.println("\n No4 Set Vehicle is: 'Lorry'");
			
			            System.out.println("\n");
			            System.out.print("Input the set number of vehicles[1-4] : ");
			            g2=obj.nextInt();
						
				        ob.Vehicle_Set(g2);	
					    ob.Personal_Details(g2);
						break;
				case 3: System.out.println("\n No1 Set Vehicle is: 'Motor Bike'");
			            System.out.println("\n No2 Set Vehicle is: 'Auto'");
			            System.out.println("\n No3 Set Vehicle is: 'Van'");
			            System.out.println("\n No4 Set Vehicle is: 'Lorry'");
			
			            System.out.println("\n");
			            System.out.print("Input the set number of vehicles[1-4] : ");
			            g3=obj.nextInt();
						
				        ob.Vehicle_Set(g3);
					    ob.Traffic_Authorities(g3);
						break;
				case 4: System.out.println("\n No1 Set Vehicle is: 'Motor Bike'");
			            System.out.println("\n No2 Set Vehicle is: 'Auto'");
			            System.out.println("\n No3 Set Vehicle is: 'Van'");
			            System.out.println("\n No4 Set Vehicle is: 'Lorry'");
			
			            System.out.println("\n");
			            System.out.print("Input the set number of vehicles[1-4] : ");
			            g4=obj.nextInt();
						
				        ob.Vehicle_Set(g4);
					    ob.Fine_Clearence(g4);
						break;
				case 5: System.out.println("\n No1 Set Vehicle is: 'Motor Bike'");
			            System.out.println("\n No2 Set Vehicle is: 'Auto'");
			            System.out.println("\n No3 Set Vehicle is: 'Van'");
			            System.out.println("\n No4 Set Vehicle is: 'Lorry'");
			
			            System.out.println("\n");
			            System.out.print("Input the set number of vehicles[1-4] : ");
			            g5=obj.nextInt();
						
				        ob.Vehicle_Set(g5);
				        ob.Court_Judges_Payments(g5);
						break;
				case 6: System.out.println("\n No1 Set Vehicle is: 'Motor Bike'");
			            System.out.println("\n No2 Set Vehicle is: 'Auto'");
			            System.out.println("\n No3 Set Vehicle is: 'Van'");
			            System.out.println("\n No4 Set Vehicle is: 'Lorry'");
			
			            System.out.println("\n");
			            System.out.print("Input the set number of vehicles[1-4] : ");
			            g6=obj.nextInt();
						
				        ob.Vehicle_Set(g6);
						System.out.println("\n Motor Bike's Owners : S.RAHUL, R.RAMANA, K.VINUTHAN");
						System.out.println("\n Auto's Owners       : A.SAMANTHE, W.KUMAR, T.RAJA");
						System.out.println("\n Van's Owners        : K.VIRAT, F.FAZAL, H.DAVID");
						System.out.println("\n Lorry's Owners      : M.DHONI, R.INSIKUTTY, T.RATHIKA");
						System.out.println("\n");
						System.out.println("\n");
				        ob.Arrested_Things(g6);
						break;
				case 7: break;		
				
			}
			
						
						
			System.out.println("\n");
			System.out.println("Do you want to see next set vehicle's details?(Yes/No) ");
			f=obj.next();
			
			if(f.equals("No")||f.equals("no"))
				break;
			
		}while(true);

	}


}