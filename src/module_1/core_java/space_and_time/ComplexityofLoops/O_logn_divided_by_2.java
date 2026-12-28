package module_1.core_java.space_and_time.ComplexityofLoops;

public class O_logn_divided_by_2 {
    public static void main(String[] args) {
        int n = 20;
        for (int i = n; i > 1; i /= 2) {
            System.out.println(i);
        }
    }
}
