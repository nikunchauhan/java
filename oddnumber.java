import java.util.Scanner;
public class oddnumber {
    public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
   int sum=0;
   int count=0;
   for(int i=1;i<100;i=i+2){
    sum=sum+i;
    count++;
   }
   System.out.println(sum);
System.out.println(count);









    }
}
