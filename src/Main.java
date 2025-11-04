public class Main {
    public static void main(String[] args) {
        // Создаем людей разными способами
        Human person1 = new Human(); // Пустой конструктор
        Human person2 = new Human("Анна", 25); // Только имя и возраст
        Human person3 = new Human("Иван", 30, 180.5, "Россия"); // Все параметры

        // Устанавливаем значения через сеттеры
        person1.setName("Мария");
        person1.setAge(20);
        person1.setHeight(165.0);
        person1.setCountry("Украина");

        // Используем перегруженный сеттер
        person2.setName("Анна");

        // Вызываем методы
        person1.sayHello(); // Привет! Меня зовут Мария
        person3.sayInfo();

        // Используем геттеры
        System.out.println(person2.getName() + " взрослый: " + person2.isAdult());
    }
}