public class summationProject {
    //{3,4,5,6,7,8,9,4,5,55,65,34};
    public static void cumulativeSum(int[] arr, int window_length){
        // calculate sum of fit window elements, (arr[0]+arr[1]+...+arr[k]
        int Sum = 0;
        //int result_arr[] = {};
        for (int i =0; i< window_length;i++){
            Sum += arr[i];
        }
        System.out.print("\n"+ Sum + " ");
        //result_arr[0] = Sum;

        for(int i=1; i < (arr.length - window_length); i++){
            // Sumi = sum(i-1) - arr[i-1] + arr[i+k-1]
            Sum += arr[i-1] + arr[i+window_length-1];
            //result_arr[i] = Sum;
            System.out.print( Sum + " ");
        }
        //return result_arr;
    }
    public static void main(){
        int res[] = {};
        int[] inp = {3,4,5,6,7,8,9,4,5,55,65,34};
        cumulativeSum(inp, 3);
    }
}
