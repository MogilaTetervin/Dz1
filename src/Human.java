public class Human {
    private String name;
    private int age;
    private double height;
    private String country;

    // КОНСТРУКТОРЫ ГЕТТЕРЫ И СЕТТЕРЫ
    public Human(){
        this.name = "Неизвестно";
        this.age = 0;
        this.height = 0.0;
        this.country = "Неизвестно";
    }
    public Human(String name,int age){
        this.name = name;
        this.age = age;
    }
    public Human(String name, int age, double height, String country){
        this.name = name;
        this.age = age;
        this.height = height;
        this.country = country;
    }

    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public double getHeight(){
        return height;
    }
    public String getCountry(){
        return country;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setHeight(double height){
        this.height = height;
    }
    public void setCountry(String country){
        this.country = country;
    }



    public void sayHello(){
        System.out.println("Привет! Меня зовут" + name);
    }

    public boolean isAdult(){
        return age >=18;
    }
    public void sayInfo(){
        System.out.println("Имя" + name);
        System.out.println("Возраст" + age);
        System.out.println("Рост" + height);
        System.out.println("Страна" + country);
    }

}
