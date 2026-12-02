class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int arr[] = new int[n];
        int curr = 0 ;
        for(int i = 0 ; i< bookings.length ; i++){
            int fir = bookings[i][0];
            int las = bookings[i][1];
            int sum = bookings[i][2];
            
            for(int j = fir ; j<=las ; j++){
                arr[j-1] += sum;
            }
        }
        return arr;
        
    }
}