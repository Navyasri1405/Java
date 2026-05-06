import java.util.*;
public class ForLoop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int i = sc.nextInt();
        for(int j=1;j<=i;j++){
            System.out.println(j);
        }
        sc.close();
    }
}
