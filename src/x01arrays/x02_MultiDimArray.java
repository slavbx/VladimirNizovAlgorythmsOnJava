package x01arrays;

import java.util.Arrays;
import java.util.stream.Stream;

//
// 002. Многомерные массивы - аналогия календарь:
// -----------------------------------------
/*
    думайте о многомерных массивах как о календаре - это очень сильная ассоциация.
    вот у вас:
    год -
        в году есть месяцы -
            в месяце есть недели -
                в неделе есть дни -
                    в дне есть часы и т. д.
    как видим, вы легко справляетесь с визуализацией аж 10D.
    но тут есть момент.
    как и было сказано ранее, именуйте оси размерностей логическими именами.
    это нужно буквально для того, чтобы вам не путаться.
    дело в том, что arr[0][1][3] менее показательно, чем
    arr[axisY][axisX][index].
    работая с массивами, вы в осях всегда будете путаться.
    я уже об этом писал - просто не доводите до ошибки, понимайте, что она будет,
    и избегайте её заранее.
    второй аспект: если у вас многомерный массив и вам надо разместить там
    какие-то логические данные для тестов, размещайте их как календарь -
    как в примере. вы нативно будете понимать, как работает код и где ошибки.
 */
public class x02_MultiDimArray {
    public static void main(String[] args) {
        enum Month {
            JAN, FEB
        }

        enum Week {
            FIRST_WEEK, SECOND_WEEK
        }

        enum DayOfWeek {
            MON, TUE, WED, THU, FRI, SAT, SUN
        }

        // @formatter:off
        String[][][] multiDimensionalArray = {
                {
                        {"1 Jan", "2 Jan", "3 Jan", "4 Jan", "5 Jan", "6 Jan", "7 Jan"},
                        {"8 Jan", "9 Jan", "10 Jan", "11 Jan", "12 Jan", "13 Jan", "14 Jan"}
                },
                {
                        {"1 Feb", "2 Feb", "3 Feb", "4 Feb", "5 Feb", "6 Feb", "7 Feb"},
                        {"8 Feb", "9 Feb", "10 Feb", "11 Feb", "12 Feb", "13 Feb", "14 Feb"}
                },
        };
        // @formatter:on

        Stream.of(
                "",
                "Multi-dimensional array data:",
                multiDimensionalArray.length + " --- length of first level",
                multiDimensionalArray[0].length + " --- length of second level",
                multiDimensionalArray[0][0].length + " --- length of third level",
                multiDimensionalArray[Month.JAN.ordinal()][Week.SECOND_WEEK.ordinal()][DayOfWeek.WED.ordinal()] + " --- access",
                Arrays.deepToString(multiDimensionalArray) + " --- contents",
                ""
        ).forEach(System.out::println);
    }
}
