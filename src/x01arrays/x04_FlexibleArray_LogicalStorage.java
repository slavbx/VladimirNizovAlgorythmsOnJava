package x01arrays;
//
// 003. Проблемы массива и их наивные "решения" без введения дополнительных оберток
// или как работает "ручная гибкость":
// ------------------------------------------------------------------
public class x04_FlexibleArray_LogicalStorage {
    public static void main(String[] args) {
        //
        // 003.1.2. элементы про запас и логический индекс
        /*
        Логический индекс служит для того, чтобы избавиться от ограничений предыдущего решения.
        Идея логического индекса очень простая: мы выделяем память на 10 элементов,
        но реально работаем с тремя. При этом на логический конец массива будет указывать
        не его длина, а логический индекс.
        Когда нам понадобится четвёртый элемент, мы просто увеличим логический индекс
        конца
         */
        {
            int[] arrayForInitialization = {1, 2, 3};
            int logicalSize = arrayForInitialization.length;
            int[] arrayWithReserve = new int[100];
            // проверки
            if (logicalSize > arrayWithReserve.length) {
                throw new IllegalArgumentException("arrayWithReserve переполнен");
            }
            System.arraycopy(arrayForInitialization, 0, arrayWithReserve, 0, logicalSize);
            arrayWithReserve[logicalSize++] = 4;
            for (int i = 0; i < logicalSize; i++) {
                System.out.println(arrayWithReserve[i]);
            }
        }
    }
}