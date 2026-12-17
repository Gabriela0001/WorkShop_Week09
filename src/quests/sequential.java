package Quests;

public class Sequential {

    public static void buscar(int[] number, int search) {

        int comparisons = 0;

        for (int i = 0; i < number.length; i++) {

            comparisons++;

            System.out.println("Review: " + number[i]);

            if (number[i] == search) {

                System.out.println("Number found at index: " + i);
                System.out.println("Comparisons: " + comparisons);

                return;
            }
        }

        System.out.println("Number not found");
        System.out.println("Comparisons: " + comparisons);
    }
}
