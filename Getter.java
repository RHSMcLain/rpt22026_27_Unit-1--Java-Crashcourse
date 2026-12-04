import java.util.Scanner;

public class Getter implements AutoCloseable{
    Scanner scanner = new Scanner(System.in);
    
    public String get(String prompt){
        System.out.println(prompt);
        String i = scanner.nextLine();
        return i;

    }
    
    public int getInt(String prompt){
        while(true){
            //ask the question
            System.out.println(prompt);
            //wait for input
            String i = scanner.nextLine();
            //try to convert it to an integer
            try{
                int n = Integer.parseInt(i);
                return n;
            }
            catch(Exception e){
                System.out.println("Not a number. Please try again");
            }
        }

        //return the integer when we get one
        //if it's not an integer, start over

    }

    @Override
    public void close()  {
        // TODO Auto-generated method stub
        scanner.close();
    }
}
