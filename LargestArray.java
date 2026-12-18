import java.util.Scanner;
class LargestArray{
    public static void main (String ar[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("size of number");
        int arr = sc.nextInt();

        int[] largest = new int[arr];
      System.out.println("enter values");
        for(int i=0;i<largest.length;i++){
            largest[i]=sc.nextInt();
        }
        int max = largest[0];
       for(int i=0;i<largest.length;i++){
        if(largest[i]>max){
            max=largest[i];
        }
       }
        System.out.println("largest is"+max);
       




        }
}