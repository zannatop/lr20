import java.util.Scanner;

// Класс Calc для выполнения математических операций
class Calc {
    private static Calc schit = new Calc(); // Статический экземпляр класса Calc (singleton)

    // Приватный конструктор, чтобы предотвратить создание других экземпляров
    private Calc() {
        this.schit = null; // Устанавливаем экземпляр в null
    }

    // Метод для получения единственного экземпляра класса Calc
    public static Calc getSchit() {
        return schit; // Возвращаем единственный экземпляр
    }

    // Метод для выполнения вычислений
    public void calculate(double x, double y) {
        if (y == 0) { // Проверяем, не равен ли y нулю
            System.out.println("Деление на ноль недопустимо"); // Если да, выводим сообщение об ошибке
            return; // Выходим из метода
        }
        // Вычисляем результат выражения 2*x + 3/y
        double result = 2 * x + 3 / y;
        // Выводим результат на экран
        System.out.println("Результат выражения 2*" + x + " + 3/" + y + " = " + result);
    }
}

// Главный класс для запуска программы
public class Main {
    public static void main(String[] args) {
        Calc calc = Calc.getSchit(); // Получаем экземпляр класса Calc

        Scanner in = new Scanner(System.in); // Создаем объект Scanner для считывания ввода
        Scanner in2 = new Scanner(System.in); // Создаем второй объект Scanner (необязательно)

        System.out.println("Выражение 2*х+3/y."); // Информируем пользователя о выражении
        System.out.println("Введите число x: "); // Запрашиваем ввод числа x
        double x = in.nextDouble(); // Считываем значение x

        System.out.println("Введите число y: "); // Запрашиваем ввод числа y
        double y = in2.nextDouble(); // Считываем значение y

        calc.calculate(x, y); // Вызываем метод calculate для выполнения вычисления
    }
}