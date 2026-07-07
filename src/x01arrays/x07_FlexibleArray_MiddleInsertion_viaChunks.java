package x01arrays;

import java.util.Arrays;
import java.util.function.Function;

//
// 003. Проблемы массива и их наивные "решения" без введения дополнительных оберток
// или как работает "ручная гибкость":
// ------------------------------------------------------------------
public class x07_FlexibleArray_MiddleInsertion_viaChunks {
    public static void main(String[] args) {
        //
        // 003.2.3. использовать рваный массив состоящий из подмассивов (чанков)
        // в нашем варианте чанки не оптимизируются и только растут
        // и здесь мы используем System.arraycopy(..)
        /*
        Ну и самый сложный здесь пример -
        это использование рваного массива
        (количество элементов в подмассиве не совпадают)
        и индексов одномерных, которые трактуются как двухмерные.

        Владимир Низов — Алгоритмы на Java: Современный подход версия 2026.2
        45 / 736

        Сразу скажу: использовать механику чанков можно по‑разному.
        Ограничиваются здесь лишь воображением.
        У нас пример учебный, поэтому наивно простой:
        мы их будем лишь увеличивать в размере.

        В чём суть?
        У нас есть массив подмассивов.
        В случае если они плюс‑минус распределены адекватно,
        у нас вставка в середину массива будет, по сути,
        представлять вставку лишь в небольшой массив - чанк, -
        и нам не придётся переписывать весь массив целиком.

        Единственная проблема здесь, как понимаем,
        в том, что адресация внутри двухмерного массива требует
        индекса массива и индекса подмассива,
        а у нас подразумевается логически, что мы используем
        индекс один единственный.

        Вот как раз для того, чтобы из двухмерного индекса
        сделать индекс одномерный, мы и напишем лямбду,
        которая как раз только этим и будет заниматься:
        брать один индекс, представляющий порядковый номер элемента,
        и преобразовывать его в два индекса - по строке
        (массив чанков) и по столбцу (индекс внутри массива чанка).

        Причём делать она это будет элементарно.

        (1,2,3) - размер 3
        (4,5) - размер 2
        (6) - размер 1

        То есть если нам надо попасть в логический порядковый элемент 4,
        это будет второй чанк:
        (3 элемента в чанке 1) + 1 (4 минус 3 элемента в чанке 1 = 1) -
        это будет 2‑й чанк (строка = 2), 1‑й столбец (столбец = 1).

        Как видим, вычисление не сильно сложное.

        Ну и после того как мы произвели вычисление
        и у нас есть двухмерный индекс из одномерного,
        нам остаётся отработать отдельный маленький массив (чанк)
        и сделать вставку внутри него на базе любой техники,
        рассмотренной выше.

        Мы возьмём самую примитивную технику - простое копирование.
        Однако используем для разнообразия не ручные циклы для копирования,
        а системные .arraycopy.
        Но они делают абсолютно то же самое, по сути.
        * */

        {
            // @formatter:off
            char[][] chunkArray = {
                    {'A','B','C'},
                    {'D','E','F','G'},
                    {'H','I'}};
            // @formatter:on

            System.out.println("");
            System.out.println(Arrays.deepToString(chunkArray));

            // доступ к элементу внутри рваного массива по одномерному логическому индексу
            // изолируем логику механики в лямбду:
            record TwoDimensionalIndex(int rowIndex, int columnIndex) {
            }

            Function<Integer, TwoDimensionalIndex> convertOneDimensionalIndexToTwoDimensional =
                    (oneDimensionalIndex) -> {
                        int tempIndex = oneDimensionalIndex;
                        int twoDimensionalRowIndex = 0;
                        int twoDimensionalColumnIndex = 0;

                        // проверки
                        if (chunkArray.length == 0) {
                            throw new IllegalArgumentException("chunkArray пустой");
                        }
                        if (oneDimensionalIndex >= Arrays.stream(chunkArray)
                                .mapToInt(oneRow -> oneRow.length)
                                .sum()) {
                            throw new IllegalArgumentException("oneDimensionalIndex не сможет разместиться внутри массива");
                        }
                        if (oneDimensionalIndex < 0) {
                            throw new IllegalArgumentException("oneDimensionalIndex не может быть отрицательным");
                        }

                        for (int i = 0; i < chunkArray.length; i++) {
                            if (tempIndex < chunkArray[i].length) {
                                twoDimensionalRowIndex = i;
                                twoDimensionalColumnIndex = tempIndex;
                                break;
                            }
                            tempIndex -= chunkArray[i].length;
                        }

                        return new TwoDimensionalIndex(
                                twoDimensionalRowIndex,
                                twoDimensionalColumnIndex);
                    };

            // добавляем элемент в логический индекс
            char elementToAdd = 'X';
            int insertIntoLogicalIndex = 8;

            var result = convertOneDimensionalIndexToTwoDimensional.apply(insertIntoLogicalIndex);

            System.out.println("будет добавляться в логические координаты:");
            System.out.println(result);

            // упрощаем доступ к подмассиву
            var ourChunk = chunkArray[result.rowIndex()];

            // аналогично прошлому решению
            char[] temp = new char[ourChunk.length + 1];

            /*
            заменяем это:
            for (int i = 0; i < result.columnIndex(); i++) {
                temp[i] = ourChunk[i];
            }
            temp[result.columnIndex()] = elementToAdd;
            for (int i = result.columnIndex(); i < ourChunk.length; i++) {
                temp[i + 1] = ourChunk[i];
            }
            */

            // на это:
            System.arraycopy(
                    ourChunk,
                    0,
                    temp,
                    0,
                    result.columnIndex());

            temp[result.columnIndex()] = elementToAdd;

            System.arraycopy(
                    ourChunk,
                    result.columnIndex(),
                    temp,
                    result.columnIndex() + 1,
                    ourChunk.length - result.columnIndex());

            chunkArray[result.rowIndex()] = temp;

            System.out.println(Arrays.deepToString(chunkArray));
        }
    }
}
