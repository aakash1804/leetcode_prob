class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
            int a= mat.length;
            int b= mat[0].length;
            int [][]x=new int[r][c];
              if(a*b!=r*c){
                 return mat;
              }
         for(int i=0;i<a*b;i++){
            x[i/c][i%c]=mat[i/b][i%b];
         }
         return x;
    }
}