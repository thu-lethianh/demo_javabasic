package javabasic.variable;

public class variableInstance {
    String name = "thulta"; //biến cục bộ khai báo trong class, ngoài hàm
    int age = 30;
    String city = "HCM";
    public void  getInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
    public static void main(String[] args) {
        variableInstance Info = new variableInstance(); //khởi tạo đối tượng class
        System.out.println("City: " + Info.city);
        Info.getInfo();
    }
}