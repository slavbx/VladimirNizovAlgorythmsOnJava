package x01arrays;
//
// 003. Проблемы массива и их наивные "решения" без введения дополнительных оберток
// или как работает "ручная гибкость":
// ------------------------------------------------------------------
public class x05_FlexibleArray_MiddleInsertion_viaCopy {
    public static void main(String[] args) {
        //
        // 003.2.1. вставка элементов в середину : все перекопировать
        // без усложнения цикла
        // без использования System.arraycopy(..)
        /*
        это по сути такая же неинтеллектуальная механика,
        как и вариант с расширением массива. Единственная проблема здесь в том,
        что у нас ещё и вставка элемента.
        Чего мы добиваемся, используя следующую механику:
        сначала создаём массив temp - как и в варианте с рекопированием
        большего размера на единицу;
        после чего копируем левую часть (где индексы не изменяются);
        после чего вставляем нужный нам элемент;
        и копируем правую часть - где индексы массива temp и массива оригинала
        уже не совпадают (так как добавился один новый элемент).
        * */

        int[] ourExpandableArray = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int insertIndex = 5;
        int insertValue = 777;

        // проверки
        if (insertIndex < 0 || insertIndex > ourExpandableArray.length) {
            throw new IllegalArgumentException("логически некорректный insertIndex");
        }

        int[] temp = new int[ourExpandableArray.length + 1];

        // копируем левую часть - там индекс одинаковые
        for (int i = 0; i < insertIndex; i++) {
            temp[i] = ourExpandableArray[i];
        }

        // вставляем значение
        temp[insertIndex] = insertValue;

        // копируем правую часть где индексы отличаются
        for (int i = insertIndex; i < ourExpandableArray.length; i++) {
            temp[i + 1] = ourExpandableArray[i];
        }

        ourExpandableArray = temp;

        for (int i = 0; i < ourExpandableArray.length; i++) {
            System.out.print(ourExpandableArray[i] + " ");
        }

    }
}
