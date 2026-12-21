/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.projectcalculator;

/**
 *
 * @author HP
 */
public class ProjectCalculator {

    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        char again;

        do {
            System.out.print("Enter first number: ");
            double a = input.nextDouble();

            System.out.print("Enter operator (+, -, *, /, ^, r for square root): ");
            char op = input.next().charAt(0);

            if (op == 'r') {
                if (a < 0) {
                    System.out.println("Error: cannot take square root of a negative number");
                } else {
                    System.out.println("Result = " + Math.sqrt(a));
                }
            } else {
                System.out.print("Enter second number: ");
                double b = input.nextDouble();

                switch (op) {
                    case '+':
                        System.out.println("Result = " + (a + b));
                        break;
                    case '-':
                        System.out.println("Result = " + (a - b));
                        break;
                    case '*':
                        System.out.println("Result = " + (a * b));
                        break;
                    case '/':
                        if (b == 0) {
                            System.out.println("Error: cannot divide by zero");
                        } else {
                            System.out.println("Result = " + (a / b));
                        }
                        break;
                    case '^':
                        System.out.println("Result = " + Math.pow(a, b));
                        break;
                    default:
                        System.out.println("Invalid operator");
                }
            }

            System.out.print("Do you want to calculate again? (y/n): ");
            again = input.next().charAt(0);
            System.out.println();

        } while (again == 'y' || again == 'Y');

        System.out.println("Goodbye!");
        input.close();
    }
}
    


    }
}
