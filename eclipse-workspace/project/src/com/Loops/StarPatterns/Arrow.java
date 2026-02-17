package com.Loops.StarPatterns;

public class Arrow {
	public static void main(String[] args) {
		
		int n=10;
		int m=n/2;
		//int space=n;
		int s1=0;
	for(int row1=1;row1<=n;row1++)
			{  if(row1<=m)
			   {
				s1++;
				}
			  else
			   {
				  s1--;
				  }
				/*for(int j1=1;j1<=space;j1++) 
		    	{
		    	     System.out.print(" ");
		    	     }
		    	     */
		    	     for(int i=1;i<=s1;i++)
		    	     {
		    	    	 System.out.print("*");			    	    	 
		    	     }
		    	     
		        System.out.println();
			}    
    
	 
	}

}
