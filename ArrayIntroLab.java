package arrayintrolab;

public class ArrayIntroLab {

    public static void main(String[] args) {

        int[] numbers = {12, 25, 7, 40, 18};

        System.out.println("FOR LOOP:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + ": " + numbers[i]);
        }

        System.out.println("\nWHILE LOOP:");
        int w = 0;
        while (w < numbers.length) {
            System.out.println("Index " + w + ": " + numbers[w]);
            w++;
        }

        System.out.println("\nDO-WHILE LOOP:");
        int d = 0;
        do {
            System.out.println("Index " + d + ": " + numbers[d]);
            d++;
        } while (d < numbers.length);

        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        System.out.println("\nSUM of elements: " + sum);

        int largest = numbers[0];
        for (int n : numbers) {
            if (n > largest) {
                largest = n;
            }
        }
        System.out.println("LARGEST element: " + largest);

        System.out.println("\nREVERSE ORDER:");
        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.println(numbers[i]);
        }
    }
}
