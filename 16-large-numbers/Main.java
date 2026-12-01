import java.math.BigInteger;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        //BigInt();
        BigDec();
    }
    static void BigDec() {
        double a = 0.04;
        double b = 0.03;
        
        // double ans = a-b; 
        // System.out.println(ans); // output = 0.010000000000000002 (incorrect output)
        
        BigDecimal A = BigDecimal.valueOf(a);
        BigDecimal B = BigDecimal.valueOf(b);
        
        BigDecimal ans = A.subtract(B);
        System.out.println(ans); // output = 0.01 (correct output)
        
        //constant
        BigDecimal C = BigDecimal.TEN;
        System.out.println("constant: " + C);
        
        //constructor
        BigDecimal x = new BigDecimal("123497796634234.9880784667345341");
        BigDecimal y = new BigDecimal("23432342342.9807086329689");
        
        //Operations
        System.out.println("x: " + x);
        System.out.println("y: " + y);
        System.out.println("add: " + x.add(y));
        System.out.println("subtract: " + x.subtract(y));
        System.out.println("multiply: " + x.multiply(y));
        System.out.println("negate x: " + x.negate());
        System.out.println("x square: " + x.pow(2));
    }
    static void BigInt() {
        int a = 11;
        
        //convert int/long to BigInteger
        BigInteger A = BigInteger.valueOf(a);
        BigInteger B = BigInteger.valueOf(19);
        
        //convert BigInteger to int
        int c = B.intValue();
        System.out.println(c);
        
        //constructor
        BigInteger X = new BigInteger("1273632456768694557547");
        BigInteger Y = new BigInteger("8074506564642764547");
        
        //constant
        BigInteger C = BigInteger.TEN;
        System.out.println(C);
        
        //Operations
        BigInteger add = X.add(Y);
        System.out.println("Add: " + add);
        
        BigInteger sub = X.subtract(Y);
        System.out.println("Subtract: " + sub);
        
        BigInteger div = X.divide(Y);
        System.out.println("Divide: " + div);
        
        BigInteger rem = X.remainder(Y);
        System.out.println("Remainder: " + rem);
        
        //compareTo() method 
        if(X.compareTo(Y) > 0) {
            System.out.println("X is bigger");
        }
        
        System.out.println("Factorial: " + Factorial.fact(1000));
    }
}
