/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package grades1;

import java.util.Scanner;

/**
 *
 * @author ameer
 */
public class Grades1 {

    public static int  avreage (int grades , int total ){       
        int avreag= grades/total;       
        return avreag;  
    }
    public static int max(int grades[],int  students ){
        int l= grades[0];
        for(int i=1;i<students;i++){
            if(grades[i]>l){
                l=grades[i];
            }
        }
        return l;
    }
  
    
    
    public static void main(String[] args) {
 Scanner inpu = new Scanner(System.in);
   System.out.println("enter the total of student ");
     int students =inpu.nextInt();
     int []grades = new int[students];
     for(int grade=0; grade<students;grade++){
      System.out.println("enter the grade plz"+ (grade+1));
     grades[grade]= inpu.nextInt();
 }
 int sum =0;
 int x=0;
 while(x<students){
       sum+=grades[x];
               x++;
 }
     
 double z =avreage(sum,students);
        System.out.println(z);
       
                
                
      int maximum = max(grades,students);
        System.out.println("the huge number is" + maximum);
        
        
        
        
        
        
    }
}

