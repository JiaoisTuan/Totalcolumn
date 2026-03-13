import java.util.Scanner;

public class Total {
    public static void main(String[] args) {
        double[][] array = new double[3][3];
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(" Enter element in 2d array at position " + i + " | " + j +" : ");
                array[i][j] = input.nextDouble();
            }
        }
        int column = -1;
        do {
            System.out.print(" Which column do you want to calculate the sum in? ");
            column = input.nextInt();
            if (column > array.length - 1) {
                System.out.print(" Column Invalid ");
            }

        } while (column > array.length - 1);
        double total = 0;
        for (int i = 0; i < array.length; i++) {
            total += array[i][column];
        }
        System.out.print(" Total the column " + column +" in array is " +  total );
    }

}
