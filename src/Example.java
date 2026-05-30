// Билет № 3. Задача
// Напишите код, с помощью которого можно перевернуть массив.
// Данное задание решите в простом блокноте или в Google-док.


import java.util.Arrays;

public class Example {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Исходный массив: " + Arrays.toString(arr));
        reverseInPlace(arr);
        System.out.println("Массив после работы метода reverseInPlace: " + Arrays.toString(arr));

    }
    public static void reverseInPlace(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
