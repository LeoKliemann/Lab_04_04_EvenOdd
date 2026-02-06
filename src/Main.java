public class Main {
    public static void main(String[] arg)
    {
        //Declarations
        int numberToCheck = 15;
        int modulo = 2;
        int resultOfCheck;

        //Statements
        resultOfCheck = numberToCheck % modulo;
        System.out.println("If the result of mod is 0 then it is even, if it is 1 then it is odd. Your number is: " + resultOfCheck);
    }
}