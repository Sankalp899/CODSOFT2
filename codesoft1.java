package Codsoft1;

import java.util.Scanner;

public class codesoft1 {
	
  Scanner sc = new Scanner(System.in);
  
	
  public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Marks of each subject");
	System.out.println("MARATHI");
	int Marathi = sc.nextInt();
	
	System.out.println("==============================");
	
	System.out.println("ENGLISH");
	int English = sc.nextInt();
	
    System.out.println("==============================");
	
	System.out.println("HINDI");
	int Hindi = sc.nextInt();
	
    System.out.println("==============================");
	
	System.out.println("SCIENCE");
	int Scinence = sc.nextInt();
	
    System.out.println("==============================");
	
	System.out.println("HISTORY");
	int History = sc.nextInt();
	
    System.out.println("==============================");
	
	System.out.println("GEOGRAPHY");
	int Geography = sc.nextInt();
	
    System.out.println("==============================");
	
	System.out.println("MARKS");
    int marks = Marathi+English+Hindi+Scinence+History+Geography;
    
    System.out.println("==============================");
    
    System.out.println("Marks"+marks);
    
    double avg = (double)marks/6;
    
    System.out.println("The average marks is:"+avg+"%");
    
    
    
    if(avg>=85 && avg<=100) {
    	System.out.println("Grade A+");
    }else if(avg>=75 && avg<85) {
    	System.out.println("Grade A");
    }else if(avg>=60 && avg<75) {
    	System.out.println("Grade B");
    }else if(avg>=45 && avg<60) {
    	System.out.println("Grade C");
    }else if(avg>=35 && avg<45) {
    	System.out.println("Grade D");
    }else {
    	System.out.println("Oops Fail!!");
    }
    
    
	
	  
  }
}
