import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Oddiy method

//        Person person = new Person();
//        person.summa(23,34);
//
////        Generics method
//
//        person.qoshish(34 );
//        person.qoshish("Asssalomu aleykum qalesla");
//
//
        Date date = new Date();
        System.out.println(date.getDay());
//        System.out.println(date.getTime());
//        System.out.println(date.getYear());
//
//
//        Calendar calendar = Calendar.getInstance();
//        System.out.println(calendar.getTime());
//        System.out.println(calendar.getTimeZone());
//        System.out.println(calendar.getCalendarType());
//        System.out.println(calendar.getTimeInMillis());
//
//        System.out.println(calendar.get(Calendar.APRIL));
//        System.out.println(calendar.get(Calendar.AM));
//        System.out.println(calendar.get(Calendar.MINUTE));


//        VAzifa

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ismingizni kiriting: ");
        String ism = scanner.nextLine();

        System.out.print("Familiyangizni kiriting: ");
        String surname = scanner.nextLine();

        System.out.print("Yoshingizni kiriting: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Adressingizni kiriting: ");
        String address = scanner.nextLine();

        scanner.close();

        System.out.println(
                "Ismingiz: " + ism +
                        ", Familiyangiz: " + surname +
                        ", Yoshingiz: " + age +
                        ", Adresingiz: " + address +
                        ", Tug‘ilgan sana: " + "." +
                        date.getYear()
        );



    }
}