import java.util.Scanner;

class forloop {
    public static void main(String args[])
    {
       Scanner scan = new Scanner(System.in);
    //    System.out.println("number 1:");
    //    int a = scan.nextInt();
    //    System.out.println("Number 2:");
    //    int b = scan.nextInt();

    //    for(int i=a; i<=b;i=i+1)
    //    {
    //     System.out.println(i);
    //    }

    // int evencount = 0;
    // for(int i=1; i<=10; i=i+1)
    // {
    //     if(i%2==0)
    //     {
    //         evencount=evencount+1;
    //     } 
    // }
    // // System.out.println(oddcount);
    // System.out.println(evencount);

    int num = 100;
    int count = 0;

    for(int i=1; i<num; i=i+1)
    {
        if(i%3==0 && i%5==0){
            count = count+1;

            System.out.println(i);
        }
    }
    System.out.println("total count is : "+count);


    }
    
}

