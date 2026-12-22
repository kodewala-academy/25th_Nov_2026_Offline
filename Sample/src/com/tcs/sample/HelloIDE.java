package com.tcs.sample; // first tech line

import com.tcs.invoice.mgmt.Invoice; // import stmt


public class HelloIDE 
{
   public static void main(String args[])
   {
	   System.out.println(" This is my first code using IDE....");
	   Invoice inv = new Invoice();
	  int result =  inv.generateInvoice(18, 1000);
	  System.out.println(" Total amount to be paid : " +result );
   }
}
