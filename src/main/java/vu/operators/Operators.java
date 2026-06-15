package vu.operators;


public class Operators {

    public static void main(String[] args) {
        
      //Variable Declaration
        //int x;
        //int y;
        
        int x, y;
        
        //Variable Initialisation
        
         x =10;
         y = 15;
         
         //Vaariable Declaration and Initialisation
         int z =20;
         
         int add =x+y;
         
         System.out.println(add);
         System.out.println("The sum of"+ x + " and " + y + " is "+add);
         
         int sub = y-x;
         
         int times = x*y;
         
         int div = y/x;
         
          System.out.println(sub);
          
          System.out.println(times);
           
          System.out.println(div);
          
           System.out.println("when x is "+ x + " and y is " + y + "The sum is "+add + "The Division is"+div);
           int n1 =30;
           int n2 =40;
           int n3 =50;
           int n4 =60;
           
           //Increment ++ and Decrement --
           //Post and Pre
           System.out.println(++n1); //31
           
           System.out.println(n2++); //40
        
         
           System.out.println(--n3); //49
           
           System.out.println(n4--); //60
           
           for(int xx =0; xx<=20;xx++){
               if(xx%2==0){
                   System.out.println(xx);
            }
           }
        
    }
}
