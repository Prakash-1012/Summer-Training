package demo;
import java.util.*;
public class user {
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    float w=20.0f;
    float s=20.0f;
    float c=20.0f;
    
   float w_const=.5f;
   float s_const=.3f;
   float c_const=.2f;
   
   System.out.println("Pls enter the number of products you want to create!");
   int req=sc.nextInt();
   
   float w_req=req*w_const;
   float s_req=req*s_const;
   float c_req=req*c_const;
    		
   if(w_req<=w && s_req<=s && c_req<=c ) {
	   System.out.println("For creating"+req + "coldDrink we need this amount of raw materials");
	   System.out.println("w req is "+w_req);
	   System.out.println("s req is "+s_req);
	   System.out.println("c req is "+c_req);
	   System.out.println("now available ROWM is");
	   System.out.println("w avl. io "+(w-w_req));
	   System.out.println("s avl. io "+(s-s_req));
	   System.out.println("c avl. io "+(c-c_req));
   		}
   else {
	   System.out.println("Requirement exceeded available raw materials");
   }
    }
    	
}
       

