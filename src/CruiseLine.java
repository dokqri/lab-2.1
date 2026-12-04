/**
 * Класс Manager: "CruiseLine" — управляющий модуль (симуляция простейшей СУБД),
 * ведёт глобальную статистику по всем оформленным билетам круизной линии.
 */
public class CruiseLine {

    // Статические поля -> общие для всех объектов, хранят состояние всей "системы"
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0.0;

    /**
     * Контролируемое изменение статических полей: вызывается при фиксации оплаты билета.
     */
    public static void confirmPayment(double amount) {
        totalOrdersCount++;
        totalRevenue += amount;
    }

    // ---- Статические геттеры ----

    public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    /**
     * Выводит в консоль аккуратно отформатированный отчёт о состоянии системы.
     */
    public static void printGlobalStats() {
        System.out.println("=====================================");
        System.out.println("   ГЛОБАЛЬНАЯ СТАТИСТИКА CruiseLine");
        System.out.println("=====================================");
        System.out.printf("Всего оформлено билетов : %d%n", totalOrdersCount);
        System.out.printf("Суммарная выручка       : %.2f руб.%n", totalRevenue);
        System.out.println("=====================================");
    }

    // ================== ТОЧКА ВХОДА ==================

    public static void main(String[] args) {

        // 1. Создаём объект класса Option (Excursion)
        Excursion cityTour = new Excursion("Экскурсия по историческому центру", 1500.0);
        Excursion divingTour = new Excursion("Дайвинг у кораллового рифа", 4200.0);

        // 2. Создаём минимум 3 разных объекта класса Target (CruiseTicket),
        //    используя разные конструкторы.
        CruiseTicket ticket1 = new CruiseTicket("Иванов И.И.", 20000.0, CruiseTicket.CABIN_INTERNAL);
        CruiseTicket ticket2 = new CruiseTicket("Петрова А.С.", 20000.0, CruiseTicket.CABIN_WINDOW);
        // Дополнительный конструктор (цепочка this(...)): тип каюты возьмётся по умолчанию (INTERNAL)
        CruiseTicket ticket3 = new CruiseTicket("Сидоров К.М.", 35000.0);
        ticket3.setCabinType(CruiseTicket.CABIN_SUITE); // явно апгрейдим каюту через сеттер

        System.out.println("Созданы билеты:");
        System.out.println(ticket1);
        System.out.println(ticket2);
        System.out.println(ticket3);
        System.out.println();

        // 3. Демонстрируем последовательный вызов всех трёх перегруженных вариантов
        //    метода calculateFinalPrice() для разных объектов.

        // Вариант 1: без опций
        double price1 = ticket1.calculateFinalPrice();
        System.out.printf("Билет Иванова (внутр. каюта, без экскурсии): %.2f руб.%n", price1);
        CruiseLine.confirmPayment(price1);

        // Вариант 2: билет + одна экскурсия (на одного человека)
        double price2 = ticket2.calculateFinalPrice(cityTour);
        System.out.printf("Билет Петровой (каюта с окном + экскурсия по центру): %.2f руб.%n", price2);
        CruiseLine.confirmPayment(price2);

        // Вариант 3: билет + экскурсия на несколько человек (с валидацией)
        double price3 = ticket3.calculateFinalPrice(divingTour, 3);
        System.out.printf("Билет Сидорова (люкс-каюта + дайвинг на 3 чел.): %.2f руб.%n", price3);
        CruiseLine.confirmPayment(price3);

        System.out.println();

        // 4. Глобальная статистика уже обновлялась при каждом confirmPayment(...)

        // 5. Финальный вывод статистики
        CruiseLine.printGlobalStats();
    }
}
