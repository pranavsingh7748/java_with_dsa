package module_1.core_java.space_and_time.AuxiliarySpaceComplexity;

public class ConstantExtraSpace {

        public static void main(String[] args) {

            int[] arr = {10, 20, 30, 40};

            int sum = 0;

            for (int i = 0; i < arr.length; i++) {
                sum = sum + arr[i];
            }

            System.out.println(sum);
        }

}


// arr = Input memory O(n)
// sum = Extra memory O(1)
// i = Extra memory O(1)
//Auxiliary Space: O(1)