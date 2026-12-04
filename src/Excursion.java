/**
 * Класс Option: "Экскурсия" — независимая дополнительная услуга,
 * которую пассажир может подключить к своему круизному билету.
 */
public class Excursion {

    // Все поля private -> инкапсуляция.
    private final String name;   // наименование экскурсии, после создания не меняется -> final
    private double price;        // базовая стоимость экскурсии (за одного человека)

    /** Полный конструктор для инициализации всех полей. */
    public Excursion(String name, double price) {
        this.name = name;
        setPrice(price); // используем сеттер, чтобы валидация сработала и при создании объекта
    }

    // ---- Геттеры ----

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // ---- Сеттер с валидацией ----

    /**
     * Устанавливает стоимость экскурсии.
     * Стоимость не может быть отрицательной.
     */
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException(
                    "Стоимость экскурсии не может быть отрицательной: " + price);
        }
        this.price = price;
    }

    @Override
    public String toString() {
        return "Excursion{name='" + name + "', price=" + price + '}';
    }
}
