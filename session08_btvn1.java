package session08_btvn1;

public class session08_btvn1 {
    public static void main(String[] args) {
        // Tao mang doi tuong
        Animals[] animalsArray = new Animals[2];

        // Tao doi tuong Dog va Cat
        Dog dog1 = new Dog("Buddy", 3, "Golden Retriever");
        Cat cat1 = new Cat("Whiskers", 2, "Ghi");

        // Them doi tuong vao mang
        animalsArray[0] = dog1;
        animalsArray[1] = cat1;

        // Hien thi thong tin va am thanh
        for (Animals animal : animalsArray){
            animal.displayInfo();
            System.out.println("Am thanh: "+ animal.makeSound());
        }
    }
}
