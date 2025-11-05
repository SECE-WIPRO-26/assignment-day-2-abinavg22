public class Even {
    public static int isEven(int n) {
        if (n % 2 == 0)
            return 2;
        else
            return 1;
    }

    public static void main(String[] args) {
        System.out.println(isEven(10));   // 2
        System.out.println(isEven(7));    // 1
        System.out.println(isEven(0));    // 2
        System.out.println(isEven(-4));   // 2
    }
}
