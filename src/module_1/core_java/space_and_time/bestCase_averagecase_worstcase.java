package module_1.core_java.space_and_time;

public class bestCase_averagecase_worstcase {
    public static void main(String[] args) {



                int[] arr = {10, 20, 30, 40, 50};
                int target = 50;

                for (int i = 0; i < arr.length; i++) {

                    if (arr[i] == target) {
                        System.out.println("Found at index " + i);
                        break;
                    }
                }
    }
}


// Best Case	First position par element	O(1)
//Average Case	Beech mein element	O(n)
//Worst Case	Last position ya element absent	O(n)



//Best = Minimum work
//Average = Expected work
//Worst = Maximum work