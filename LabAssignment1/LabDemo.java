public class LabDemo {

    public static void main(String[] args) {

        // Creating Date

        Date d1 = new Date(10,3,2026);

        // Lab objects using different constructors

        Lab lab1 = new Lab();
        Lab lab2 = new Lab("COMSATS","Computer Science");
        Lab lab3 = new Lab("COMSATS","Computer Science","BCS-A");
        Lab lab4 = new Lab("COMSATS","Computer Science","BCS-B","Programming Lab",40,10,d1);

        // Copy constructor

        Lab lab5 = new Lab(lab4);

        // Booking computers

        lab4.bookComputers(5);

        // Cancel booking

        lab4.cancelBooking(3);

        // Compare labs

        if(lab4.equals(lab5))
            System.out.println("Lab4 and Lab5 are equal");
        else
            System.out.println("Lab4 and Lab5 are not equal");

        // Print lab details

        System.out.println(lab1);
        System.out.println(lab2);
        System.out.println(lab3);
        System.out.println(lab4);
        System.out.println(lab5);

        // Total labs created

        System.out.println("\nTotal Labs Created: " + Lab.getTotalLabs());
    }
}