import java.util.List;

public class Main {
    static int sum(int a, int b) {
        int c = a + b;
        return c;
    }

    static void printSum(int a, int b) {
        a = 10;
        int c = sum(a, b);
        System.out.println(c);
    }

    static void changeValuesOfParams(int a, int b, Color enumValue, List<String> array) {
        a = 100;
        b = 200;

        enumValue = Color.RED;

        System.out.println("A в функции = " + a);
        System.out.println("B в функции = " + b);
        System.out.println("Enum в функции = " + enumValue);

        array.add("World");
    }

    static int[] squareArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = array[i] * array[i];
        }

        return array;
    }

    //    возвращает строку в верхнем регистре
    static String formatText(String text) {
//        .toLowerCase() -> я люблю питьпивоизапивать водкой
        return text.toUpperCase(); // я ЛюБлю ПиТьПиВоИЗаПиВаТь Водкой -> Я ЛЮБЛЮ ПИТЬПИВОИЗАПИВАТЬ ВОДКОЙ
    }

    static String formatText(String text, boolean toUpperCase) {
        if (toUpperCase) return text.toUpperCase();

        return text.toLowerCase();
    }

    // Метод formatText(String text, int start, int end), который возвращает подстроку, начиная с индекса start и заканчивая end, переведённую в верхний регистр.
    static String formatText(String text, int start, int end) {
        String substring = text.substring(start, end);
//        return text.substring(start, end).toUpperCase();
        return substring.toUpperCase();
    }

    static boolean containsSubstring(String text, String substring) {
        return text.contains(substring);
    }

    // йцукенгшщзхъ
    // цукеш

    static boolean indexOfSubstring(String text, String substring) {
        return text.indexOf(substring) >= 0;
    }

    // banana
    // replaceCharacter(banana, a, o) -> bonono

    static String replaceCharacter(String text, char oldChar, char newChar) {
        return text.replace(oldChar, newChar);
    }

    // я очень люблю учиться в вузе
    // replaceCharacter(я очень люблю учиться в вузе, люблю, ненавижу) -> я очень ненавижу учиться в вузе
    static String replaceCharacter(String text, String from, String to) {
        return text.replace(from, to);
    }

    enum Color {
        WHITE,
        BLACK,
        RED;
    }

    public static void main(String[] args) {
        /*
        функция - некий блок кода, который в результате своей работы отдает данные.
        Функция суммы двух чисел: на вход два числа, на выходе их сумма

        процедура - некий блок кода, который в результате своей работы НЕ отдает данные.
        Он например их печатает или же изменяет.

        метод - функция или процедура, относящаяся к классу
         */

        /*int d = sum(10, 15);
        System.out.println(d);
        System.out.println(sum(5, 6));

        printSum(5, 6);

        int a = 350;
        int b = 700;
        Color enumValue = Color.BLACK;

        List<String> array = new ArrayList<>();
        array.add("Hello");

        changeValuesOfParams(a, b, enumValue, array);

        System.out.println("A в мейне = " + a);
        System.out.println("B в мейне = " + b);
        System.out.println("Enum в мейне = " + enumValue);
        System.out.println(array);

        int[] customArray = {
                1, 2, 3, 4, 5, 6, 7, 8
        };

        customArray = squareArray(customArray);

        for (int el : customArray) {
            System.out.print(el + ", ");
        }*/

        String result = formatText("hello WoRlD");
        System.out.println(result);

        String uppered = formatText("hello WoRlD", true);
        String lowered = formatText("hello WoRlD", false);
        System.out.println(uppered);
        System.out.println(lowered);

        String substringResult = formatText("ЛЯЛЯЛЯЛ АААА ЛЛЛВ ЬАВБАЬБЫВ УКДЦЖКЦУЖДЛКДЖЛ СЛЯДЖЧЛСЯЖДЧЛД МЧХСЪМХЪЧСХЪМСЧХМ ВХЪЫФВХЪФВЫЪХ СХЧЯЪСЧЯХСЪЯЧ СХЧЯЪЪСХЧЯ ВФЫВЫФ", 10, 15);
        System.out.println(substringResult);

        boolean isContainsSubstr = containsSubstring("паылвьсьлдаожтдимп стовфщлаомпртшощыьфлх0шаомщшыьадтсщыломтьщзывоаптршовл", "самолет");
        System.out.println(isContainsSubstr);
    }
}