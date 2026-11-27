import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;

public class Main {

    // допоміжний метод для безпечного читання рядка з консолі
    static String readConsoleLine(BufferedReader console) throws IOException {
        String s = console.readLine();
        return s == null ? "" : s.trim();
    }

    // відкриття вхідного файлу (повторний запит, поки файл не знайдено)
    static BufferedReader openInput(BufferedReader console) throws IOException {
        BufferedReader reader = null;
        while (reader == null) {
            System.out.print("Введіть назву вхідного файлу: ");
            String fileName = readConsoleLine(console);
            try {
                reader = new BufferedReader(new FileReader(fileName));
            } catch (IOException ex) {
                System.out.println("Файл не знайдено. Спробуйте ще раз.");
            }
        }
        return reader;
    }

    // відкриття вихідного файлу: створення, перезапис або дописування
    static BufferedWriter openOutput(BufferedReader console) throws IOException {
        BufferedWriter writer = null;
        while (writer == null) {
            System.out.print("Введіть назву вихідного файлу: ");
            String fileName = readConsoleLine(console);
            File f = new File(fileName);
            boolean append = false;
            if (!f.exists()) {
                System.out.print("Файлу не існує. Створити? (y/n): ");
                if (!readConsoleLine(console).equalsIgnoreCase("y"))
                    continue;
            } else {
                System.out.print("Файл існує. Перезаписати (r) чи дописати в кінець (a)? ");
                String answer = readConsoleLine(console);
                if (answer.equalsIgnoreCase("a"))
                    append = true;
                else if (!answer.equalsIgnoreCase("r")) {
                    System.out.println("Невірний вибір.");
                    continue;
                }
            }
            try {
                writer = new BufferedWriter(new FileWriter(f, append));
            } catch (IOException ex) {
                System.out.println("Не вдалося відкрити файл для запису.");
            }
        }
        return writer;
    }

    // Завдання 1: вилучити повтори рядків і відсортувати їх за алфавітом
    static void task1(BufferedReader console) throws IOException {
        BufferedReader reader = openInput(console);

        // колекція для збереження рядків, прочитаних з файлу
        ArrayList<String> lines = new ArrayList<String>();
        String line;
        while ((line = reader.readLine()) != null) {
            lines.add(line);
        }
        reader.close();

        // вилучення повторень рядків
        int i = 0;
        while (i < lines.size()) {
            if (lines.indexOf(lines.get(i)) != i)
                lines.remove(i);
            else
                i++;
        }

        // сортування рядків в алфавітному порядку
        Collections.sort(lines);

        BufferedWriter writer = openOutput(console);
        for (i = 0; i < lines.size(); i++) {
            writer.write(lines.get(i));
            writer.newLine();
        }
        writer.close();
        System.out.println("Готово");
    }

    // Завдання 2: видалити зайві пропуски
    static void task2(BufferedReader console) throws IOException {
        BufferedReader reader = openInput(console);
        BufferedWriter writer = openOutput(console);

        String line;
        while ((line = reader.readLine()) != null) {
            // trim() прибирає пропуски на початку і в кінці,
            // replaceAll стискає кілька пропусків/табуляцій до одного пробілу;
            // порожні рядки залишаються порожніми
            line = line.trim().replaceAll("[ \\t]+", " ");
            writer.write(line);
            writer.newLine();
        }
        reader.close();
        writer.close();
        System.out.println("Готово");
    }

    public static void main(String[] args) {
        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
        boolean run = true;
        while (run) {
            System.out.println();
            System.out.println("МЕНЮ");
            System.out.println("1 - Завдання (унікальні рядки, сортування)");
            System.out.println("2 - Завдання (видалення зайвих пропусків)");
            System.out.println("0 - Вихід");
            System.out.print("Ваш вибір: ");
            try {
                String choice = readConsoleLine(console);
                switch (choice) {
                    case "1":
                        task1(console);
                        break;
                    case "2":
                        task2(console);
                        break;
                    case "0":
                        run = false;
                        break;
                    default:
                        System.out.println("Невірний пункт меню.");
                }
            } catch (IOException ex) {
                System.out.println("Помилка вводу-виводу: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Помилка!");
            }
        }
        try {
            console.close();
        } catch (IOException ex) {
            System.out.println("Помилка закриття консольного потоку.");
        }
        System.out.println("Програму завершено.");
    }
}