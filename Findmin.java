public class Findmin{
    public static void main(String[] args) {
        // Scanner in = new Scanner(System.in);
        int [] arr = {1,23,4,21,3};
        System.out.println(min(arr));

    }

    static int min(int[] arr){
        int key = arr[0];
        for(int i =0;i<arr.length;i++){
            if(arr[i]<key){
                key = arr[i];
            }
        }
        return key;

    }
}