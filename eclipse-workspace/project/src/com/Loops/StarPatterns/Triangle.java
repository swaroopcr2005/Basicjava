package com.Loops.StarPatterns;

public class Triangle {
	public static void main(String[] args) {
		 
		int n=5,s=0;
		
		  for(int row=1;row<=n;row++)
			{  s++;
		    	for(int j=1;j<=s;j++) 
		    	{
		    	     System.out.print("*");
		    	}
		        System.out.println();
		    	
		    }
		 System.out.println();
		 
		 int star=0; 
		 
		 star++;
	    	for(int j=1;j<=star;j++) 
	    	{
	    	     System.out.print("*");
	    	}
	        System.out.println();
	        
	     
		 star++;
		    for(int j=1;j<=star;j++) 
		    {	
		    	  System.out.print("*");
		    }
		    System.out.println();
		  
		 star++;
			 for(int j=1;j<=star;j++) 
			 {	
			      System.out.print("*");
			 }
			 System.out.println();
			 
			 System.out.println();	  
		
			int space=n;
			int s1=0;
		for(int row1=1;row1<=n;row1++)
				{  space--;
			         s1++;
				   
				for(int j1=1;j1<=space;j1++) 
			    	{
			    	     System.out.print(" ");
			    	     }
			    	     
			    	     for(int i=1;i<=s1;i++)
			    	     {
			    	    	 System.out.print("*");			    	    	 
			    	     }
			    	     
			        System.out.println();
				}    
        
		 
	}

}
