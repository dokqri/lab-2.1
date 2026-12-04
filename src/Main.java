public static void main(String[] args) {

    // 1. Создаём объекты класса Option (Excursion)
    Excursion cityTour = new Excursion("Экскурсия по историческому центру", 1500.0);
    Excursion divingTour = new Excursion("Дайвинг у кораллового рифа", 4200.0);

    // 2. Создаём 3 билета (Target), используя разные конструкторы
    CruiseTicket ticket1 = new CruiseTicket("Иванов И.И.", 20000.0, CruiseTicket.CABIN_INTERNAL);
    CruiseTicket ticket2 = new CruiseTicket("Петрова А.С.", 20000.0, CruiseTicket.CABIN_WINDOW);
    // Дополнительный конструктор (цепочка this(...)): тип каюты по умолчанию INTERNAL
    CruiseTicket ticket3 = new CruiseTicket("Сидоров К.М.", 35000.0);
    ticket3.setCabinType(CruiseTicket.CABIN_SUITE); // апгрейд каюты через сеттер

    System.out.println("Созданы билеты:");
    System.out.println(ticket1);
    System.out.println(ticket2);
    System.out.println(ticket3);
    System.out.println();

    // 3. Три перегруженных варианта calculateFinalPrice()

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

    // 4. Итоговая статистика (обновлялась при каждом confirmPayment)
    CruiseLine.printGlobalStats();
}