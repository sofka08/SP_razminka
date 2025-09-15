import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите первое число: ");
        int x = sc.nextInt();
        System.out.print("Введите второе число: ");
        int y = sc.nextInt();

        System.out.println("Выберите способ решения:");
        System.out.println("1: Умножение сложением");
        System.out.println("2: Умножение через квадраты");
        System.out.println("3: Умножение через массив");
        System.out.print("Ваш выбор: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Результат: " + add(x, y));
                break;
            case 2:
                System.out.println("Результат: " + square(x, y));
                break;
            case 3:
                System.out.println("Результат: " + array(x, y));
                break;
            default:
                System.out.println("Неверный выбор.");
        }
    }

    public static int add(int x, int y) {
        int rez = 0;
        for (int i = 0; i < Math.abs(y); i++) {
            rez += Math.abs(x);
        }
        if ((x < 0 && y > 0) || (x > 0 && y < 0)) {
            rez = -rez;
        }
        return rez;
    }

    public static int squa(int x) {
        int result = 0;
        for (int i = 0; i < Math.abs(x); i++) {
            result += Math.abs(x);
        }
        if(x < 0){
            result = result;
        }
        return result;
    }

    public static int square(int a, int b) {
        int sumS = squa(a + b);
        int AS = squa(a);
        int BS = squa(b);
        return (sumS - AS - BS) / 2;
    }

    public static int array(int x, int y) {
        int[] arr = new int[y];
        int rez = 0;
        for (int i = 0; i < y; i++) {
            arr[i] = x;
            rez += arr[i];
        }
        return rez;
    }
}