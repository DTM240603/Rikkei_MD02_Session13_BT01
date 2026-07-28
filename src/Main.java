import java.util.LinkedList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static LinkedList<Person> personList = new LinkedList<>();

    public static void main(String[] args) {
        int choice;
        do {
            displayMenu();
            choice = inputInteger("Lựa chọn của bạn: ");

            switch (choice) {
                case 1:
                    addPerson();
                    break;

                case 2:
                    deletePersonByEmail();
                    break;

                case 3:
                    displayPersonList();
                    break;

                case 4:
                    System.out.println("Đã thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 4);

        sc.close();
    }

    public static void displayMenu() {
        System.out.println("\n++++++++++++ MENU QUẢN LÝ NGƯỜI DÙNG ++++++++++++");
        System.out.println("1. Thêm người dùng");
        System.out.println("2. Xóa người dùng");
        System.out.println("3. Hiển thị danh sách người dùng");
        System.out.println("4. Thoát");
    }

    public static void addPerson() {
        System.out.println("\n--- NHẬP THÔNG TIN NGƯỜI DÙNG ---");

        String name = inputNotEmpty("Nhập tên người dùng: ");
        String email = inputNotEmpty("Nhập email người dùng: ");

        if (findPersonByEmail(email) != null) {
            System.out.println("Email đã tồn tại.");
            return;
        }

        String phone = inputNotEmpty("Nhập số điện thoại người dùng: ");

        Person person = new Person(name, email, phone);

        personList.add(person);

        System.out.println("Người dùng đã được thêm thành công.");
    }

    public static void deletePersonByEmail() {
        if (personList.isEmpty()) {
            System.out.println("Danh sách người dùng đang trống.");
            return;
        }

        String email = inputNotEmpty("Nhập email người dùng để xóa: ");

        Person person = findPersonByEmail(email);

        if (person == null) {
            System.out.println("Không tìm thấy người dùng có email: " + email);
        } else {
            personList.remove(person);
            System.out.println("Người dùng đã được xóa thành công.");
        }
    }

    public static void displayPersonList() {
        if (personList.isEmpty()) {
            System.out.println("Danh sách người dùng đang trống.");
            return;
        }

        System.out.println("\n--- DANH SÁCH NGƯỜI DÙNG ---");

        for (Person person : personList) {
            System.out.println(person);
        }
    }

    public static Person findPersonByEmail(String email) {
        for (Person person : personList) {
            if (person.getEmail().equalsIgnoreCase(email)) {
                return person;
            }
        }

        return null;
    }

    public static String inputNotEmpty(String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Vui lòng không để trống!");
        }
    }

    public static int inputInteger(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên.");
            }
        }
    }
}