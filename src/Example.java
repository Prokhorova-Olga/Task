// Билет № 3. Задача
// Напишите код, с помощью которого можно разделить строку на части.
// Код должен работать для строк любого размера и любого содержания.
// Размер частей вы устанавливаете самостоятельно.


import java.util.ArrayList;
import java.util.List;

public class Example {
    public static void main(String[] args) {

        String number = "";
        Example example = new Example();
        System.out.println(example.stringSeparator(number, 9));

    }

    public List<String> stringSeparator(String string, int partString) {
        if (string == null) {
            throw new IllegalArgumentException("Строка не должна быть null");
        }
        if (partString <= 0) {
            throw new IllegalArgumentException("Размер части должен быть положительный");
        }
        ArrayList<String> result = new ArrayList<>();
        int start = 0;
        while (start < string.length()) {
            int end = start + partString;
            if (end > string.length()) {
                end = string.length();
            }
            String output = string.substring(start, end);
            result.add(output);
            start += partString;
        }
        return result;
    }


}










