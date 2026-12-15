import Package1.RecursionClass;
public class App {
    public static void main(String[] args) throws Exception {
       //Call to SayHi
       RecursionClass.sayHi(5);
       System.out.print(" " + RecursionClass.countbackwards(5));
       System.out.println("\nSum is: " + RecursionClass.addBackwards(5));
       System.out.println("\nSum is: " + RecursionClass.factorial(5));
 
       for(int x = 0; x <=10; x++)
       {
        System.out.print(" " + RecursionClass.fibonacci(x));
       }
    }
}
