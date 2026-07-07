package x01arrays;
//
// 003. Проблемы массива и их наивные "решения" без введения дополнительных оберток
// или как работает "ручная гибкость":
// ------------------------------------------------------------------
public class x06_FlexibleArray_MiddleInsertion_viaTailCopy {
    public static void main(String[] args) {
        //
        // 003.2.2. перекопировать хвост при наличии логического индекса
        /*
            здесь реализована более интеллектуальная механика,
            которая опирается на логический индекс окончания массива, описанный выше
            при этом мы не создаём новый temp-массив - обходимся единственным
            механика работает так:
            левая часть массива до индекса вставки остаётся без изменений - её не трогаем
            затем выполняется процедура: начиная с конца массива, каждый элемент сдвигается вправо,
            чтобы освободить место для нового вставляемого элемента
            проиллюстрируем:
            было 1 2 3 4. стало 1 _ 2 3 4
            _ - место для вставки нового элемента
            заметим: нельзя сначала вставить новый элемент, а потом начать сдвиг,
            потому что место вставки уже занято
            например:
            1 _ 3 4
            в этом случае двойка будет потеряна
            поэтому решение такое: сначала сдвигаем элементы,
            затем вставляем новый
         */
        int[] arrayForInitialization = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int logicalSize = arrayForInitialization.length;
        int[] arrayWithReserve = new int[100];
        int elementForInsert = 777;
        int insertIndex = 7;

        // проверки
        if (insertIndex < 0 || insertIndex > logicalSize) {
            throw new IllegalArgumentException("логически некорректный insertIndex");
        }
        if (logicalSize >= arrayWithReserve.length) {
            throw new IllegalArgumentException("arrayWithReserve переполнен");
        }

        System.arraycopy(arrayForInitialization,0, arrayWithReserve,0, logicalSize);

        logicalSize++;

        // левая часть массива не подвергается изменению
        // мы не можем вставить значение сейчас до момента сдвига элементов
        // сдвигаем элементы вправо - справа налево
        for (int i = logicalSize; i > insertIndex; i--) {
            arrayWithReserve[i] = arrayWithReserve[i - 1];
        }

        // вставляем новый элемент
        arrayWithReserve[insertIndex] = elementForInsert;

        for (int i = 0; i < logicalSize; i++) {
            System.out.print(arrayWithReserve[i] + " ");
        }
    }
}
