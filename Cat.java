package session08_btvn1;

public class Cat extends Animals{
    // Them thuoc tinh
    private String furColor; //mau long

    // Khoi tao ham mac dinh
    public Cat(){
    }

    // Khoi tao constructor co tham so
    public Cat(String name, int age, String furColor){
        super(name, age);
        this.furColor = furColor;
    }

    // Ghi de phuong thuc makeSound va displayInfo
    @Override
    public String makeSound(){
        return "Meow Meow";
    }

    @Override
    public void displayInfo(){
        super.displayInfo(); // goi phuong thuc displayInfo cua lop cha Animals
        System.out.println("Mau long: "+furColor);
    }
}
