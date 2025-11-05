public class lastdigit {
    public static int getLastDigit(int n) {
        return Math.abs(n % 10);
    }

    public static void main(String[] args) {
        System.out.println(getLastDigit(197));   // 7
        System.out.println(getLastDigit(-197));  // 7
        System.out.println(getLastDigit(0));     // 0
    }
}
