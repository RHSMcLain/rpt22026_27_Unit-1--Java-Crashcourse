import java.util.Scanner;

public class Main {
    public static void main(String[] args) {         
        try (Scanner scanner = new Scanner (System.in)) {
            boolean shouldContinue = true;
            while(shouldContinue){
                System.out.println("What would you like to do? (G)reet,  (C)onvert Temp, or (Q)uit: ");
                String cmd = scanner.nextLine().toUpperCase();
                if (cmd.startsWith("G")){
                    greet(scanner);
                }
                else if (cmd.startsWith("C")){
                    convertTemp(scanner);
                }
                else if (cmd.startsWith("Q")){
                    shouldContinue = false;
                }
                else{
                    System.out.println("Je ne comprend pas.");
                }                
            }//end while loop
            System.out.println("Farewell");
            //Building a menu
        }



    }
    static void greet(Scanner scanner){
        System.out.println("What is your name? ");
        // Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        // scanner.close();
        // Add Another else if for your name (or some other input) 
        // that prints out something different
        if (name.startsWith("Ricky Bobby")){
            System.out.println("If you ain't first, you're last!");
        }
        else if(name.startsWith("Inigo")){
            System.out.println("I didn't kill your father.");
        }
        else{
            System.out.println("Hello " + name);
        }
    }
    static void convertTemp(Scanner scanner){
        //to create a variable, we: 
        // start wtih the type of data, then the name, then maybe set to a starting value
        System.out.println("What is the temperature (celsius)? ");
        String input = scanner.nextLine();
        try{
            int celsius = Integer.parseInt(input);
            //f =  c * 9/5 + 32
            double f = celsius * 9/5 + 32;
            double newC = (f-32) * 5/9;
            System.out.println("Hello World");
            System.out.println("Nice Day for a shortcut!"); //use sysout as a shortcut for printings
            System.out.println(f);
            System.out.println(newC);
        }
        catch(Exception e){
            System.out.println("That doesn't look like a number. Let's move on.");
        }
    }
}
