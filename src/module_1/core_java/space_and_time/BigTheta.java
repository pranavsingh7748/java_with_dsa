package module_1.core_java.space_and_time;

public class BigTheta {
    public static void main(String[] args) {

/*
BIG-THETA (Θ)  = Tight Bound
                  Upper aur lower dono same growth ko represent karte hain.

Example:
Single loop running n times:

O(n)
Ω(n)
Θ(n)
*/

                int n = 5;

                for (int i = 0; i < n; i++) {
                    System.out.println("Hello");
                }
    }
}


// Time Complexity: Θ(n)
//Space Complexity: Θ(1)
//Remember: Big-Theta = Tight Bound.