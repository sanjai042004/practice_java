import java.util.Random;
import java.util.Scanner;

class nestedloop {

    public static void main(String args[]) {
        // for(int i = 1; i<= 3; i=i+1){

        // for(int count =1; count<=2;count = count+1) {

        // System.out.println("karthick");
        // }

        // }

        // for (int j = 1; j <= 3; j = j + 1) {

        //     for (int count = 1; count <= j; count = count + 1) {

        //         System.err.print("*");
        //     }
        //     System.out.println();
        // }

        //white loop


        // int j=1;
        // while(j<=2)
        // {
        //     System.out.println(j);
        //     j++;

        // }

        //generator random number until the number is generatore random number is 5

    //     Random rand = new Random();
    //    int newnum = 0;
       
    //     while(newnum!=5)
    //     {
    //         newnum = rand.nextInt(11);
    //         System.out.println(newnum);
    //     }

    //Do while loop

    // int count = 0;

    // do{
    //     System.out.println("john");
    //     count = count+1;

    // } while(count<=1);

    Scanner scan = new Scanner(System.in);
    int count = 0;
    do{
        System.out.println("Enter the Number >10: ");
        count = scan.nextInt();

    }while(count<10);

    }

}
