import java.util.*;
public class nextround {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int count=0;
        ArrayList<Integer> list=new ArrayList<>();
        while(n!=0){
            int a=sc.nextInt();
            list.add(a); 
            n--;
        }
        int m=list.get(k-1);
        for(int x:list){ 
         if(x>=m && x>0) count++;
            }
        System.out.println(count);
    }
}
