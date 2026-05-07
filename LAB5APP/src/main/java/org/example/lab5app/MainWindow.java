package org.example.lab5app;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainWindow extends JFrame {

    private JTable inputTable1;
    private JTable inputTable2;
    private JTable outputTable;
    private JTextField index1Field;
    private JTextField index2Field;
    private JLabel labelTable2;
    private JLabel labelIndex1;
    private JLabel labelIndex2;
    private JRadioButton radioTask16;
    private JRadioButton radioTask17;
    private DefaultTableModel model1;
    private DefaultTableModel model2;
    private DefaultTableModel modelOut;

    public MainWindow() {
        setTitle("Лабораторная работа 5. List");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(918, 425);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        ButtonGroup taskGroup = new ButtonGroup();
        radioTask16 = new JRadioButton("Задача 16");
        radioTask17 = new JRadioButton("Задача 17");
        taskGroup.add(radioTask16);
        taskGroup.add(radioTask17);
        radioTask16.setSelected(true);

        JButton loadButton = new JButton("Загрузить из файла");
        JButton saveButton = new JButton("Сохранить в файл");
        JButton processButton = new JButton("Выполнить");

        topPanel.add(new JLabel("Выберите задачу:"));
        topPanel.add(radioTask16);
        topPanel.add(radioTask17);
        topPanel.add(Box.createHorizontalStrut(20));
        topPanel.add(loadButton);
        topPanel.add(saveButton);
        topPanel.add(Box.createHorizontalStrut(20));
        topPanel.add(processButton);

        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;
        centerPanel.add(new JLabel("Список 1:"), gbc);

        model1 = new DefaultTableModel(new Object[]{"Значение"}, 0);
        inputTable1 = new JTable(model1);
        JScrollPane scroll1 = new JScrollPane(inputTable1);
        scroll1.setPreferredSize(new Dimension(250, 250));
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 0.33;
        gbc.weighty = 1.0;
        centerPanel.add(scroll1, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.33;
        gbc.fill = GridBagConstraints.NONE;
        labelTable2 = new JLabel("Список 2:");
        centerPanel.add(labelTable2, gbc);

        model2 = new DefaultTableModel(new Object[]{"Значение"}, 0);
        inputTable2 = new JTable(model2);
        JScrollPane scroll2 = new JScrollPane(inputTable2);
        scroll2.setPreferredSize(new Dimension(250, 250));
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.BOTH;
        centerPanel.add(scroll2, gbc);

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.33;
        gbc.fill = GridBagConstraints.NONE;
        centerPanel.add(new JLabel("Результат:"), gbc);

        modelOut = new DefaultTableModel(new Object[]{"Значение"}, 0);
        outputTable = new JTable(modelOut);
        outputTable.setEnabled(false);
        JScrollPane scrollOut = new JScrollPane(outputTable);
        scrollOut.setPreferredSize(new Dimension(250, 250));
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.BOTH;
        centerPanel.add(scrollOut, gbc);

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        labelIndex1 = new JLabel("index1:");
        index1Field = new JTextField(5);
        labelIndex2 = new JLabel("index2:");
        index2Field = new JTextField(5);

        JButton addRow1Button = new JButton("Добавить строку (С1)");
        JButton removeRow1Button = new JButton("Убавить строку (С1)");
        JButton addRow2Button = new JButton("Добавить строку (С2)");
        JButton removeRow2Button = new JButton("Убавить строку (С2)");

        bottomPanel.add(labelIndex1);
        bottomPanel.add(index1Field);
        bottomPanel.add(labelIndex2);
        bottomPanel.add(index2Field);
        bottomPanel.add(Box.createHorizontalStrut(20));
        bottomPanel.add(addRow1Button);
        bottomPanel.add(removeRow1Button);
        bottomPanel.add(Box.createHorizontalStrut(10));
        bottomPanel.add(addRow2Button);
        bottomPanel.add(removeRow2Button);

        add(bottomPanel, BorderLayout.SOUTH);

        radioTask16.addActionListener(e -> updateVisibility());
        radioTask17.addActionListener(e -> updateVisibility());

        loadButton.addActionListener(e -> loadFromFile());
        saveButton.addActionListener(e -> saveToFile());
        processButton.addActionListener(e -> processTask());

        addRow1Button.addActionListener(e -> {
            model1.addRow(new Object[]{""});
        });

        removeRow1Button.addActionListener(e -> {
            if (model1.getRowCount() > 0) {
                model1.removeRow(model1.getRowCount() - 1);
            }
        });

        addRow2Button.addActionListener(e -> {
            model2.addRow(new Object[]{""});
        });

        removeRow2Button.addActionListener(e -> {
            if (model2.getRowCount() > 0) {
                model2.removeRow(model2.getRowCount() - 1);
            }
        });

        updateVisibility();
    }

    private void updateVisibility() {
        boolean isTask16 = radioTask16.isSelected();
        labelTable2.setVisible(isTask16 ? false : true);
        inputTable2.setVisible(isTask16 ? false : true);

        if (isTask16) {
            inputTable2.getParent().setVisible(false);
            labelIndex1.setVisible(true);
            index1Field.setVisible(true);
            labelIndex2.setVisible(true);
            index2Field.setVisible(true);
        } else {
            inputTable2.getParent().setVisible(true);
            labelIndex1.setVisible(false);
            index1Field.setVisible(false);
            labelIndex2.setVisible(false);
            index2Field.setVisible(false);
        }
    }

    private void loadFromFile() {
        JFileChooser fileChooser = new JFileChooser(".");
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                Object[][] data = ListUtils.readFileTo2DArray(file.getAbsolutePath());

                // Очищаем таблицы
                model1.setRowCount(0);
                model2.setRowCount(0);
                modelOut.setRowCount(0);

                if (data.length > 0) {
                    int cols = data[0].length;

                    if (cols == 1) {
                        for (int i = 0; i < data.length; i++) {
                            if (data[i][0] != null && !data[i][0].toString().isEmpty()) {
                                model1.addRow(new Object[]{data[i][0]});
                            }
                        }
                    } else {
                        if (data.length >= 1) {
                            for (int j = 0; j < cols; j++) {
                                if (data[0][j] != null && !data[0][j].toString().isEmpty()) {
                                    model1.addRow(new Object[]{data[0][j]});
                                }
                            }
                        }
                        if (data.length >= 2) {
                            for (int j = 0; j < cols; j++) {
                                if (data[1][j] != null && !data[1][j].toString().isEmpty()) {
                                    model2.addRow(new Object[]{data[1][j]});
                                }
                            }
                        }
                    }
                }

                JOptionPane.showMessageDialog(this, "Данные загружены из файла: " + file.getName());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Ошибка чтения файла: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void saveToFile() {
        JFileChooser fileChooser = new JFileChooser(".");
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();

            String path = file.getAbsolutePath();
            if (!path.endsWith(".txt")) {
                file = new File(path + ".txt");
            }

            try {
                Object[][] data = new Object[modelOut.getRowCount()][1];
                for (int i = 0; i < modelOut.getRowCount(); i++) {
                    data[i][0] = modelOut.getValueAt(i, 0);
                }

                ListUtils.write2DArrayToFile(file.getAbsolutePath(), data);
                JOptionPane.showMessageDialog(this, "Данные сохранены в файл: " + file.getName());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Ошибка сохранения файла: " + e.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void processTask() {
        modelOut.setRowCount(0);

        try {
            if (radioTask16.isSelected()) {
                List<Integer> list = new ArrayList<>();
                for (int i = 0; i < model1.getRowCount(); i++) {
                    Object value = model1.getValueAt(i, 0);
                    if (value != null && !value.toString().trim().isEmpty()) {
                        list.add(Integer.parseInt(value.toString().trim()));
                    }
                }

                if (list.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Список 1 пуст!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int index1 = Integer.parseInt(index1Field.getText().trim());
                int index2 = Integer.parseInt(index2Field.getText().trim());

                ListUtils.sort(list, index1, index2);

                for (Integer val : list) {
                    modelOut.addRow(new Object[]{val});
                }

            } else {
                List<Integer> list1 = new ArrayList<>();
                for (int i = 0; i < model1.getRowCount(); i++) {
                    Object value = model1.getValueAt(i, 0);
                    if (value != null && !value.toString().trim().isEmpty()) {
                        list1.add(Integer.parseInt(value.toString().trim()));
                    }
                }

                List<Integer> list2 = new ArrayList<>();
                for (int i = 0; i < model2.getRowCount(); i++) {
                    Object value = model2.getValueAt(i, 0);
                    if (value != null && !value.toString().trim().isEmpty()) {
                        list2.add(Integer.parseInt(value.toString().trim()));
                    }
                }

                List<Integer> result = ListUtils.createNewList(list1, list2);

                for (Integer val : result) {
                    modelOut.addRow(new Object[]{val});
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ошибка: проверьте правильность ввода чисел!",
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setVisible(true);
        });
    }
}