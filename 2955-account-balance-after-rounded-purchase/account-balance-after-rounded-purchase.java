class Solution {
    public int accountBalanceAfterPurchase(int purchaseAmount) {
        int digit=purchaseAmount%10;
        int diff=10-digit;
        return (digit<5)?100-(purchaseAmount-digit):100-(purchaseAmount+diff);



    }
}