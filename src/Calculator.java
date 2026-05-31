import java.util.Scanner;

class Calculator{
    static int add(int a, int b){
        return a+b;
    }
    static double add(double a, double b){
        return a+b;
    }

    static int sub(int a, int b){
        return a-b;
    }

    static double sub(double a, double b){
        return a-b;
    }

    static int mul(int a, int b){
        return a*b;
    }

    static double mul(double a, double b){
        return a*b;
    }

    static int div(int a, int b){
        if(b == 0){
           throw new ArithmeticException("Cannot divisible by Zero.");
        }
        return a/b;
    }

    static double div(double a, double b){
        if(b == 0.0){
           throw new ArithmeticException("Cannot divisible by Zero.");
        }
        return a/b;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- Calculator ---");
        while(true){
            System.out.println("\n--- Choose the Option Below : ");
            System.out.println("1. Integer (Whole numbers)");
            System.out.println("2. Double (Decimal numbers)");
            System.out.println("3. Exit");
            int choice = sc.nextInt();

            if(choice == 3){
                System.out.println("GoodBye! Exiting....");
                break;
            }
            if(choice != 1 && choice != 2){
                System.out.println("Invalid Option! Try again....");
                continue;
            }

            System.out.println("Select the Operation Below : ");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiply");
            System.out.println("4. Division");
            int sl = sc.nextInt();

            try{
                if(choice == 1){
                    System.out.println("Enter first number : ");
                    int a = sc.nextInt();
                    System.out.println("Enter second number : ");
                    int b = sc.nextInt();
                    switch(sl){
                        case 1 -> System.out.println("Result : " + add(a,b));
                        case 2 -> System.out.println("Result : " + sub(a,b));
                        case 3 -> System.out.println("Result : " + mul(a,b));
                        case 4 -> System.out.println("Result : " + div(a,b));
                        default -> System.out.println("Invalid operation!");
                    }
                }
                else{
                    System.out.println("Enter first number : ");
                    double a = sc.nextDouble();
                    System.out.println("Enter second number : ");
                    double b = sc.nextDouble();
                    switch(sl){
                        case 1 -> System.out.println("Result : " + add(a,b));
                        case 2 -> System.out.println("Result : " + sub(a,b));
                        case 3 -> System.out.println("Result : " + mul(a,b));
                        case 4 -> System.out.println("Result : " + div(a,b));
                        default -> System.out.println("Invalid operation!");
                    }
                }
            }
            catch(ArithmeticException e){
                System.out.println("Error: "+ e.getMessage());
            }
            catch(Exception e){
                System.out.println("Error: Invalid input.");
                sc.nextLine();
            }
        }
        sc.close();
    }
}