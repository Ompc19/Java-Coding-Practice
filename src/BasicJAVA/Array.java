package BasicJAVA;

public class Array {
    public static void main(String[] args) {
        int[][] array = new int[][] {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };
        for(int row=0;row<array.length;row++){
            for(int col=0;col<array[row].length;col++){
                System.out.print(array[row][col]);
                System.out.print(" ");
            }
            System.out.println();
        }
        for(int row=0;row<array.length;row++){
            int maxelement = 0;
            for(int col=0;col<array[row].length;col++){
                if(maxelement <= array[row][col]){
                    maxelement = array[row][col];
                };
            }
            System.out.println("Row "+row+" maxelement = "+maxelement);
        }
    }
}
