package opgave03;

public class Opgave3 {
    public static void main(String[] args) {
        System.out.println(product(19, 3));
        System.out.println(productRus(19, 3));
    }

    public static int product(int a, int b) {
        if (a == 0 || b == 0) {
            return 0;
        } else {
            return b + product(a - 1, b);
        }
    }

    public static int productRus(int a, int b) {
        if (a == 0) {
            return 0;
        }
        if (a % 2 == 0) {
            return productRus(a / 2, b * 2);
        } else {
            return productRus(a - 1, b) + b;
        }
    }
}
