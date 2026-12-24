import java.util.Scanner;

class EvenPlaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0, pos = 1;

        while (n > 0) {
            int d = n % 10;

            if (pos % 2 == 0)
                sum = sum + d;

            n = n / 10;
            pos++;
        }

        System.out.println(sum);
    }
}