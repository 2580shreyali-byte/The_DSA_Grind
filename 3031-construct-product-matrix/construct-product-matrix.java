class Solution {
    public int[][] constructProductMatrix(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int mod=12345;
        int N=m*n;
        int arr[]=new int[N];
        int idx=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[idx++]=grid[i][j]%mod;
            }
        }

        int []prefix=new int[N];
        int []suffix=new int[N];
        for(int i=0;i<N;i++){
            prefix[i]=1;
            suffix[i]=1;
        }
        for(int i=1;i<N;i++){
            prefix[i]=(int)((1L*prefix[i-1]*arr[i-1])%mod);
        }
        for(int i=N-2;i>=0;i--){
            suffix[i]=(int)((1L*suffix[i+1]*arr[i+1])%mod);
        }
        int [][] res=new int[m][n];
        idx=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                res[i][j]=(int)((1L*prefix[idx]*suffix[idx])%mod);
                idx++;
            }
        }
        return res;
    }
}