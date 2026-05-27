import java.util.Scanner;

public class assignment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner input = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter first integer: ");
        int a = input.nextInt();

        System.out.print("Enter second integer: ");
        int b = input.nextInt();

        // Arithmetic operations
        int addition = a + b;
        int subtraction = a - b;
        int multiplication = a * b;

        // Display results
        System.out.println("\nResults:");
        System.out.println("Addition = " + addition);
        System.out.println("Subtraction = " + subtraction);
        System.out.println("Multiplication = " + multiplication);

        // Division and modulus check
        if (b != 0) {
            int division = a / b;
            int modulus = a % b;

            System.out.println("Division = " + division);
            System.out.println("Modulus = " + modulus);
        } else {
            System.out.println("Division and Modulus cannot be performed because divisor is 0.");
        }

        input.close();
        
        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        
        /*
         * Assignment: Create a program that uses both pre and post increment/decrement operators. 
         * Input: • An integer n. Expected Output: • Show the result of incrementing and decrementing n using both ++n, n++, --n, and n--. 
         */
        
        // Taking input from user
        System.out.print("Enter an integer: ");
        int n = input.nextInt();

        // Pre-increment
        System.out.println("Pre-increment (++n) = " + (++n));

        // Post-increment
        System.out.println("Post-increment (n++) = " + (n++));
        System.out.println("Value of n after post-increment = " + n);

        // Pre-decrement
        System.out.println("Pre-decrement (--n) = " + (--n));

        // Post-decrement
        System.out.println("Post-decrement (n--) = " + (n--));
        System.out.println("Value of n after post-decrement = " + n);

        input.close();
        
        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        
        /*
         * Assignment: Write a program that performs various operations using the compound assignment operators +=, -=, *=, /=, and %=.
         *  Input: • A single integer x. 
         *  Expected Output: • Modify x with each of the compound operators and print the result after each operation.
         */
        
        // Taking input from user
        System.out.print("Enter an integer: ");
        int x = input.nextInt();

        // += operator
        x += 5;
        System.out.println("After x += 5 : " + x);

        // -= operator
        x -= 3;
        System.out.println("After x -= 3 : " + x);

        // *= operator
        x *= 2;
        System.out.println("After x *= 2 : " + x);

        // /= operator
        x /= 4;
        System.out.println("After x /= 4 : " + x);

        // %= operator
        x %= 3;
        System.out.println("After x %= 3 : " + x);

        input.close();
        
        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        
        /*
         * Assignment: Write a program that uses logical AND (&&), OR (||), and NOT (!) operators to evaluate multiple conditions. 
         * Input: • Two boolean variables x and y. 
         * Expected Output: • Show the result of each logical operation. 
         */

        
        // Taking boolean inputs
        System.out.print("Enter value for z (true/false): ");
        boolean z = input.nextBoolean();

        System.out.print("Enter value for y (true/false): ");
        boolean y = input.nextBoolean();

        // Logical operations
        System.out.println("\nResults:");
        System.out.println("z && y = " + (z && y)); // Logical AND
        System.out.println("z || y = " + (z || y)); // Logical OR
        System.out.println("!z = " + (!z));         // Logical NOT on x
        System.out.println("!y = " + (!y));         // Logical NOT on y

        input.close();
        
        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        /*
         * Assignment: Write a program that demonstrates the use of bitwise operators like &, |, ^, ~, <<, and >>. 
         * Input: • Two integers a and b. 
         * Expected Output: • Show the result of bitwise AND, OR, XOR, NOT, and shift operations. 
         */
        
        // Taking input from user
        System.out.print("Enter first integer (v): ");
        int v = input.nextInt();

        System.out.print("Enter second integer (m): ");
        int m = input.nextInt();

        // Bitwise operations
        System.out.println("\nResults:");
        System.out.println("v & m  = " + (v & m));   // AND
        System.out.println("v | m  = " + (v | m));   // OR
        System.out.println("v ^ m  = " + (v ^ m));   // XOR
        System.out.println("~v     = " + (~v));      // NOT
        System.out.println("v << 1 = " + (v << 1));  // Left Shift
        System.out.println("v >> 1 = " + (v >> 1));  // Right Shift

        input.close();
        
        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        /*
         * Assignment: Write a program that uses the ternary operator to evaluate whether a number is even or odd. 
         * Input: • An integer num. 
         * Expected Output: • Print whether num is "Even" or "Odd" based on the evaluation.
         */
        
        // Taking input from user
        System.out.print("Enter an integer: ");
        int num = input.nextInt();

        // Using ternary operator
        String result = (num % 2 == 0) ? "Even" : "Odd";

        // Display result
        System.out.println("The number " + num + " is " + result);

        input.close();
        
        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        /*
         * Assignment: Create a program that uses a mix of arithmetic, relational, and logical operators to evaluate a complex condition. 
         * Input: • Three integers, a, b, and c. 
         * Expected Output: • Evaluate if (a + b > c) && (b != 0) is true and display the result. 
         */
        
        // Taking input from user
        System.out.print("Enter value for firstNumber: ");
        int firstNumber = input.nextInt();

        System.out.print("Enter value for secondNumber: ");
        int secondNumber = input.nextInt();

        System.out.print("Enter value for targetValue: ");
        int targetValue = input.nextInt();

        // Evaluating condition
        boolean result1 = (firstNumber + secondNumber > targetValue) 
                         && (secondNumber != 0);

        // Display result
        System.out.println("\nCondition (firstNumber + secondNumber > targetValue) "
                + "&& (secondNumber != 0) is: " + result1);

        input.close();




	}

}
