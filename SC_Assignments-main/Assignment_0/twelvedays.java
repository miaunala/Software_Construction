// The Twelve Days of Christmas
// According to the lyrics found here:
// https://www.41051.com/xmaslyrics/twelvedays.html

public class twelvedays {

    static String[] DAYS = {
        "first",
        "second",
        "third",
        "fourth",
        "fifth",
        "sixth",
        "seventh",
        "eighth",
        "ninth",
        "tenth",
        "eleventh",
        "twelfth"
    };

    static void Gifts(int day) {

        // The gifts the true love gave
        switch (day) {
            case 12:
                System.out.println("12 Drummers Drumming,");
            case 11:
                System.out.println("11 Pipers Piping,");
            case 10:
                System.out.println("10 Lords a Leaping,");
            case 9:
                System.out.println("9 Ladies Dancing,");
            case 8:
                System.out.println("8 Maids a Milking,");
            case 7:
                System.out.println("7 Swans a Swimming,");
            case 6:
                System.out.println("6 Geese a Laying,");
            case 5:
                System.out.println("5 Golden Rings,");
            case 4:
                System.out.println("4 Calling Birds,");
            case 3:
                System.out.println("3 French Hens,");
            case 2:
                System.out.println("2 Turtle Doves");
            default:
                System.out.println("and a Partridge in a Pear Tree.");
        }
    }

    public static void main(String[] args) {


        for (int day = 1; day <= 12; day++) {


            System.out.print("On the " + DAYS[day - 1] + " day of Christmas\nmy true love sent to me:\n");


            if (day == 1) {
                System.out.println("A Partridge in a Pear Tree.");
            }
			else {
                Gifts(day);
            }

            System.out.println();
        }
    }
}
