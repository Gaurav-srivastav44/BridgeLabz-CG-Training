/*1. Spiral Clockwise 3x3 Warehouse Shelf Walk
Scenario
Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly 
along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left 
column bottom-to-top, then the center cell.
Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
2. Output: Print all 9 visited bin numbers in spiral order.
Problem Requirement
Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
Sample Input


3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output


Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]   

1 2 3
4 5 6
7 8 9

*/

import java.util.Arrays;
import java.util.Scanner;

public class SpiralClockwise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        System.out.println("Enter the elements of the 3x3 grid:");
        for (int i=0; i<3; i++) {
            for (int j=0; j<3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        helper(arr);
    }
    public static void helper(int[][] arr) {
        int n = arr.length;
        int t=0, b=n-1, l=0, r=n-1;

        int[] ans = new int[n*n];
        int i=0;

        while (t<=b && l<=r) {
            for (int j=l; j<=r; j++) {
                ans[i++] = arr[t][j];
            }
            t++;
            for (int j=t; j<=b; j++) {
                ans[i++] = arr[j][r];
            }
            r--;
            if (t<=b) {
                for (int j=r; j>=l; j--) {
                    ans[i++] = arr[b][j];
                }
                b--;
            }
            if (l<=r) {
                for (int j=b; j>=t; j--) {
                    ans[i++] = arr[j][l];
                }
                l++;
            }
        }

        System.out.println(Arrays.toString(ans));
        
    }
}