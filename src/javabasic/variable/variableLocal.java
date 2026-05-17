public class variableLocal {

    public void sayHello() {
        int n = 10;      // Đây là biến local, nằm trong hàm
        System.out.println("Gia tri cua n la: " + n);
    }

    public static void main(String[] args) {
        String name = "thulta"; // Đây là biến local, nằm trong hàm
       // variableLocal bienLocal = new variableLocal();
       // bienLocal.sayHello();
        System.out.println("Hello " + name);
    }
}