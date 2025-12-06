import java.util.*;
public class newpalindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t!=0){
            String s=sc.next();
            if(s.length()<=3){
                System.out.println("NO");
                t--;
               continue;
            }
            char[] arr=s.toCharArray();
            Arrays.sort(arr);
             int val=0;
            for(int i=0;i<arr.length-1;){
                int cnt=1;
                while(arr[i]==arr[i+1]){
                    cnt++;
                    i++;
                    if(i==arr.length-1) break;
                }
                if(cnt>=2) val++;
                i++;
              if(i==arr.length-1) break;
            }
            if(val>=2) System.out.println("YES");
            else System.out.println("NO"); 
             t--;  
        }
    }
    
}
