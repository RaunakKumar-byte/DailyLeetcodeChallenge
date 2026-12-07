class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        char[] arr=hamsters.toCharArray();
        int fb=0;
        for(int i=0;i<n;i++){
            if(arr[i]=='H'){

                if(i>0 && arr[i-1]=='B'){
                    continue;
                }
                
                 if(i+1<n && arr[i+1]=='.'){
                    arr[i+1]='B';
                    fb++;
                
                }else if(i>0 && arr[i-1]=='.'){
                    arr[i-1]='B';
                    fb++;
                }
                else{
                    return -1;
                }
            }

        }
        return fb;
    }
}