class Literal{
    public static void main(String []ar){
        int [][]house={
            {1,2},
            {2,1},
            {3,1},
            {4,1}
        };
        for (int row=0;row<house.length;row++){
            for(int col=0;col<house[row].length;col++){
                System.out.print(house[row][col]+" ");
            }
            System.out.println();
        }
    }
}