import java.util.Scanner;
class Arrays{
    public static void main(String args[]){

    Scanner sc = new Scanner(System.in);

    System.out.println("enter size of array:");
    int size = sc.nextInt();

    int[] purchase = new int[size];

    System.out.println("enter datas:");
    for(int i=0;i  < purchase.length;i++){
        purchase[i]=sc.nextInt();
    }
    for(int i=0;i < purchase.length;i++){
        System.out.println(purchase[i]);
    }
    



    }
}