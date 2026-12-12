
public class WideningCasting {
    public static void main(String[] args) {

        byte a = 10;
        short b = a;
        int c = b;
        long d = c;
        float e = d;
        double f = e;

        System.out.println("Byte: " + a);
        System.out.println("Short: " + b);
        System.out.println("Int: " + c);
        System.out.println("Long: " + d);
        System.out.println("Float: " + e);
        System.out.println("Double: " + f);

        char ch = 'A';
        int ascii = ch;

        System.out.println("Character: " + ch);
        System.out.println("Integer value: " + ascii);
    }
}
