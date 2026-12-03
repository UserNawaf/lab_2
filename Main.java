import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // LAB #2
    // Nawaf Al Jehani
    // Dec 1, 2026


// Q7: Method
    public static int checkLength(String password) {
        int len = password.length();
        if (len >= 8) return 3;
        if (len >= 6) return 2;
        return 0;
    }

    public static int checkSpecialCharacters(String password) {
        for (char c : password.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) {
                return 2;
            }
        }
        return 0;
    }

    public static int checkUpperCaseLowerCase(String password) {
        boolean hasUpper = false;
        boolean hasLower = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            if (Character.isLowerCase(c)) hasLower = true;
        }

        if (hasUpper && hasLower) return 3;
        return 0;
    }


    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        // Q1 :
        String[] array_Q1 = {"cat", "dog", "red", "is", "am"};
        ArrayList<String> result = new ArrayList<>();
        int maxLength = 0;

        for (String word : array_Q1) {
            if (word.length() > maxLength)
            {
                maxLength = word.length();
                result.clear();
                result.add(word);
            }
            else if (word.length() == maxLength)
            {
                result.add(word);

            }

        }

        System.out.println(result);
        // Q2 :
        int[] array_Q2 = {1, 1, 1, 3, 3, 5};
        int[] occurs = {3, 1, 9};

        for (int occurs_new : occurs) {
            int count = 0;
            for (int num : array_Q2) {
                if (num == occurs_new)
                    count++;
            }
            System.out.println(occurs_new + " occurs " + count + "times");
        }
// add sccaner 

        // Q3 : sort

        //

        // scanner 


        int[] array_q3 = {1, 4, 17, 7, 25, 3, 100};
        int size = 3;
        int[] copy_array = array_q3.clone();
        Arrays.sort(copy_array);

        System.out.println(size + " largest elements of the said array are");
        for (int i = copy_array.length - 1; i >= copy_array.length - size; i--) {
            System.out.print(copy_array[i]+ "       ");
        }




        // Q5 :
        System.out.println("Enter size of the array: ");
        int size_Q5 = sc.nextInt();
        int[] array_q5 = new int[size];

        int choice;
        do {
            System.out.println("1 Accept elements");
            System.out.println("2 Display elements");
            System.out.println("3 Search element");
            System.out.println("4 Sort the array");
            System.out.println("5 Stop");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter " + size + "elements:");
                    for (int i = 0; i < size; i++) { // rename. 
                        array_q5[i] = sc.nextInt();
                    }
                    break;

                case 2:
                    System.out.println("Array: " + Arrays.toString(array_q5));
                    break;

                case 3:
                    System.out.print("Enter element to search: ");
                    int key = sc.nextInt();
                    int index = -1;
                    for (int i = 0; i < size; i++) {
                        if (array_q5[i] == key) {
                            index = i;
                            break;
                        }
                    }
                    if (index != -1)
                        System.out.println(key + " found at index " + index);
                    else
                        System.out.println(key + " not found");
                    break;


                    // sort 
                case 4:
                    Arrays.sort(array_q5);
                    System.out.println("Sorted: " + Arrays.toString(array_q5));
                    break;

                case 5:
                    System.out.println("Bye");
                    break;

                default:
                    System.out.println("Invalid choice, try again");
            }
        } while (choice != 5);

        sc.close();









        // Q7:



        System.out.print("Enter a password: ");
        String password = sc.nextLine();

        int totalScore = checkLength(password)
                + checkSpecialCharacters(password)
                + checkUpperCaseLowerCase(password);

        if (totalScore >= 8)
            System.out.println("Password is strong");
        else if (totalScore >= 5)
            System.out.println("Password is moderately strong");
        else
            System.out.println("Password is weaks");

        sc.close();







    }
}
