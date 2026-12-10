package session08_btvn1;

public class Animals {
    // Thuoc tinh
    private String name;
    private int age;

    // Ham khoi tao mac dinh
    public Animals(){
    }

    // Ham khoi tao co tham so
    public Animals(String name, int age){
        if (name == null || name.isEmpty()){
            System.err.println("Ten khong duoc de trong");
        }
        if (age < 0){
            System.err.println("Tuoi khong duoc am");
        }
        this.name = name;
        this.age = age;
    }


    // Phuong thuc

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0){
            System.err.println("Tuoi khong duoc am");
        }
        this.age = age;
    }

    // Hien thi
    public void displayInfo(){
        System.out.println("Ten: "+name+ " Tuoi: "+age);
    }

    public String makeSound(){
        return "Some generic sound";
    }
}