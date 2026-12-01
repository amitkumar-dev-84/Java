import java.util.*;
public class factono {
    public static void main(String argws[]){
        Scanner sc = new Scanner(System.in);
        int num;
        int fact = 1;
        System.out.println("Enter any positive integer : ");
        num = sc.nextInt();
        for(int i = 1; i<=num; i++){
            fact *= i;
        }
        System.out.println("factorial :" +fact);
    }
}
