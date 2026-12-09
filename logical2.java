package com.tka.hackathon.tka.com;

import java.util.ArrayList;
import java.util.List;

/*
 * 4) Verify Both Strings are an Anagram Strings or not   
 * 1] Input:   s1 = “silent”   , s2= “listen”        
 * Output: Both Strings are an Anagram Strings
 * 2] Input:   s1 = “java”   , s2= “php”       
 * Output: Both Strings are not an Anagram Strings 
 */
public class logical2
{

	public static void main(String[] args) 
	{
		int flag = 0 ;
		String s1 = "silent";
		String s2 = "listen";
		List <Character> list = new ArrayList <Character> ();
		for (int i = 0 ; i < s1.length() ; i++)
		{
			list.add(s1.charAt(i));
		}
		
		for(int i = 0 ; i <s1.length() ; i++)
		{
			if(list.contains(s2.charAt(i)) );
			flag = 1 ;
		}
		
		if(flag != 0)
		{
			System.out.println("String are Anagram ");
		}
		else
		{
			System.out.println("String are Not Anagram ");
		}
	}
}
