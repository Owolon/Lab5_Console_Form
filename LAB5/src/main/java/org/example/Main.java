package org.example;

import java.io.*;
import java.util.*;

public class Main {

    // Чтение данных из файла
    public static List<List<Integer>> readDataFromFile(String filename) throws IOException {
        List<List<Integer>> data = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        while ((line = reader.readLine()) != null) {
            data.add(ListUtils.parseList(line));
        }
        reader.close();
        return data;
    }

    // Запись результата в файл
    public static void writeDataToFile(String filename, List<Integer> result) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
        writer.write(ListUtils.listToString(result));
        writer.newLine();
        writer.close();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Лабораторная работа 5");

        // Выбор задачи
        System.out.print("Выберите задачу (16 или 17): ");
        int taskNumber;
        try {
            taskNumber = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: введите число 16 или 17");
            System.exit(1);
            return;
        }

        if (taskNumber != 16 && taskNumber != 17) {
            System.err.println("Ошибка: номер задачи должен быть 16 или 17");
            System.exit(1);
            return;
        }

        // Ввод имени входного файла без расширения
        System.out.print("Введите имя входного файла (без расширения): ");
        String inputName = scanner.nextLine().trim();
        if (inputName.isEmpty()) {
            System.err.println("Ошибка: имя входного файла не может быть пустым");
            System.exit(1);
            return;
        }
        String inputFile = inputName + ".txt";

        // Ввод имени выходного файла без расширения
        System.out.print("Введите имя выходного файла (без расширения): ");
        String outputName = scanner.nextLine().trim();
        if (outputName.isEmpty()) {
            System.err.println("Ошибка: имя выходного файла не может быть пустым");
            System.exit(1);
            return;
        }
        String outputFile = outputName + ".txt";

        // Для задачи 16 запрашиваем индексы
        int index1 = 0;
        int index2 = 0;
        if (taskNumber == 16) {
            System.out.print("Введите index1: ");
            try {
                index1 = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.err.println("Ошибка: index1 должен быть целым числом");
                System.exit(1);
                return;
            }

            System.out.print("Введите index2: ");
            try {
                index2 = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.err.println("Ошибка: index2 должен быть целым числом");
                System.exit(1);
                return;
            }
        }

        scanner.close();

        // Проверка существования входного файла
        File file = new File(inputFile);
        if (!file.exists()) {
            System.err.println("Ошибка: входной файл не существует: " + inputFile);
            System.exit(1);
            return;
        }

        try {
            List<List<Integer>> data = readDataFromFile(inputFile);

            if (taskNumber == 16) {
                // Для задачи 16 нужен один список и два индекса
                if (data.isEmpty()) {
                    System.err.println("Ошибка: входной файл должен содержать хотя бы одну строку со списком");
                    System.exit(1);
                    return;
                }

                List<Integer> list = data.get(0);
                System.out.println("\nИсходный список: " + ListUtils.listToString(list));
                System.out.println("index1 = " + index1 + ", index2 = " + index2);

                ListUtils.sort(list, index1, index2);

                System.out.println("Результат: " + ListUtils.listToString(list));
                writeDataToFile(outputFile, list);
                System.out.println("Результат сохранён в файл: " + outputFile);

            } else {
                // Для задачи 17 нужно два списка
                if (data.size() < 2) {
                    System.err.println("Ошибка: входной файл должен содержать две строки со списками");
                    System.exit(1);
                    return;
                }

                List<Integer> list1 = data.get(0);
                List<Integer> list2 = data.get(1);

                System.out.println("\nСписок 1: " + ListUtils.listToString(list1));
                System.out.println("Список 2: " + ListUtils.listToString(list2));

                List<Integer> result = ListUtils.createNewList(list1, list2);

                System.out.println("Результат: " + ListUtils.listToString(result));
                writeDataToFile(outputFile, result);
                System.out.println("Результат сохранён в файл: " + outputFile);
            }

        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
            System.exit(1);
        }
    }
}