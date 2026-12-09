package com.tka.hackathon.tka.com;

/*Print first duplicate number from an array  
Input :  [ 11,  22,  33,  44,  55,  33 , 22,  11 , 22 ]  
Output: 33 
*/

public class logical1 
{

	public static void main(String[] args) 
	{
		int flag = 0 ;
	
		int arr[] = { 11 , 22 , 33 , 44 , 55 , 33 , 22 , 11 , 22 } ;
		for(int i = 0 ; i < arr.length-1 ; i++)
		{
			for(int j = i+1 ; j < arr.length - 1 ; j++)
			{
				if(arr[i] == arr[j])
				{
					flag = arr[i];
					break ;
				}
				
			} } if(flag!=0)
			{
				System.out.println("The first Duplicate is "+flag);
			}
		
		
}
}