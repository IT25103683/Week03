package Question3;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        System.out.println("Enter an expression with parantheses: ");
        String paran=input.next();

        StackArray stack=new StackArray(paran.length());

        if(stack.isBalance(paran)){
            System.out.println("The expression has balanced parentheses");
        }
        else {
            System.out.println("The expression has ïnbalanced parentheses");
        }

    }
}
