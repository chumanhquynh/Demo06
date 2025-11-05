package Core31;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Calculation calculation = new Calculation();
        int result1 = calculation.getTotal();
        System.out.println("Result 1: " + result1);

        int result2 = calculation.getMultiple();
        System.out.println("Result 2: " + result2);

        Program program = new Program();
        int result3 = program.getSub();
        System.out.println("Result 3: " + result3);
    }

    public int getSub() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap num 1: ");
        int num1 = sc.nextInt();
        System.out.println("Nhap num 2: ");
        int num2 = sc.nextInt();
        int result = num1 - num2;

        return result;
    }
}
