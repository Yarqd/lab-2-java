package ru.HSE;

import java.util.Scanner;

public class Main {
    private static Scanner SCANNER = new Scanner(System.in);

    // Точка входа в программу + вывод начального меню
    public static void main(String[] args) {
        while (true) {
            System.out.println("===== ГЛАВНОЕ МЕНЮ =====");
            System.out.println("1 — Одномерные массивы");
            System.out.println("2 — Многомерные массивы");
            System.out.println("0 — Выход");

            try {
                switch (readIntInRange("Выберите пункт меню: ", 0, 2)) {
                    case 1 -> oneDimensionalMenu();
                    case 2 -> multiDimensionalMenu();
                    case 0 -> {
                        System.out.println("Работа программы завершена.");
                        return;
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Произошла непредвиденная ошибка: " + e.getMessage());
            }

            System.out.println();
        }
    }

    public static void oneDimensionalMenu() {
        while (true) {
            System.out.println("===== ОДНОМЕРНЫЕ МАССИВЫ =====");
            System.out.println("1 — Создать массив");
            System.out.println("2 — Вывести массив");
            System.out.println("3 — Удалить элементы с нечетными индексами");
            System.out.println("4 — Добавить K элементов в начало массива");
            System.out.println("5 — Циклический сдвиг массива на M элементов влево");
            System.out.println("6 — Линейный поиск первого четного элемента");
            System.out.println("7 — Бинарный поиск элемента");
            System.out.println("0 — Назад");

            try {
                switch (readIntInRange("Выберите пункт меню: ", 0, 7)) {
                    case 1 -> createOneDimensionalArray();
                    case 2 -> printOneDimensionalArray();
                    case 3 -> removeOddIndexElements();
                    case 4 -> addKElementsToStart();
                    case 5 -> cyclicShiftLeftByM();
                    case 6 -> linearSearchFirstEven();
                    case 7 -> binarySearchInSortedArray();
                    case 0 -> { return; }
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Произошла непредвиденная ошибка: " + e.getMessage());
            }

            System.out.println();
        }
    }

    public static void multiDimensionalMenu() {
        while (true) {
            System.out.println("===== МНОГОМЕРНЫЕ МАССИВЫ =====");
            System.out.println("1 — Создать двумерный массив");
            System.out.println("2 — Удалить строки с нулевыми элементами");
            System.out.println("3 — Создать рваный массив");
            System.out.println("4 — Добавить K строк в конец рваного массива");
            System.out.println("0 — Назад");

            try {
                switch (readIntInRange("Выберите пункт меню: ", 0, 4)) {
                    case 1 -> createTwoDimensionalArray();
                    case 2 -> removeRowsWithZeroElements();
                    case 3 -> createJaggedArray();
                    case 4 -> addKRowsToEndOfJaggedArray();
                    case 0 -> { return; }
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Произошла непредвиденная ошибка: " + e.getMessage());
            }

            System.out.println();
        }
    }

    public static void resetScanner() {
        SCANNER = new Scanner(System.in);
    }
    // Проверка данных ввода
    public static int readIntInRange(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            if (SCANNER.hasNextInt()) {
                int value = SCANNER.nextInt();
                if (value >= min && value <= max) return value;
                System.out.println("Ошибка: введите число от " + min + " до " + max + ".");
            } else {
                System.out.println("Ошибка: введите целое число.");
                SCANNER.next();
            }
        }
    }
    private static int[] oneDimensionalArray = new int[0];

    public static void createOneDimensionalArray() {
        System.out.println("Выберите способ создания массива:");
        System.out.println("1 — Случайные числа");
        System.out.println("2 — Ввод с клавиатуры");

        int choice = readIntInRange("Ваш выбор: ", 1, 2);
        int n = readNonNegativeInt("Введите количество элементов массива: ");

        if (choice == 1) {
            oneDimensionalArray = createRandomArray(n);
            System.out.println("Массив успешно создан с помощью случайных чисел.");
        } else {
            oneDimensionalArray = createManualArray(n);
            System.out.println("Массив успешно создан с помощью ввода с клавиатуры.");
        }
    }

    public static void printOneDimensionalArray() {
        if (isOneDimensionalArrayEmpty()) {
            System.out.println("Массив пуст. Сначала создайте массив.");
            return;
        }

        System.out.println("Текущий массив:");
        printArray(oneDimensionalArray);
    }

    public static void removeOddIndexElements() {
        if (isOneDimensionalArrayEmpty()) {
            System.out.println("Массив пуст. Сначала создайте массив.");
            return;
        }

        oneDimensionalArray = buildArrayWithoutOddIndices(oneDimensionalArray);
        System.out.println("Элементы с нечетными индексами удалены.");
        printArray(oneDimensionalArray);
    }

    public static void addKElementsToStart() {
        if (isOneDimensionalArrayEmpty()) {
            System.out.println("Массив пуст. Сначала создайте массив.");
            return;
        }

        int k = readNonNegativeInt("Введите количество добавляемых элементов K: ");
        int[] elementsToAdd = readElementsForInsertion(k);
        oneDimensionalArray = prependElements(oneDimensionalArray, elementsToAdd);

        System.out.println("Элементы добавлены в начало массива.");
        printArray(oneDimensionalArray);
    }

    public static void cyclicShiftLeftByM() {
        if (isOneDimensionalArrayEmpty()) {
            System.out.println("Массив пуст. Сначала создайте массив.");
            return;
        }

        int m = readNonNegativeInt("Введите значение M: ");
        oneDimensionalArray = shiftArrayLeft(oneDimensionalArray, m);

        System.out.println("Массив после циклического сдвига влево:");
        printArray(oneDimensionalArray);
    }

    public static void linearSearchFirstEven() {
        if (isOneDimensionalArrayEmpty()) {
            System.out.println("Массив пуст. Сначала создайте массив.");
            return;
        }

        SearchResult result = findFirstEvenElement(oneDimensionalArray);

        if (result.index == -1) {
            System.out.println("Первый четный элемент не найден.");
        } else {
            System.out.println("Первый четный элемент: " + result.value);
            System.out.println("Индекс элемента: " + result.index);
        }

        System.out.println("Количество сравнений: " + result.comparisons);
    }

    public static void binarySearchInSortedArray() {
        if (isOneDimensionalArrayEmpty()) {
            System.out.println("Массив пуст. Сначала создайте массив.");
            return;
        }

        int[] sortedArray = copyArray(oneDimensionalArray);
        sortArrayAscending(sortedArray);

        System.out.println("Отсортированный массив:");
        printArray(sortedArray);

        int target = readAnyInt("Введите элемент для бинарного поиска: ");
        SearchResult result = binarySearch(sortedArray, target);

        if (result.index == -1) {
            System.out.println("Элемент не найден.");
        } else {
            System.out.println("Элемент найден. Индекс в отсортированном массиве: " + result.index);
        }

        System.out.println("Количество сравнений: " + result.comparisons);
    }

    public static int[] createRandomArray(int n) {
        int[] array = new int[n];
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (Math.random() * 101) - 50;
        }
        return array;
    }

    public static int[] createManualArray(int n) {
        int[] array = new int[n];
        for (int i = 0; i < array.length; i++) {
            array[i] = readAnyInt("Введите элемент [" + i + "]: ");
        }
        return array;
    }

    public static int[] buildArrayWithoutOddIndices(int[] source) {
        if (source == null) {
            throw new IllegalArgumentException("Исходный массив не должен быть null.");
        }
        int newLength = (source.length + 1) / 2;
        int[] result = new int[newLength];
        int index = 0;

        for (int i = 0; i < source.length; i += 2) {
            result[index] = source[i];
            index++;
        }

        return result;
    }

    public static int[] readElementsForInsertion(int k) {
        if (k < 0) {
            throw new IllegalArgumentException("Количество добавляемых элементов не может быть отрицательным.");
        }
        int[] elements = new int[k];
        for (int i = 0; i < k; i++) {
            elements[i] = readAnyInt("Введите добавляемый элемент [" + i + "]: ");
        }
        return elements;
    }

    public static int[] prependElements(int[] source, int[] elementsToAdd) {
        if (source == null || elementsToAdd == null) {
            throw new IllegalArgumentException("Массивы для объединения не должны быть null.");
        }
        int[] result = new int[source.length + elementsToAdd.length];

        for (int i = 0; i < elementsToAdd.length; i++) {
            result[i] = elementsToAdd[i];
        }

        for (int i = 0; i < source.length; i++) {
            result[elementsToAdd.length + i] = source[i];
        }

        return result;
    }

    public static int[] shiftArrayLeft(int[] source, int m) {
        if (source == null) {
            throw new IllegalArgumentException("Исходный массив не должен быть null.");
        }
        if (m < 0) {
            throw new IllegalArgumentException("Значение M не может быть отрицательным.");
        }
        if (source.length == 0) {
            return new int[0];
        }

        int shift = m % source.length;
        int[] result = new int[source.length];

        for (int i = 0; i < source.length; i++) {
            int newIndex = i - shift;
            if (newIndex < 0) {
                newIndex += source.length;
            }
            result[newIndex] = source[i];
        }

        return result;
    }

    public static SearchResult findFirstEvenElement(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Массив для поиска не должен быть null.");
        }
        int comparisons = 0;

        for (int i = 0; i < array.length; i++) {
            comparisons++;
            if (array[i] % 2 == 0) {
                return new SearchResult(i, array[i], comparisons);
            }
        }

        return new SearchResult(-1, 0, comparisons);
    }

    public static SearchResult binarySearch(int[] array, int target) {
        if (array == null) {
            throw new IllegalArgumentException("Массив для бинарного поиска не должен быть null.");
        }
        int left = 0;
        int right = array.length - 1;
        int comparisons = 0;

        while (left <= right) {
            int middle = left + (right - left) / 2;
            comparisons++;

            if (array[middle] == target) {
                return new SearchResult(middle, array[middle], comparisons);
            }

            comparisons++;
            if (target < array[middle]) {
                right = middle - 1;
            } else {
                left = middle + 1;
            }
        }

        return new SearchResult(-1, 0, comparisons);
    }

    public static void sortArrayAscending(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Массив для сортировки не должен быть null.");
        }
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    public static int[] copyArray(int[] source) {
        if (source == null) {
            throw new IllegalArgumentException("Исходный массив не должен быть null.");
        }
        int[] copy = new int[source.length];
        for (int i = 0; i < source.length; i++) {
            copy[i] = source[i];
        }
        return copy;
    }

    public static boolean isOneDimensionalArrayEmpty() {
        return oneDimensionalArray.length == 0;
    }

    public static void printArray(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Массив для вывода не должен быть null.");
        }
        if (array.length == 0) {
            System.out.println("[]");
            return;
        }

        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static int readNonNegativeInt(String message) {
        while (true) {
            System.out.print(message);
            if (SCANNER.hasNextInt()) {
                int value = SCANNER.nextInt();
                if (value >= 0) {
                    return value;
                }
                System.out.println("Ошибка: введите целое неотрицательное число.");
            } else {
                System.out.println("Ошибка: введите целое число.");
                SCANNER.next();
            }
        }
    }

    public static int readAnyInt(String message) {
        while (true) {
            System.out.print(message);
            if (SCANNER.hasNextInt()) {
                return SCANNER.nextInt();
            }
            System.out.println("Ошибка: введите целое число.");
            SCANNER.next();
        }
    }

    public static class SearchResult {
        public final int index;
        public final int value;
        public final int comparisons;

        public SearchResult(int index, int value, int comparisons) {
            this.index = index;
            this.value = value;
            this.comparisons = comparisons;
        }
    }

    private static int[][] twoDimensionalArray = new int[0][0];
    private static int[][] jaggedArray = new int[0][];

    public static void createTwoDimensionalArray() {
        int rows = readNonNegativeInt("Введите количество строк двумерного массива: ");
        int cols = readNonNegativeInt("Введите количество столбцов двумерного массива: ");

        twoDimensionalArray = createRandomMatrix(rows, cols);
        System.out.println("Двумерный массив успешно создан.");
        printMatrix(twoDimensionalArray);
    }

    public static void removeRowsWithZeroElements() {
        if (isTwoDimensionalArrayEmpty()) {
            System.out.println("Двумерный массив пуст. Сначала создайте массив.");
            return;
        }

        twoDimensionalArray = buildMatrixWithoutZeroRows(twoDimensionalArray);
        System.out.println("Строки, содержащие хотя бы один нулевой элемент, удалены.");
        printMatrix(twoDimensionalArray);
    }

    public static void createJaggedArray() {
        int rows = readNonNegativeInt("Введите количество строк рваного массива: ");
        jaggedArray = createRandomJaggedArray(rows);
        System.out.println("Рваный массив успешно создан.");
        printMatrix(jaggedArray);
    }

    public static void addKRowsToEndOfJaggedArray() {
        if (isJaggedArrayEmpty()) {
            System.out.println("Рваный массив пуст. Сначала создайте массив.");
            return;
        }

        int k = readNonNegativeInt("Введите количество добавляемых строк K: ");
        int[][] rowsToAdd = createRandomJaggedArray(k);
        jaggedArray = appendRowsToJaggedArray(jaggedArray, rowsToAdd);

        System.out.println("K строк добавлены в конец рваного массива.");
        printMatrix(jaggedArray);
    }

    public static int[][] createRandomMatrix(int rows, int cols) {
        if (rows < 0 || cols < 0) {
            throw new IllegalArgumentException("Количество строк и столбцов не может быть отрицательным.");
        }

        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = (int) (Math.random() * 11) - 5;
            }
        }
        return matrix;
    }

    public static int[][] buildMatrixWithoutZeroRows(int[][] matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Двумерный массив не должен быть null.");
        }

        int rowsWithoutZero = 0;
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i] == null) {
                throw new IllegalArgumentException("Строки двумерного массива не должны быть null.");
            }
            if (!containsZero(matrix[i])) {
                rowsWithoutZero++;
            }
        }

        int[][] result = new int[rowsWithoutZero][];
        int index = 0;

        for (int i = 0; i < matrix.length; i++) {
            if (!containsZero(matrix[i])) {
                result[index] = copyArray(matrix[i]);
                index++;
            }
        }

        return result;
    }

    public static int[][] createRandomJaggedArray(int rows) {
        if (rows < 0) {
            throw new IllegalArgumentException("Количество строк рваного массива не может быть отрицательным.");
        }

        int[][] array = new int[rows][];
        for (int i = 0; i < rows; i++) {
            int cols = (int) (Math.random() * 5) + 1;
            array[i] = new int[cols];
            for (int j = 0; j < cols; j++) {
                array[i][j] = (int) (Math.random() * 11) - 5;
            }
        }
        return array;
    }

    public static int[][] appendRowsToJaggedArray(int[][] source, int[][] rowsToAdd) {
        if (source == null || rowsToAdd == null) {
            throw new IllegalArgumentException("Рваные массивы не должны быть null.");
        }

        int[][] result = new int[source.length + rowsToAdd.length][];

        for (int i = 0; i < source.length; i++) {
            if (source[i] == null) {
                throw new IllegalArgumentException("Строки исходного рваного массива не должны быть null.");
            }
            result[i] = copyArray(source[i]);
        }

        for (int i = 0; i < rowsToAdd.length; i++) {
            if (rowsToAdd[i] == null) {
                throw new IllegalArgumentException("Добавляемые строки рваного массива не должны быть null.");
            }
            result[source.length + i] = copyArray(rowsToAdd[i]);
        }

        return result;
    }

    public static boolean containsZero(int[] row) {
        if (row == null) {
            throw new IllegalArgumentException("Строка массива не должна быть null.");
        }

        for (int i = 0; i < row.length; i++) {
            if (row[i] == 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean isTwoDimensionalArrayEmpty() {
        return twoDimensionalArray.length == 0;
    }

    public static boolean isJaggedArrayEmpty() {
        return jaggedArray.length == 0;
    }

    public static void printMatrix(int[][] matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Массив для вывода не должен быть null.");
        }

        if (matrix.length == 0) {
            System.out.println("[]");
            return;
        }

        for (int i = 0; i < matrix.length; i++) {
            if (matrix[i] == null) {
                throw new IllegalArgumentException("Строки массива для вывода не должны быть null.");
            }
            printArray(matrix[i]);
        }
    }
}