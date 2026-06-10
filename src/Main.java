import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World! ");
        System.out.println(" \nЗадание 1 ");

        // 1. Инициализируем входной массив с выплатами 5 эл.
        int[] inputArray1 = {56000, 78000, 10000, 70000, 26000};

        // 2. Создаем контейнер для результатов: [сумма, максимум, минимум, среднее]
        double[] outputArray1 = new double[4];

        // 3. Переменные для расчета базовых значений
        int sum = 0;
        int max = inputArray1[0]; // изначально считаем первый элемент максимумом
        int min = inputArray1[0]; // изначально считаем первый элемент минимумом

        // 4. проход по массиву выплат
        for (int payment : inputArray1) {
            sum = sum + payment; // сумма

            if (payment > max) {
                max = payment; // максимум
            }

            if (payment < min) {
                min = payment; // минимум
            }
        }

        // 5. среднее значение
        double average = (double) sum / inputArray1.length;

        // 6. значения по порядку
        outputArray1[0] = sum;
        outputArray1[1] = max;
        outputArray1[2] = min;
        outputArray1[3] = average;

        // 7. выводим в консоль
        System.out.println("Входной массив (выплаты): " + Arrays.toString(inputArray1));
        System.out.println("Выходной массив [Сумма, Макс, Мин, Среднее]: " + Arrays.toString(outputArray1));

        /*
        Arrays.toString(): Специальный метод Java, который позволяет красиво напечатать содержимое массивов
        в консоль в одну строчку (в квадратных скобках через запятую).
         */

        System.out.println(" \nЗадание 2 ");
        // 1. массив
        int[] inputArray2 = {56000, 78000, 10000, 70000, 26000};

        // 2. массив для налогов (так же 5 элем.)
        double[] outputArray2 = new double[inputArray2.length];

        // 3. расчёт налога
        for (int i = 0; i < inputArray2.length; i++) {

            outputArray2[i] = inputArray2[i] * 0.13;
        }

        // 4.выводим в консоль
        System.out.println("Входной массив (выплаты по ТК): " + Arrays.toString(inputArray2));
        System.out.println("Выходной массив (налог 13%): " + Arrays.toString(outputArray2));



        System.out.println(" \nЗадание 3 ");
        // 1.входной массив с бонусами (5 эл.)
        int[] inputArray3 = {4500, 8300, 5000, 8400, 4600};

        // 2.выходной массив флагов -5эл.
        boolean[] outputArray3 = new boolean[inputArray3.length];

        // 3. проверяем элементы бонусов
        for (int i = 0; i < inputArray3.length; i++) {
            //бонус > 5000 руб
            if (inputArray3[i] > 5000) {
                outputArray3[i] = true;
            } else {
                outputArray3[i] = false;
            }
        }

        // 4. консоль
        System.out.println("Входной массив (бонусы): " + Arrays.toString(inputArray3));
        System.out.println("Выходной массив (флаги > 5000): " + Arrays.toString(outputArray3));



        System.out.println(" \nЗадание 4 ");
        // 1. Инициализируем баланс счета за 5 месяцев (есть один отрицательный месяц)
        int[] inputArray4 = {1200, 3800, -540, 2600, 1800};

        // 2. Создаем выходной массив из одного элемента для хранения итогового флага
        boolean[] outputArray4 = new boolean[1];
        outputArray4[0] = true;//по умолчанию true,т.е. «по умолчанию кредит одобрен / история чиста».

        // 3. цикл для проверки
        for (int balance : inputArray4) {
            if (balance < 0) {
                outputArray4[0] = false; // находим просрочку и выходим из цикла
                break;
            }
        }
        // 4. консоль
        System.out.println("Входной массив (баланс по месяцам): " + Arrays.toString(inputArray4));
        System.out.println("Выходной массив (кредитная история чиста): " + Arrays.toString(outputArray4));


        System.out.println(" \nЗадание 5 ");
        // 1. инициализируем массив с прибылью за 5 месяцев
        int[] inputArray5 = {145000, -60000, 0, 380000, 410000};

        // 2. сощдание выходного массива из одного элемента для хранения итогового количества месяцев
        int[] outputArray5 = new int[1]; //cоздание контейнера отчета(конкретное итоговое число месяцев)

        // Переменная-счетчик для рентабельных месяцев
        int profitableMonthsCount = 0;// временная внутренняя переменная-счетчик

        // 3. подсчет месяцев с прибылью > 0
        for (int monthlyProfit : inputArray5) {
            if (monthlyProfit > 0) {
                profitableMonthsCount++; //переменная-количество успешных месяцев
            }
        }
        // 4. записываем переменная-количество успешных месяцев в единственный элемент выходного массива
        outputArray5[0] = profitableMonthsCount;

        // 5.консоль
        System.out.println("Входной массив (прибыль по месяцам): " + Arrays.toString(inputArray5));
        System.out.println("Выходной массив (кол-во рентабельных месяцев): " + Arrays.toString(outputArray5));
    }

}