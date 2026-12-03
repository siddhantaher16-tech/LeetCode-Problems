class Solution {
    public boolean divisorGame(int n) {
        return n%2==0;
        // int cnt = 0;

        // while(n>1) {
        //     for(int i=n/2+1; i>0; i--) {
        //         if(n%i==0) {
        //             n-=i;
        //             cnt++;
        //             break;
        //         }
        //     }
        // }

        // return !(cnt%2==0);
    }
}