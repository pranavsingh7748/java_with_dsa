package module_1.core_java.space_and_time.ComplexityofLoops;

public class O_logn_multiply_by_2 {
    public static void main(String[] args) {
        int n = 20;
        for (int i = 1; i < n; i *= 2) {
            System.out.println(i);
        }
    }
}


// - Time: O(log n)
//- Auxiliary Space: O(1)