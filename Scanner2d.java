import java.util.Scanner;
class Scanner2d{
    public static void main(String ar[]){
        Scanner sc = new Scanner(System.in);
         
        System.out.println("enter row size");
        int row = sc.nextInt();

        System.out.println("enter col size");
        int col = sc.nextInt();

        int[][] house = new int[row][col];

        for(int r=0;r<house.length;r++)
        {
            for(int c=0;c<house[r].length;c++){
                System.out.println("enter the position"+r+","+c);
                house[r][c]=sc.nextInt();
            }
               

        int[][] building = new int[row][col];

        for(int r1=0;r1<building.length;r1++)
        {
            for(int c=0;c<building[r1].length;c++){
                System.out.println("enter the position"+r1+","+c);
                building[r1][c]=sc.nextInt();
            }
        }
        int[][] result= new int[row][col];
       for(int r2=0;r2<result.length;r2++)
        {
            for(int c=0;c<result[r2].length;c++){
                result[r2][c]=house[r2][c]+building[r2][c];
                
            }
        }




        for(int r3=0;r3<result.length;r3++)
        {
            for(int c=0;c<result[r3].length;c++){
                System.out.print(result[r3][c]+" ");
               }
               System.out.println();
}}
}
}