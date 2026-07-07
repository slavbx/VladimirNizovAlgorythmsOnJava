package x01arrays;

import java.util.Arrays;

// 003. Проблемы массива и их наивные "решения" без введения дополнительных оберток
// или как работает "ручная гибкость":
// ------------------------------------------------------------------
public class x03_FlexibleArray_viaCopy {
    public static void main(String[] args) {
        //
        // 003.1.1. ручное расширение массива через копирование
        /*
        это типичный кейс: массив с фиксированным размером достиг максимального размера,
        а нужно добавить в него ещё один элемент.
        мы создаём временный массив, размер которого на 1 больше, чем у имеющегося,
        перекладываем в него все элементы из текущего массива,
        а затем присваиваем текущему массиву значение временного.
        решение довольно грубое, но рабочее. проблема возникнет, если у вас
        будет тысяча таких операций на цикл - каждый раз вы будете перекопировывать
        массив по элементу, при этом удаляя и выделяя память.
        * */
        System.out.println("Ручное расширение массива через копирование:");
        int[] ourExpandableArray = {1, 2, 3};
        int addedElement = 4;
        System.out.println(Arrays.toString(ourExpandableArray));
        int[] temp = new int[ourExpandableArray.length + 1];
        System.arraycopy(ourExpandableArray,0, temp,0, ourExpandableArray.length);
        ourExpandableArray = temp;
        ourExpandableArray[ourExpandableArray.length - 1] = addedElement;
        System.out.println(Arrays.toString(ourExpandableArray));
    }
}
