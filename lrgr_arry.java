import java.util.Scanner;
public class lrgr_arry {

    public static void main(String[] args) {
        int [] num=new int[5];
        num[0]=10;
        num[1]=5;
        num[2]=1;
        num[3]=8;
        num[4]=6;
        int min=num[0];
        int max=num[0];
        for(int i=0;i<num.length;i++){
            if(num[i]<min){
                min=num[i];
            }
        }
                System.out.println(min);

            for(int j=0;j<num.length;j++) {
            if(num[j]>max)
            {
                max=num[j];
            }
        }
            System.out.print(max);
        
        }
    }
