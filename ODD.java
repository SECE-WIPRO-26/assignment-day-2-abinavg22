public class ODD {
    public static int isOdd(int n) {
        if (n % 2 != 0)
            return 2;
        else
            return 1;
    }

    public static void main(String[] args) {
        System.out.println(isOdd(11));   // 2
        System.out.println(isOdd(8));    // 1
        System.out.println(isOdd(0));    // 1
        System.out.println(isOdd(-9));   // 2
    }
}
