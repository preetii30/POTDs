import java.util.*;
public class theatresquare {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        long m=sc.nextLong();
        long a=sc.nextLong();
        long t1=(n+a-1)/a;
        long t2=(m+a-1)/a;
        System.out.println(t1*t2);
    }
    
}
