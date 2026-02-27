package org.example.util;

public class ErrorEnteringOptions {
    public static void exceptionMessage() {
        System.out.println("___________________________________________________________________");
        System.out.println("|                   Проверьте правильность ввода!                 |");
        System.out.println("| Пример: java -jar test_task.jar -s -a -p sample- in1.txt in2.txt|");
        System.out.println("|                               Опции                             |");
        System.out.println("| -o <путь> : путь для результатов                                |");
        System.out.println("| -p <префикс> : задает префикс имен выходных файлов              |");
        System.out.println("| -a : режим добавления в существующие файлы                      |");
        System.out.println("| -s : выбор краткой статистики                                   |");
        System.out.println("| -f : выбор полной статистики                                    |");
        System.out.println("-------------------------------------------------------------------");
    }
}
