package app;

public class ArrayUtils {

    @MethodInfo(
            name = "sum",
            returnType = "int",
            description = "Returns the sum of all elements in the array."
    )
    @Author(firstName = "Mykhailo", lastName = "Hordiichuk")
    public static int sum(int[] arr) {
        int s = 0;
        for (int v : arr) s += v;
        return s;
    }

    @MethodInfo(
            name = "max",
            returnType = "int",
            description = "Returns the maximum element of the array."
    )
    @Author(firstName = "Mykhailo", lastName = "Hordiichuk")
    public static int max(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        int m = arr[0];
        for (int v : arr) if (v > m) m = v;
        return m;
    }
}
