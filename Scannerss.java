import java.util.Scanner;
class Scannerss{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        Scanner sc1 = new Scanner(System.in);

        System.out.println("PLAYERS DETAILS");


        System.out.print("player name:" );
        String name = sc.nextLine();

        System.out.print("player initial:");
        char initial = sc1.next().charAt(0);

        System.out.print("winning amount:");
        double amount = sc1.nextDouble();


        System.out.println(name);
        System.out.println(initial);
        System.out.println(amount);



            }
}