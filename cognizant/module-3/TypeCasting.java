public class TypeCasting {
    public static void main(String[] args) {

        double d = 9.78;
        int i = (int) d;

        System.out.println("Double: " + d);
        System.out.println("Converted to int: " + i);

        int x = 10;
        double y = (double) x;

        System.out.println("Int: " + x);
        System.out.println("Converted to double: " + y);
    }
}