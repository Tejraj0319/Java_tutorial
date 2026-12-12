
public class NarrowingCasting {
    public static void main(String[] args) {

        double a = 125.75;

        int b = (int) a;

        System.out.println("Double: " + a);
        System.out.println("Integer: " + b);

        // int to byte
        int x = 130;
        byte y = (byte) x; //cycle will start from -128 to 127, so 130 will become -126

        System.out.println("Original int: " + x);
        System.out.println("Converted byte: " + y);

        // Long to int
        long l = 10000000000000000L;
        int i = (int) l;
        System.out.println("Long to int: " + i);
    }
}
