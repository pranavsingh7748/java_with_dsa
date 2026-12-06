package module_1.core_java.space_and_time;

public class BigO {
    public static void main(String[] args) {

          /*
BIG-O (O)       = Upper Bound
                  Algorithm ki growth maximum kis rate se badh sakti hai.


*/

            int n = 5;

            for (int i = 0; i < n; i++) {
                System.out.println(i);
            }
        }
    }

    // - Loop 5 times execute hoga.
//- Agar n = 100, toh 100 times execute hoga.
//Time Complexity: O(n)
//Space Complexity: O(1)
//Remember: Big-O = Upper Bound.


    /*
BIG-OMEGA (Ω)  = Lower Bound
                  Algorithm ki growth minimum kis rate se badhti hai.

BIG-THETA (Θ)  = Tight Bound
                  Upper aur lower dono same growth ko represent karte hain.

Example:
Single loop running n times:

O(n)
Ω(n)
Θ(n)
*/

