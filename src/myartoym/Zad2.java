package myartoym;

public class Zad2 {
        public static void main(String[] args) {
            Zad1 a1 = new Zad1("Пушкин", "Py@78.ru", 'm');
            System.out.println(a1);

            a1.setEmail("Py++@78.ru");
            System.out.println(a1);

            Zad1 a2 = new Zad1("Барто", "Bar@.ru", 'f');
            System.out.println(a2);
        }
}

