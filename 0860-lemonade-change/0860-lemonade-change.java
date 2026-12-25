class Solution {
    public boolean lemonadeChange(int[] bills) {
        int[] bag = new int[3];
        // 0 -> 5, 1 -> 10 , 2 -> 20 (index -> refers to values 5, 10 and 20).
        for(int i = 0; i < bills.length; i++){
            if(bills[i] == 5){
                bag[0]++;
            }
            else if(bills[i] == 10){
                if(bag[0] > 0){
                    bag[0]--;
                    bag[1]++;
                }
                else
                    return false;
            }
            else{
                if(bag[1] > 0 && bag[0] > 0){
                    bag[1]--;
                    bag[0]--;
                    bag[2]++;
                }
                else if(bag[0] >= 3){
                    bag[0] -= 3;
                    bag[2]++;
                }
                else
                    return false;
            }
        }
        return true;
    }
}