import java.util.Scanner;
import sergey.mironov.A;
import mironov.sergey.B;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int earnings = 0;    // доходы
        int spendings = 0;   // расходы


        while (true) {
            System.out.println("Выберите операцию и введите её номер:");
            System.out.println("1. Добавить новый доход");
            System.out.println("2. Добавить новый расход");
            System.out.println("3. Выбрать систему налогообложения");
            System.out.println("end");
            String input = scanner.nextLine();
            if ("end".equals(input)) {
                break;
            }

            int operation = Integer.parseInt(input);
            int x = A.taxEarningsMinusSpendings(earnings, spendings);
            int y = B.taxEarnings(earnings);

            switch (operation) {

                case 1:
                    System.out.println("Введите сумму дохода:");
                    String moneyStr = scanner.nextLine(); // Не используйте тут nextInt (!)
                    int money = Integer.parseInt(moneyStr);
                    earnings += money;
                    break;

                case 2:
                    System.out.println("Введите сумму расхода:");
                    String cashExp = scanner.nextLine();
                    int cash = Integer.parseInt(cashExp);
                    spendings += cash;
                    break;

                case 3:
                    int z = Math.abs(x-y);
                    if (x>y) {
                        System.out.println("Мы советуем вам УСН доходы");
                    } else if (x<y){
                        System.out.println("Мы советуем вам УСН доходы минус расходы");
                    } else {
                        System.out.println("Можете выбрать любую систему налогообложения");
                    }

                    if (x>y){
                        System.out.println("Ваш налог составит: " + y);
                        System.out.println("Налог на другой системе: " + x);
                    } else if (x<y){
                        System.out.println("Ваш налог составит: " + x);
                        System.out.println("Налог на другой системе: " + y);
                    }

                    System.out.println("Экономия: " + z);

                    break;

                default:
                    System.out.println("Такой операции нет");
            }
        }
        System.out.println("Программа завершена!");
    }


}
