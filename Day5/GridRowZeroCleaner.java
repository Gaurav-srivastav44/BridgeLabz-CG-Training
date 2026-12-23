
import java.util.Scanner;

/*6. Grid Row-Zero Cleaner (Without Chain Reaction)
Scenario
At GridLogic, a 3-by-3 status sheet ([[1,1,1],[1,0,1],[1,1,1]]) flags failed sectors using 0. Whenever a 0 appears, 
its entire row and entire column must turn to 0—careful not to turn the whole sheet into zeros accidentally while sweeping!
First record which rows and columns hold an original 0, then apply the zeroing cleanly in a second pass.
1. Two-Pass Rule: Record zero rows and zero columns separately before overwriting.
2. Print: Display all 3 updated rows.
Problem Requirement
Zero out every row and column containing an original 0 inside a 3-by-3 grid without cascading.
Sample Input


Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
Sample Output


[1, 0, 1]
[0, 0, 0]
[1, 0, 1]
 */
public class GridRowZeroCleaner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                if(arr[i][j] == 0){
                    for(int x=0; x<3; x++){
                        if(arr[x][j] == 1)arr[x][j] = -1;
                    }
                    for(int y=0; y<3; y++){
                        if(arr[i][y] == 1)arr[i][y] = -1;
                    }
                }
            }
        }

        System.out.println();
        System.out.println("Output :");
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                if(arr[i][j] == 1) System.out.print("1 ");
                else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }
    
}
