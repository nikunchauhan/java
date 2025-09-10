// import java.util.scanner;
// public class c2 {

//     Constructor
//     c2() {
//         System.out.println("Constructor is called!");
//         System.out.println("Hello, this is a SimpleObject.");
    
// }

// // public class Main {
//     public static void main(String[] args) {
//         // Creating object of SimpleObject
//        c2 obj = new c2();
// }

// }







import java.util.Scanner;

class c2 {
    private double num;  

    // Constructor
    public c2(double num) {
        this.num = num;
    }

    public boolean isZero() {
        boolean result = (num == 0);
        System.out.println("Zero = " + result);
        return result;
    }

    public boolean isPositive() {
        boolean result = (num > 0);
        System.out.println("Positive = " + result);
        return result;
    }

    public boolean isNegative() {
        boolean result = (num < 0);
        System.out.println("Negative = " + result);
        return result;
    }

    public boolean isOdd() {
        boolean result = (num % 2 != 0);
        System.out.println("Odd = " + result);
        return result;
    }

    public boolean isEven() {
        boolean result = (num % 2 == 0);
        System.out.println("Even = " + result);
        return result;
    }

    public boolean isPrime() {
        if (num <= 1 || num != Math.floor(num)) {
            System.out.println("Prime = false");
            return false;
        }
        int n = (int) num;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                System.out.println("Prime = false");
                return false;
            }
        }
        System.out.println("Prime = true");
        return true;
    }

    public boolean isArmstrong() {
        if (num != Math.floor(num) || num < 0) {
            System.out.println("Armstrong = false");
            return false;
        }
        int n = (int) num;
        int temp = n, digits = 0, sum = 0;
        
        while (temp > 0) {
            digits++;
            temp /= 10;
        }
        
        temp = n;
        while (temp > 0) {
            int d = temp % 10;
            sum += Math.pow(d, digits);
            temp /= 10;
        }
        
        boolean result = (sum == n);
        System.out.println("Armstrong = " + result);
        return result;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);//object
        System.out.print("Enter a number: ");
        double value = sc.nextDouble();//input

        c2 obj = new c2(value);

        obj.isZero();
        obj.isPositive();
        obj.isNegative();
        obj.isOdd();
        obj.isEven();
        obj.isPrime();
        obj.isArmstrong();

        // sc.close();
        }

}
//abstract is identified by : not having bodyy ..every method last semicolon




