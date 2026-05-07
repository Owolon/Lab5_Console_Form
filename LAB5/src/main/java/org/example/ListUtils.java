package org.example;

import java.util.List;

public class ListUtils {

    public static void sort(List<Integer> list, int index1, int index2) {
        if (list == null || list.isEmpty()) {
            return;
        }

        int size = list.size();


        if (index1 < 0) index1 = 0;
        if (index1 >= size) index1 = size - 1;
        if (index2 < 0) index2 = 0;
        if (index2 >= size) index2 = size - 1;

        if (index1 == index2) {
            return;
        }

        int start, end;
        boolean ascending;

        if (index1 < index2) {
            start = index1;
            end = index2;
            ascending = true;
        } else {
            start = index2;
            end = index1;
            ascending = false;
        }

        for (int i = start; i <= end; i++) {
            for (int j = start; j < end - (i - start); j++) {
                int current = list.get(j);
                int next = list.get(j + 1);

                if (ascending) {
                    if (current > next) {
                        list.set(j, next);
                        list.set(j + 1, current);
                    }
                } else {
                    if (current < next) {
                        list.set(j, next);
                        list.set(j + 1, current);
                    }
                }
            }
        }
    }

    public static List<Integer> createNewList(List<Integer> list1, List<Integer> list2) {
        if (list1 == null && list2 == null) {
            return new java.util.ArrayList<>();
        }
        if (list1 == null) {
            List<Integer> result = new java.util.ArrayList<>();
            for (Integer v : list2) {
                result.add(v);
            }
            return result;
        }
        if (list2 == null) {
            List<Integer> result = new java.util.ArrayList<>();
            for (Integer v : list1) {
                result.add(v);
            }
            return result;
        }

        int len1 = list1.size();
        int len2 = list2.size();
        int maxLen = len1 > len2 ? len1 : len2;

        List<Integer> result = new java.util.ArrayList<>();

        for (int i = 0; i < maxLen; i++) {
            if (i % 2 == 0) {
                if (i < len1) {
                    result.add(list1.get(i));
                } else {
                    result.add(list2.get(i));
                }
            } else {
                if (i < len2) {
                    result.add(list2.get(i));
                } else {
                    result.add(list1.get(i));
                }
            }
        }

        return result;
    }

    public static List<Integer> parseList(String line) {
        List<Integer> list = new java.util.ArrayList<>();
        if (line == null || line.trim().isEmpty()) {
            return list;
        }

        line = line.trim();
        if (line.startsWith("{")) line = line.substring(1);
        if (line.endsWith("}")) line = line.substring(0, line.length() - 1);

        String[] parts = line.split(",");
        for (String part : parts) {
            part = part.trim();
            if (!part.isEmpty()) {
                try {
                    list.add(Integer.parseInt(part));
                } catch (NumberFormatException e) {
                }
            }
        }

        return list;
    }

    public static String listToString(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            return "{}";
        }

        StringBuilder sb = new StringBuilder("{ ");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(" }");
        return sb.toString();
    }
}