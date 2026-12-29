package hello;

// import java.util.Scanner;
import java.util.Arrays;
// import java.util.Comparato 
import javax.xml.XMLConstants;

public class Hellos {
    public static void main(String[] args) {

        // Student p = new Student();
        // Student.setNumber(11);
        // System.out.println(Student.number);
    }

    void hellos() {
        System.out.println("hellos");
    }

    void asyncHello() {
        // Person r = new Person() {
        //     @Override
        //     public String getName() {
        //         hellos();
        //         return "ss";
        //     }

        //     @Override
        //     public void setName(String[] name) {
        //         System.out.println("setName");
        //     }
        // };
        // new Thread(r).start();
        // new Thread(() -> System.out.println(r.getName())).start();

    }
}

// interface Person {
//     String[] name = { "ss" };

//     String getName();

//     void setName(String[] name);

//     default void run() {
//         System.out.println(getName() + " run");
//     }

//     default void run2() {
//         System.out.println(getName() + " run2");
//     }
// }

// class Student implements Person {

//     public static int number;

//     public void demo(String... names) {
//         System.out.println(Arrays.toString(names));
//     }

//     @Override
//     public String getName() {
//         return "ss";
//     }

//     @Override
//     public void setName(String[] name) {
//         throw new UnsupportedOperationException("Unimplemented method 'setName'");
//     }

//     static void setNumber0(int value) {
//         number = value;
//     }

//     public static void setNumber(int value) {
//         number = value;
//         Student.setNumber0(66);
//     }
// }
