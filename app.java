import java.util.Scanner;

public class app {
    public static void main(String[] args) {
        int choice = -1;
        Scanner scanner = new Scanner(System.in);
        while (choice != 0) {
            System.out.println("Menu");
            System.out.println("1. Tổng từ 1 đến n");
            System.out.println("2. Tính giai thừa");
            System.out.println("3. Kiểm tra số nguyên tố");
            System.out.println("0. Exit");
            System.out.println("Nhập vào lựa chọn: ");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    Sum();
                    break;
                case 2:
                    Factorial();
                    break;
                case 3:
                    checkPrime();
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("No choice");
            }
        }
    }
    public static void Sum() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập n: ");
        int n = Integer.parseInt(scanner.nextLine());
        int result = 0;
        for (int i = 1; i <= n; i++ ){
            result += i;
        }
        System.out.println("Tổng các số từ 1 đến " +n+" là: "+ result);
    }
    public static void Factorial() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập số tính giai thừa: ");
        int n = Integer.parseInt(scanner.nextLine());
        int result =1;
        for (int i = 1; i <= n; i++ ){
            result *= i;
        }
        System.out.println("Giai thừa "+ n+ " = "+ result);
    }
    public static void checkPrime(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào số: ");
        int num = Integer.parseInt(scanner.nextLine());
        boolean prime = false;
        for (int i =2; i <= num-1; i++ ){
            if(num % i==0){
                prime = true;
                break;
            }
        }
        if(!prime){
            System.out.println("Số "+ num+" là số nguyên tố");
        }else{
            System.out.println("Số "+ num+" Không là số nguyên tố");
        }
    }
}

