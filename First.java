//Step 1: StartStep
 //2: Initialize the array, the target value (22), and a status tracking flag (found = false).
 //Step 3: Loop through the array starting from index 0 to the end of the array.
 //Step 4: Check if the current array element matches the target value.
 //Step 5: If matched, print "Target found", set the status flag (found = true), and break (stop) the loop immediately.
 //Step 6: If loop ends and the status flag is still false, print "The target value not found".
//Step 7: Stop
public class First {
    public static void main(String args[]) {
        int arr[] = {20, 30, 22, 57, 25};
        int target = 22;
        boolean found = false; 
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println("Yes! the list having an item is 22");
                found = true;
                break;     
            }
        }
        if (!found) {
            System.out.println("The target value not found");
        }
    }
}
