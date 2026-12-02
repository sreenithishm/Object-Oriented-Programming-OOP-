package OOP3;

public class Inheritance {
    static class parent{
        int a=10;
    }
    static class child extends parent{
        public static void main(String[] args) {
            child obj =new child();
            System.out.println(obj.a);
        }
    }
}
