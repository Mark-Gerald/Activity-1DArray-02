package main;

import java.util.Scanner;

public class PacunActivity2 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.printf("\n%110s", "____________________ 1D ARRAYS ACTIVITY 2 FINDING DUPLICATES ____________________\n\n");
		
		System.out.print(" " + "The size of your array:\t");
		int size = sc.nextInt();
		
		int[] num_storage = new int[size];
		
		System.out.println();
		
		for(int i = 0; i < num_storage.length; i++)
		{
			System.out.print(" " + "Value of INDEX [" + i + "]:\t"); 
			num_storage[i] = sc.nextInt();
		}
		
		System.out.println("\n =================== ALL OF THE VALUES ==================== \n");
		
		for(int i = 0; i < num_storage.length; i++)
		{
			System.out.print(" " + num_storage[i] + "\t");
		}
		
		System.out.println();
		
		System.out.println("\n =================== DUPLICATE VALUES ===================== \n");
		
		boolean[] visited_value = new boolean[size];
		
		for(int i = 0; i < num_storage.length; i++)
		{
			if(visited_value[i])
			{
				continue;
			}
			
			int counter = 1;
			
			for(int j = i + 1; j < num_storage.length; j++)
			{
				if(num_storage[i] == num_storage[j])
				{
					counter++;
					visited_value[j] = true;
				}
			}
			
			if(counter > 1)
			{
				System.out.print(" " + "The Element " + num_storage[i] + " duplicate/s " + counter + " time(s). And it is found at INDEX ");
				
				for(int k = 0; k < num_storage.length; k++)
				{
					
					if(num_storage[i] == num_storage[k])
					{	
					System.out.print(" " + "[" + k + "]" + " ");
					}
				}
			}
			
			System.out.println();
		}
		
		System.out.printf("\n%110s", "____________________ 1D ARRAYS ACTIVITY 2 FINDING DUPLICATES ____________________\n");
		
	}

}
