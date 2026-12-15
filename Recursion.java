public class RecursionClass {
 
    //Recusion Method 1
    public static void sayHi(int n)
    {
        // base case - stops the the recution
        if(n==0) {
            System.out.print("Done!!!");
        } else {
            System.out.print("Hi");
        sayHi(n-1);
        }
       
    }
    //Recursion Method 2: countbackwards
 
    public static int countbackwards(int n)
    {
        //base case
        if(n<=0)
        {
            System.out.print("Done!");
            return 0 ;
        }
        //recursive cass
        else {
            System.out.print(n);
            return countbackwards(--n);
        }
    }
 
    //Recursive Method 3 AddBackwards(5)
    public static  int addBackwards(int n)
    {
        //base case
        if(n==0 || n==1)
        {
            System.out.print("Done");
            return 1;
        }
        else {
            System.out.print(n);
            return n +  addBackwards(n-1);
        }
    }
    //Factorial Method 3 ()
      public static  int factorial(int n)
    {
        //base case
        if(n==0 || n==1)
        {
            System.out.print("Done");
            return 1;
        }
        else {
            System.out.print(n);
            return n *  factorial(n-1);
        }
    }
     public static  int fibonacci(int n)
    {
        //base case
        if(n==0){return 0;}
        else if (n==1){return 1;}
        else {
            return  fibonacci(n-1) + fibonacci(n-2);
        }
    }
}
 
