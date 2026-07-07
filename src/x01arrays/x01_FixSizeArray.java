package x01arrays;

import java.util.stream.Stream;

public class x01_FixSizeArray {
    //
    // 001. Одномерные массивы - аналогия место хранения:
    // ---------------------------------------------
    /*
        здесь всё просто: мы можем задать массив сразу через инициализацию {} -
        в этом случае размерность установится автоматически.
        также помним, что при создании в Java массив будет заполняться null для объектов
        и нулями для примитивов.
        и, конечно, по классической математике индекс arr[length-1] указывает
        на последний элемент
    * */
    public static void main(String[] args) {
        String[] arrayOfFixLength = new String[5];
        String[] arrayOfNames = {"Иван", "Алексей", "Кирилл"};

        Stream.of(
                "",
                "Данные по одномерному массиву:",
                arrayOfFixLength.length + " --- длина фиксированного массива с размером установленым нами",
                arrayOfFixLength[0] + " --- такой массив инициализируется null",
                arrayOfNames.length + " --- длина массива с размером установленым инициализацией",
                arrayOfNames[0] + " --- первый элемент массива",
                arrayOfNames[arrayOfNames.length - 1] + " --- последний элемент массива",
                String.join(", ", arrayOfNames) + " --- содержание массива")
                .forEach(System.out::println);
    }
}
