package module_1.core_java.space_and_time;

public class BigOmega {
    public static void main(String[] args) {

/*
BIG-OMEGA (Ω)  = Lower Bound
                  Algorithm ki growth minimum kis rate se badhti hai.
*/


                int[] arr = {10, 20, 30, 40, 50};
                int target = 10;

                for (int i = 0; i < arr.length; i++) {

                    if (arr[i] == target) {
                        System.out.println("Found");
                        break;
                    }
                }
    }
}


// - Target first position par mil gaya.
//- Sirf ek comparison hua.
//Best Case: Ω(1)
//Remember: Big-Omega = Lower Bound.