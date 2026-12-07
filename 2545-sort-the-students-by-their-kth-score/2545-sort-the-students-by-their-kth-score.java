class Solution {
    public int[][] sortTheStudents(int[][] score, int k) {
       for(int z=0;z<score.length-1;z++){
         for(int i=0;i<score.length-1;i++){
               if(score[i][k] < score[i+1][k]) swap(score,i,i+1);
        }
     }
     return score;  
    }
    void swap(int [][]mat, int row1, int row2){
        for(int i=row1;i<row2;i++){
            for(int j=0;j<mat[i].length;j++){
                int tmp=mat[i][j];
                mat[i][j]=mat[i+1][j];
                mat[i+1][j]=tmp;
                }   
                 }
}
}