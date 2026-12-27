class Solution {
    public boolean canAliceWin(int n) {

        int graduallydecreasingStone = 10;
        boolean alice = true;
        boolean bob = false;
        while (n > 0) {
            if (n >= graduallydecreasingStone) {
                n -= graduallydecreasingStone;
                graduallydecreasingStone--;

                alice = !alice;
                bob = !bob;
            } 
            else {
                return bob;
            }
        }

        return bob;
    }
}