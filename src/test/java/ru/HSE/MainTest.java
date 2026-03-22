package ru.HSE;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @Test
    void main_menu_and_input_validation_work_correctly() {
        String input = String.join("\n",
                "abc", // ошибка: не число
                "9",   // ошибка: вне диапазона главного меню
                "1",   // вход в одномерные массивы
                "8",   // ошибка: вне диапазона подменю
                "0",   // назад
                "2",   // вход в многомерные массивы
                "5",   // ошибка: вне диапазона подменю
                "0",   // назад
                "0"    // выход из программы
        ) + "\n";

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
        Main.resetScanner();
        System.setOut(new PrintStream(output));

        Main.main(new String[0]);

        String text = output.toString();

        assertTrue(text.contains("===== ГЛАВНОЕ МЕНЮ ====="));
        assertTrue(text.contains("===== ОДНОМЕРНЫЕ МАССИВЫ ====="));
        assertTrue(text.contains("===== МНОГОМЕРНЫЕ МАССИВЫ ====="));
        assertTrue(text.contains("Ошибка: введите целое число."));
        assertTrue(text.contains("Ошибка: введите число от 0 до 2."));
        assertTrue(text.contains("Ошибка: введите число от 0 до 7."));
        assertTrue(text.contains("Ошибка: введите число от 0 до 4."));
        assertTrue(text.contains("Работа программы завершена."));
    }
    @Test
    void create_manual_array_works_correctly() {
        String input = String.join("\n",
                "10",
                "-3",
                "7"
        ) + "\n";

        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
        Main.resetScanner();

        int[] result = Main.createManualArray(3);

        assertTrue(result.length == 3);
        assertTrue(result[0] == 10);
        assertTrue(result[1] == -3);
        assertTrue(result[2] == 7);
    }

    @Test
    void remove_odd_index_elements_works_correctly() {
        int[] source = {5, 8, 3, 10, 7, 12};

        int[] result = Main.buildArrayWithoutOddIndices(source);

        assertTrue(result.length == 3);
        assertTrue(result[0] == 5);
        assertTrue(result[1] == 3);
        assertTrue(result[2] == 7);
    }

    @Test
    void add_k_elements_to_start_works_correctly() {
        int[] source = {4, 5, 6};
        int[] elementsToAdd = {1, 2, 3};

        int[] result = Main.prependElements(source, elementsToAdd);

        assertTrue(result.length == 6);
        assertTrue(result[0] == 1);
        assertTrue(result[1] == 2);
        assertTrue(result[2] == 3);
        assertTrue(result[3] == 4);
        assertTrue(result[4] == 5);
        assertTrue(result[5] == 6);
    }

    @Test
    void cyclic_shift_left_by_m_works_correctly() {
        int[] source = {1, 2, 3, 4, 5};

        int[] result = Main.shiftArrayLeft(source, 2);

        assertTrue(result.length == 5);
        assertTrue(result[0] == 3);
        assertTrue(result[1] == 4);
        assertTrue(result[2] == 5);
        assertTrue(result[3] == 1);
        assertTrue(result[4] == 2);
    }

    @Test
    void linear_search_first_even_works_correctly() {
        int[] source = {5, 7, 9, 12, 15};

        Main.SearchResult result = Main.findFirstEvenElement(source);

        assertTrue(result.index == 3);
        assertTrue(result.value == 12);
        assertTrue(result.comparisons == 4);
    }

    @Test
    void linear_search_first_even_returns_not_found_when_needed() {
        int[] source = {1, 3, 5, 7, 9};

        Main.SearchResult result = Main.findFirstEvenElement(source);

        assertTrue(result.index == -1);
        assertTrue(result.comparisons == 5);
    }

    @Test
    void binary_search_finds_element_correctly() {
        int[] source = {1, 3, 5, 7, 9, 11, 13};

        Main.SearchResult result = Main.binarySearch(source, 7);

        assertTrue(result.index == 3);
        assertTrue(result.value == 7);
        assertTrue(result.comparisons >= 1);
    }

    @Test
    void binary_search_returns_not_found_when_needed() {
        int[] source = {2, 4, 6, 8, 10};

        Main.SearchResult result = Main.binarySearch(source, 7);

        assertTrue(result.index == -1);
        assertTrue(result.comparisons >= 1);
    }

    @Test
    void sort_array_ascending_works_correctly() {
        int[] source = {5, 1, 4, 2, 3};

        Main.sortArrayAscending(source);

        assertTrue(source[0] == 1);
        assertTrue(source[1] == 2);
        assertTrue(source[2] == 3);
        assertTrue(source[3] == 4);
        assertTrue(source[4] == 5);
    }
    @Test
    void build_matrix_without_zero_rows_works_correctly() {
        int[][] source = {
                {1, 2, 3},
                {4, 0, 6},
                {7, 8, 9},
                {0, 1, 2}
        };

        int[][] result = Main.buildMatrixWithoutZeroRows(source);

        assertTrue(result.length == 2);
        assertTrue(result[0][0] == 1);
        assertTrue(result[0][1] == 2);
        assertTrue(result[0][2] == 3);
        assertTrue(result[1][0] == 7);
        assertTrue(result[1][1] == 8);
        assertTrue(result[1][2] == 9);
    }

    @Test
    void build_matrix_without_zero_rows_returns_empty_matrix_when_needed() {
        int[][] source = {
                {0, 1},
                {2, 0},
                {0, 0}
        };

        int[][] result = Main.buildMatrixWithoutZeroRows(source);

        assertTrue(result.length == 0);
    }

    @Test
    void contains_zero_works_correctly() {
        int[] rowWithZero = {1, 0, 3};
        int[] rowWithoutZero = {4, 5, 6};

        assertTrue(Main.containsZero(rowWithZero));
        assertTrue(!Main.containsZero(rowWithoutZero));
    }

    @Test
    void append_rows_to_jagged_array_works_correctly() {
        int[][] source = {
                {1, 2},
                {3, 4, 5}
        };

        int[][] rowsToAdd = {
                {6},
                {7, 8}
        };

        int[][] result = Main.appendRowsToJaggedArray(source, rowsToAdd);

        assertTrue(result.length == 4);
        assertTrue(result[0][0] == 1);
        assertTrue(result[0][1] == 2);
        assertTrue(result[1][0] == 3);
        assertTrue(result[1][1] == 4);
        assertTrue(result[1][2] == 5);
        assertTrue(result[2][0] == 6);
        assertTrue(result[3][0] == 7);
        assertTrue(result[3][1] == 8);
    }

    @Test
    void create_random_matrix_creates_matrix_with_correct_dimensions() {
        int[][] matrix = Main.createRandomMatrix(3, 4);

        assertTrue(matrix.length == 3);
        assertTrue(matrix[0].length == 4);
        assertTrue(matrix[1].length == 4);
        assertTrue(matrix[2].length == 4);
    }

    @Test
    void create_random_jagged_array_creates_array_with_correct_row_count() {
        int[][] array = Main.createRandomJaggedArray(4);

        assertTrue(array.length == 4);
        assertTrue(array[0].length >= 1);
        assertTrue(array[1].length >= 1);
        assertTrue(array[2].length >= 1);
        assertTrue(array[3].length >= 1);
    }

    @Test
    void build_matrix_without_zero_rows_throws_exception_for_null() {
        boolean thrown = false;

        try {
            Main.buildMatrixWithoutZeroRows(null);
        } catch (IllegalArgumentException e) {
            thrown = true;
        }

        assertTrue(thrown);
    }

    @Test
    void append_rows_to_jagged_array_throws_exception_for_null() {
        boolean thrown = false;

        try {
            Main.appendRowsToJaggedArray(null, new int[][]{{1, 2}});
        } catch (IllegalArgumentException e) {
            thrown = true;
        }

        assertTrue(thrown);
    }

    @Test
    void create_random_matrix_throws_exception_for_negative_size() {
        boolean thrown = false;

        try {
            Main.createRandomMatrix(-1, 3);
        } catch (IllegalArgumentException e) {
            thrown = true;
        }

        assertTrue(thrown);
    }
}
