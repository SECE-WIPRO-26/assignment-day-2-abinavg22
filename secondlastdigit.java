public class secondlastdigit {
    public static int getSecondLastDigit(int n) {
        n = Math.abs(n);
        if (n < 10)
            return -1;
        else
            return (n / 10) % 10;
    }

    public static void main(String[] args) {
        System.out.println(getSecondLastDigit(197));
        System.out.println(getSecondLastDigit(-197));  
        System.out.println(getSecondLastDigit(5));   
        System.out.println(getSecondLastDigit(1234));
    }
}
