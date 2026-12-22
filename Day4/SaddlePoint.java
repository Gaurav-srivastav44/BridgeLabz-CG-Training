/*3. Terrain Map Saddle-Point Lookout Spotter
Scenario
Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
1. Dual Condition: Cell must be minimum in its row and maximum in its column.
2. Output: Print the value and 1-based row/column position.
Problem Requirement
Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
Sample Input


Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
Sample Output



Saddle Point: 15 at (Row 3, Col 1)   */


import java.util.Scanner;

public class SaddlePoint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        for(int i=0; i<3; i++) {
            for(int j=0; j<3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i=0; i<3; i++){

            int rowMin = arr[i][0];
            int col = 0;
            for(int j=1; j<3; j++){
                if(arr[i][j] < rowMin){
                    rowMin = arr[i][j];
                    col = j;
                }
            }

            boolean found = true;
            for(int k=0; k<3; k++){
                if(arr[k][col] > rowMin){
                    found = false;
                    break;
                }
            }

            if(found){
                System.out.println("Saddle Point: " + rowMin);
                System.out.println("Row: " + (i+1) + ", Column: " + (col+1));
                return;
            }
        }


    }
}

