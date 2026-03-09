import java.util.Scanner;

class BasicCalculator {
    double num1;
    double num2;
    String operation;
    BasicCalculator(){}

    BasicCalculator(double num1,double num2,String operation){
        this.num1=num1;
        this.num2=num2;
        this.operation=operation;

    }

    double add(){
        return num1+num2;
    }
    double sub(){
        return num1-num2;
    }
    double multiply(){
        return num1*num2;
    }
    double divide(){
        if(num2==0){
            System.out.println("Cannot divide by 0");
            return 0;
        }
        return num1/num2;
    }

    void displayResult(double result){
        System.out.println("Result = "+result);
    }
    
}

class ScientificCalculator extends BasicCalculator {
   
    String mode;
    ScientificCalculator(){}


    ScientificCalculator(double num1, double num2, String operation, String mode) {
        super(num1, num2, operation);
        this.mode = mode;
    }

    ScientificCalculator(double num1, double num2, String operation) {
        super(num1, num2, operation);

    }

    ScientificCalculator(double num1, String mode) {
        this.num = num1;
        this.mode = mode;
    }

    ScientificCalculator(double num1) {
        this.num1 = num1;
    }

    ScientificCalculator(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    double power() {
        return Math.pow(num1, num2);
    };

    double square() {
        double result = num1 * num1;
        return result;
    }

    double sin(){
        if (mode.equalsIgnoreCase("radian")) {
            return Math.sin(num1);
        } else if (mode.equalsIgnoreCase("degree")) {
            return Math.sin(num1 * Math.PI / 180);
        }
        return 0.0;
    }

    double cos(){
        if (mode.equalsIgnoreCase("radian")) {
            return Math.cos(num1);
        } else if (mode.equalsIgnoreCase("degree")) {
            return Math.cos(num1 * Math.PI / 180);
        }
        return num1;
    };

    double tan(){
        if (mode.equalsIgnoreCase("radian")) {
            return  Math.tan(num1);
        } else if (mode.equalsIgnoreCase("degree")) {
            return Math.tan(num1 * Math.PI / 180);
        }
        return num1;
    };

    double squareroot() {
        return Math.sqrt(num1);
    }

}

public class Calculator {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        boolean calculate=true;
      while (calculate) {
            System.out.println("Please Enter your choice\n1.Basic Calculator\n2.Advance Calculator\n3.Exit\n");
            double choice = sc.nextDouble();
            double result;
            if (choice == 1) {

                System.out.println("Choose Operation \n1.  +\n2.  -\n3.  *\n4.  /");
                String op = sc.next();
                System.out.print("Enter the first number : ");
                double n1 = sc.nextDouble();
                System.out.println("Enter the second number : ");
                double n2 = sc.nextDouble();
                BasicCalculator bc1 = new BasicCalculator(n1, n2, op);
                switch (op) {
                    case "+":
                        c1.result = bc1.add();
                        bc1.displayResult(c1.result);
                        break;
                    case "-":
                        c1.result = bc1.sub();
                        bc1.displayResult(c1.result);
                        break;
                    case "*":
                        c1.result = bc1.multiply();
                        bc1.displayResult(c1.result);
                        break;
                    case "/":
                        c1.result = bc1.divide();
                        bc1.displayResult(c1.result);
                        break;
                    default:
                        System.out.println("invalid choice! try again");
                        break;

                }
            } else if (choice == 2) {
                ScientificCalculator bc1=new ScientificCalculator();
                System.out.println("Plaese enter your choice \n1.Add(+)\n2.Subract(-)\n3.Multiply(*)\n4.division(/)\n5.Find Power(^)\n6.Square(^2)\n7.Sin value(sin)\n8.Cos value(cos)\n9.Tan value(tan)\n10.Square root(sr)");
                int ch = sc.nextInt();
                if (ch==1 || ch==2 || ch==3 || ch==4 || ch==5) {
                    System.out.print("Enter the first number : ");
                    double n1 = sc.nextDouble();
                    System.out.print("Enter the second number : ");
                    double n2 = sc.nextDouble();
                    bc1 = new ScientificCalculator(n1, n2, ch);

                } else if (ch==6 || ch==10) {
                    System.out.print("Enter the number : ");
                    double val = sc.nextDouble();
                    bc1 = new ScientificCalculator(val);
                } else if (ch==7 || ch==8 || ch==9) {
                    System.out.print("Enter the value : ");
                    double val = sc.nextDouble();
                    System.out.print("Enter the mode (degree/radian)");
                    String mode = sc.next();
                    bc1 = new ScientificCalculator(val, mode);
                } else {
                    System.out.print("Invalid choice !");
                }

                switch (ch) {
                    case 1:
                        c1.result = bc1.add();
                        bc1.displayResult(c1.result);
                        break;
                    case 2:
                        c1.result = bc1.sub();
                        bc1.displayResult(c1.result);
                        break;
                    case 3:
                        c1.result = bc1.multiply();
                        bc1.displayResult(c1.result);
                        break;
                    case 4:
                        c1.result = bc1.divide();
                        bc1.displayResult(c1.result);
                        break;
                    case 5:
                        c1.result = bc1.power();
                        System.out.println(bc1.power());
                        bc1.displayResult(c1.result);

                        break;
                    case 6:
                        c1.result = bc1.sin();
                        bc1.displayResult(c1.result);
                        break;
                    case 7:
                        c1.result = bc1.cos();
                        bc1.displayResult(c1.result);
                        break;
                    case 8:
                        c1.result = bc1.tan();
                        bc1.displayResult(c1.result);
                        break;
                    case 9 :
                        c1.result = bc1.square();
                        bc1.displayResult(c1.result);
                        break;
                    case 10 :
                        c1.result = bc1.squareroot();
                        bc1.displayResult(c1.result);
                        break;
                    default:
                        System.out.println("invalid choice! try again");
                        break;

                }

            }
        }



    }


}
      