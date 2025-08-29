package LeetCodeProblems;

public class AliceAndBobPlayingFlowerGame {
    public long flowerGame(int n, int m){
        //Approach 1
        long count=0;
        for(int i = 1; i <=n; i++){
            for(int j=1; j<=m; j++){
                if((i+j)%2 == 1){
                    count++;
                }
            }
        }
        return count;

// Approach 2

//        long oddAlice = (n+1)/2;
//        long evenAlice = n/2;
//        long oddBob = (m+1)/2;
//        long evenBob = m/2;
//        return oddAlice*evenBob + evenAlice*oddBob;


// Approach 3
//        return (long) m * n/2;
    }

    public static void main(String[] args){
        int n = 3, m = 2;
        AliceAndBobPlayingFlowerGame aliceAndBobPlayingFlowerGame = new AliceAndBobPlayingFlowerGame();
        long result = aliceAndBobPlayingFlowerGame.flowerGame(n,m);
        System.out.println(result);
    }
}
