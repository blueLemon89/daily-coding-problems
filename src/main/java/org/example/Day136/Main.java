package org.example.Day136;

/*
Given an N by M matrix consisting only of 1's and 0's, find the largest rectangle containing only 1's and return its area
 */
public class Main {
    public static int maxArea(int[][] matrix) {
        int ans = 0;
        int n = matrix.length;
        int m = matrix[0].length;
        int[][] width = new int[n][m]; // width[i][i] la chuoi 1 lien tiep tu 0 -> j cua hang i
        // tinh gia tri bien
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(matrix[i][j] == 1) {
                    width[i][j] = j == 0 ? 1 : width[i][j-1] + 1;
                }
                else width[i][j] = 0;
            }
        }
        // tinh tu o (i, j) nguoc len de tinh area
        // lay min width * height = area (do width bi gioi han boi min cua cac row nen se lay min)
        int area = 0;
        for(int i = n - 1; i >= 0; i--) {
            int minWidth = Integer.MAX_VALUE;
            for(int j = m-1; j >= 0; j--) {
                for(int row = i; row >= 0; row--) {
                    minWidth = Math.min(width[row][j], minWidth);
                    int height = i - row + 1;
                    area = Math.max(area, height * minWidth);
                }
            }
        }
        return area;

    }

    public static void main(String[] args) {
        int[][] matrix = {{1,0,1,1}, {1,1,1,1}, {1,1,1,1}, {0,1,0,0}};
        System.out.println(maxArea(matrix));
    }
}

/*
1 0 0 0
1 0 1 1
1 0 1 1
0 1 0 0
 ->
1 1 1 1
2 2 1 2
3 3 2 3
3 1 2 3
*/