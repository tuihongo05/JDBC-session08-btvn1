package session08_btvn1;

public class Dog extends Animals {
    // Them thuoc tinh
    private String breed; //giong cho

    // Khoi tao ham mac dinh
    public Dog(){
    }

    // Khoi tao ham co tham so
    public Dog(String name, int age, String breed){
        super(name, age); //goi constructor cua lop cha Animals
        this.breed = breed;
    }

    // Ghi de phuong thuc makeSound
    @Override
    public String makeSound(){
        return "Woof Woof\n";
    }

    // Ghi de phuong thuc displayInfo
    @Override
    public void displayInfo(){
        super.displayInfo(); //goi phuong thuc displayInfo cua lop cha Animals
        System.out.println("Giong cho: "+breed);
    }
}
