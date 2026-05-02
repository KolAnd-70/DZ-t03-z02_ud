public class Main {
    public static void main(String[] args) {
        // Переменные для хранения входных данных
        int currentBalance = 100;  // Текущая сумма на счету клиента (можно изменить)
        int rechargeAmount = 1100; // Сумма пополнения счёта (можно изменить)

        // Переменные для расчёта результата
        int bonus = 0;             // Количество бонусных рублей
        int finalBalance = 0;     // Итоговая сумма на счету

        // Проверяем, превышает ли сумма пополнения порог в 1000 рублей
        if (rechargeAmount > 1000) {
            // Рассчитываем бонус: количество полных сотен в сумме пополнения
            bonus = rechargeAmount / 100;
            // Итоговая сумма = текущий баланс + пополнение + бонус
            finalBalance = currentBalance + rechargeAmount + bonus;
        } else {
            // Если пополнение <= 1000, бонус не начисляется
            bonus = 0;
            // Итоговая сумма = текущий баланс + пополнение
            finalBalance = currentBalance + rechargeAmount;
        }

        // Выводим результаты на экран
        System.out.println("Сумма пополнения: " + rechargeAmount + " руб.");
        System.out.println("Начисленный бонус: " + bonus + " руб.");
        System.out.println("Итоговая сумма на счету: " + finalBalance + " руб.");
    }
}
