import java.util.*;
public class cf1789B {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        for(int k=1;k<=t;k++){
            int n=sc.nextInt();
            String s=sc.next();
            int first=-1;
            int last=-1;
            int count=0;
            for(int i=0;i<n/2;i++){
                if(s.charAt(i)!=s.charAt(n-1-i)){
                    if(count==0){
                        first=i;
                    }
                    last=i;
                    count++;
                }
            }
            if(count==0 || last-first+1==count){
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
        }
    }
}