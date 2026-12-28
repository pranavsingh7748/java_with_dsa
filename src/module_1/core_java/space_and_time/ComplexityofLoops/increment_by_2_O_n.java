package module_1.core_java.space_and_time.ComplexityofLoops;

public class increment_by_2_O_n {
    public static void main(String[] args) {
        int n = 20;
        for (int i = 0; i < n; i += 2) {
            System.out.println(i);
        }
    }
}


// Loop approximately n/2 times chalega.
// - Time: O(n)
//- Auxiliary Space: O(1)
