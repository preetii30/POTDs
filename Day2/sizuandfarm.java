import java.util.*;

public class sizuandfarm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int sum = 0;
        while (t != 0) {
            int n = sc.nextInt();
            if (n % 2 == 0 || n % 4 == 0) {
                sum = n / 4 + 1;
            }
            System.out.println(sum);
            sum=0;
            t--;
        }
    }
}
