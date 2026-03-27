package bai4.code;
class Animal{
    public void makeSound(){
        System.out.println("Animal sound.");
    }
}
class Dog extends Animal{
    @Override
    public void makeSound(){
        System.out.println("Woof woof.");
    }
}
class Cat extends Animal{
    @Override
    public void makeSound() {
        System.out.println("Meows meows");
    }
}
class Duck extends Animal{ }
public class Main {
    public static void main(String[] args) {
        Animal a=new Dog();
        if (a instanceof Cat) {
            Cat c = (Cat) a;
            c.makeSound();
        }
        else{
            System.out.println("Day khong phai la meo");
        }
    }
}
//khi chưa sử dụng if instanceof thì chuong trình bị lỗi do không thể ép kiểu a đang trỏ tới Dog thành Cat được
//tên lỗi :Exception in thread "main" java.lang.ClassCastException: class Dog cannot be cast to class Cat (Dog and Cat are in unnamed module of loader 'app')at Main.main(Main.java:22)
