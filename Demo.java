public class Demo {
    public static void main(String[] args) {
        //integers --> byte, short, int, long
        // binary(2), Octal(8), hexadecimal(16) number system
       // byte b = 5; (Decimal)
        //byte b = 0b101; //0-1 (Binary)
        //byte b = 05; // 0-7 (Octal)
        byte b = 0X5; // 0-15 (Hexadecimal)--> 0-9,A,B,C,D,E,F
        short s = 10;
        int i = 4000;
        long l = 1000000; // 10_00_000

        //Real numbers
        float f = 10.54f; // single precision
        //double d = 23.0987; // double precision --> standard way
        double d = 6.022e23; //6.022 * 10^23

        //character
        char c = 'a'; //'a'--> integer --> binary --> store

        //boolean
        boolean bool = false;

        System.out.println("Integer values --> " + b + " , " + s + " , " + i + " , " + l);
        System.out.println("Floating values --> " + f + " , " + d );
        System.out.println("Character values --> " + c);
        System.out.println("Boolean values --> " + bool);
    }
}
