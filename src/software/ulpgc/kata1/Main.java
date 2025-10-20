package software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {
    static void main() {
        Person person = new Person("Alejandro", LocalDate.of(2004, 10, 11));
        System.out.println(person);
    }
}
