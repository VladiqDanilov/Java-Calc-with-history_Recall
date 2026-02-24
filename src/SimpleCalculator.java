import java.util.ArrayList;
import java.util.Scanner;

public class SimpleCalculator {
    // Класс для хранения операции и результата
    static class Calculation {
        String operation;
        double result;

        Calculation(String operation, double result) {
            this.operation = operation;
            this.result = result;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Calculation> history = new ArrayList<>();

        System.out.println("Калькулятор с историей результатов");
        System.out.println("Введите 'q' для выхода");

        while (true) {
            System.out.println("\nВыберите действие:");
            System.out.println("1 - Новая операция");
            System.out.println("2 - Показать историю");
            System.out.println("q - Выход");

            String choice = scanner.nextLine();

            if (choice.equals("q")) {
                break;
            }

            if (choice.equals("1")) {
                // Новая операция
                System.out.print("Введите первое число: ");
                double num1 = scanner.nextDouble();
                scanner.nextLine(); // очистка буфера

                System.out.print("Введите операцию (+, -, *, /): ");
                String operation = scanner.nextLine();

                System.out.print("Введите второе число: ");
                double num2 = scanner.nextDouble();
                scanner.nextLine(); // очистка буфера

                double result = calculate(num1, num2, operation);
                String operationString = num1 + " " + operation + " " + num2 + " = " + result;

                // Сохраняем в историю
                history.add(new Calculation(operationString, result));

                System.out.println("Результат: " + result);

            } else if (choice.equals("2")) {
                // Показать историю
                if (history.isEmpty()) {
                    System.out.println("История пуста");
                } else {
                    System.out.println("\nИстория результатов:");
                    for (int i = 0; i < history.size(); i++) {
                        int historyNumber = history.size() - i;
                        Calculation calc = history.get(i);
                        System.out.println(historyNumber + " - " + calc.operation);
                    }

                    System.out.print("\nВведите номер результата (1 - последний, 2 - предпоследний...): ");
                    String input = scanner.nextLine();

                    try {
                        int index = Integer.parseInt(input);
                        if (index >= 1 && index <= history.size()) {
                            // Преобразуем ввод пользователя в индекс массива
                            int actualIndex = history.size() - index;
                            Calculation calc = history.get(actualIndex);
                            System.out.println("Результат: " + calc.result);
                            System.out.println("Операция: " + calc.operation);
                        } else {
                            System.out.println("Неверный номер");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Введите число");
                    }
                }
            }
        }

        scanner.close();
        System.out.println("Программа завершена");
    }

    // Метод для вычислений
    private static double calculate(double num1, double num2, String operation) {
        switch (operation) {
            case "+":
                return num1 + num2;
            case "-":
                return num1 - num2;
            case "*":
                return num1 * num2;
            case "/":
                if (num2 != 0) {
                    return num1 / num2;
                } else {
                    System.out.println("Ошибка: деление на ноль!");
                    return 0;
                }
            default:
                System.out.println("Неизвестная операция");
                return 0;
        }
    }
}