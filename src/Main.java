import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        System.out.println("Задача №1");

        System.out.println("Задача №1");


        int[] arr = new int[]{1, 2, 3};

        System.out.println(Arrays.toString(arr));

        float[] arr1 = {1.57f, 7.654f, 9.986f};
        System.out.println(Arrays.toString(arr1));

        String[] shop = {" Яблоки ", " апельсины ", " мандарины ", "ананас"};
        System.out.println(" В магазине есть " + Arrays.toString(shop));


        System.out.println("Задача №2");

        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.println(arr[i]);
            } else {
                System.out.println(arr[i] + ",");
            }
        }
        for (int i = 0; i < arr1.length; i++) {
            if (i == arr1.length - 1) {
                System.out.println(arr1[i]);
            } else {
                System.out.println(arr1[i] + ",");
            }
        }
        for (int i = 0; i < shop.length; i++) {
            if (i == shop.length - 1) {
                System.out.println(shop[i]);
            } else {
                System.out.println(shop[i] + ",");
            }
        }

        System.out.println("Задача №3");

        for (int i = arr.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(arr[i]);
            } else {
                System.out.println(arr[i] + ",");
            }
        }

        for (int i = arr1.length - 1; i >= 0; i--)
            if (i == 0) {
                System.out.println(arr1[i]);
            } else {
                System.out.println(arr1[i] + ",");

            }

        for (int i = shop.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.println(shop[i]);
            } else {
                System.out.println(shop[i] + ",");
            }
        }

        System.out.println("Задача №4");

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                arr[i] = arr[i] + 1;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}



























