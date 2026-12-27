class Solution {
    public int minEatingSpeed(int[] piles, int h) {

int low = 1;
int high = 0;
for (int pile : piles) {
    high = Math.max(high, pile);
}

while(low<=high){
    int mid = low + (high - low) / 2;
     long hr = 0;
    for(int p : piles){
        hr = hr + ((long) mid+p-1)/mid;
    }

    if(hr<=h){
        high = mid -1;
    }else{
        low = mid +1;
    }
}
        
return low;

    }
}