import java.util.*5h;

public class Searchin2DArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the 2D array:");
        int[][] arr = new int[3][3];

        for(int i =0;i<3;i++){
            for(int j =0;j<3;j++){
                arr[i][j] = in.nextInt();

            }
        }

        System.out.println("Enter the target ELement:");
        int target = in.nextInt();

        int[] ans = Search(arr,target);
        System.out.println(Arrays.toString(ans));



    }

    static int[] Search(int[][] arr , int target){
        for(int i =0 ; i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j] == target){
                   return new int[]{i,j};
                }  
            }
        }
        return new int[]{-1,-1};
    }
}
