public class Main {
    public static void main(String[] args){
        int a = 20;
        int b = 10;
        int add = a +b;
        int sub = a - b;
        int multy = a * b;
        int devide = a / b;
        System.out.println("Addition: " + add);
        System.out.println("Subtraction: " + sub);
        System.out.println("Multiplication: " + multy);
        System.out.println("Division: " + devide);

        boolean one = a > b;
        boolean two = a > b && b > 0;

        System.out.println("Is a greater than b? " + one);
        System.out.println("Is a > b and b > 0? " + two);
    }
}
