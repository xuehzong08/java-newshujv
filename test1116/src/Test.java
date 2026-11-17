import java.lang.reflect.Array;
import java.util.Arrays;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: 22826
 * Date: 2026-11-16
 * Time: 17:38
 */
public class Test {
    //排序算法1.插入排序
    public static void insertSort(int[] arr){
        for(int bound = 1; bound < arr.length ;bound ++){
            int val = arr[bound];
            int cur = bound -1;
            for(; cur>=0 ; cur--){
                if(arr[cur] > val){
                    arr[cur+1] = arr[cur];
                }else{
                    break;
                }
            }
            arr[cur+1] = val;
        }
    }

    public static void main(String[] args) {
        int[] arr = {9 ,5,2,7,6,8,3};
        insertSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
