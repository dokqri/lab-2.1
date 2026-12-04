/**
 * Класс Target: "CruiseTicket" — билет на круизный лайнер.
 * Управляет расчётом итоговой стоимости с учётом типа каюты
 * и опциональной экскурсии.
 */
public class CruiseTicket {

    // ---- "Магические числа" вынесены в именованные константы ----
    private static final double COEFFICIENT_INTERNAL = 1.00; // Внутренняя каюта: +0%
    private static final double COEFFICIENT_WINDOW    = 1.45; // С окном:          +45%
    private static final double COEFFICIENT_SUITE     = 2.20; // Люкс с балконом:  +120%

    public static final String CABIN_INTERNAL = "INTERNAL";
    public static final String CABIN_WINDOW = "WINDOW";
    public static final String CABIN_SUITE = "SUITE";
    private static final String DEFAULT_CABIN_TYPE = CABIN_INTERNAL;

    // ---- Поля объекта (все private -> инкапсуляция) ----
    private final String passengerName;   // текстовое поле: имя пассажира
    private final double basePrice;       // числовое поле: базовая стоимость билета
    private String cabinType;             // тип каюты: INTERNAL / WINDOW / SUITE (может меняться -> есть сеттер)
    private Excursion excursion = null;   // поле связи (агрегация): по умолчанию экскурсия не подключена

    /**
     * Основной конструктор — принимает все параметры для инициализации полей объекта.
     */
    public CruiseTicket(String passengerName, double basePrice, String cabinType) {
        this.passengerName = passengerName;
        this.basePrice = basePrice;
        setCabinType(cabinType); // валидация типа каюты через сеттер
    }

    /**
     * Дополнительный конструктор — принимает только имя и базовую стоимость.
     * Тип каюты по умолчанию задаётся внутри конструктора ("INTERNAL").
     * Реализует цепочку конструкторов (Constructor Chaining) через this(...).
     */
    public CruiseTicket(String passengerName, double basePrice) {
        this(passengerName, basePrice, DEFAULT_CABIN_TYPE);
    }

    // ---- Геттеры ----

    public String getPassengerName() {
        return passengerName;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getCabinType() {
        return cabinType;
    }

    public Excursion getExcursion() {
        return excursion;
    }

    // ---- Сеттер для изменяемого параметра (тип каюты) с валидацией ----

    public void setCabinType(String cabinType) {
        if (cabinType == null) {
            throw new IllegalArgumentException("Тип каюты не может быть null");
        }
        String normalized = cabinType.toUpperCase();
        if (!normalized.equals(CABIN_INTERNAL)
                && !normalized.equals(CABIN_WINDOW)
                && !normalized.equals(CABIN_SUITE)) {
            throw new IllegalArgumentException("Неизвестный тип каюты: " + cabinType);
        }
        this.cabinType = normalized;
    }

    /**
     * Возвращает коэффициент наценки в зависимости от типа каюты.
     * Используется современный синтаксис Switch Expressions (Java 14+).
     */
    private double resolveCabinCoefficient() {
        return switch (cabinType) {
            case CABIN_INTERNAL -> COEFFICIENT_INTERNAL;
            case CABIN_WINDOW -> COEFFICIENT_WINDOW;
            case CABIN_SUITE -> COEFFICIENT_SUITE;
            default -> throw new IllegalStateException("Некорректный тип каюты: " + cabinType);
        };
    }

    // ================== ПЕРЕГРУЗКА МЕТОДОВ (Method Overloading) ==================

    /**
     * Вариант 1: рассчитывает стоимость билета на основе базовой цены
     * и коэффициента тарифа (типа каюты), без учёта экскурсий.
     */
    public double calculateFinalPrice() {
        return basePrice * resolveCabinCoefficient();
    }

    /**
     * Вариант 2: связывает переданную экскурсию с текущим билетом
     * (записывает её в поле excursion) и возвращает суммарную стоимость
     * (билет с учётом тарифа каюты + стоимость экскурсии на одного человека).
     */
    public double calculateFinalPrice(Excursion excursion) {
        this.excursion = excursion;
        return calculateFinalPrice() + excursion.getPrice();
    }

    /**
     * Вариант 3 (по спецификации варианта №12): экскурсия заказывается
     * сразу на несколько человек. Содержит валидацию параметра people.
     * Итог = билет с учётом тарифа каюты + (цена экскурсии * число человек).
     */
    public double calculateFinalPrice(Excursion excursion, int people) {
        if (people <= 0) {
            throw new IllegalArgumentException(
                    "Количество человек на экскурсии должно быть положительным: " + people);
        }
        this.excursion = excursion;
        return calculateFinalPrice() + excursion.getPrice() * people;
    }

    @Override
    public String toString() {
        return "CruiseTicket{passenger='" + passengerName + "', basePrice=" + basePrice
                + ", cabinType='" + cabinType + "', excursion=" + excursion + '}';
    }
}
