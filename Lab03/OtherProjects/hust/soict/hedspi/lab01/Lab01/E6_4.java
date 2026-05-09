import javax.swing.JOptionPane;

public class E6_4 {
    public static void main(String[] args) {

        int month = 0;
        int year;

        while (true) {
            String input = JOptionPane.showInputDialog(null,
                    "Nhap thang (vd: Jan, January, 1):");

            if (input == null) System.exit(0);

            input = input.trim().toLowerCase();
            month = convertMonth(input);

            if (month != 0) break;

            JOptionPane.showMessageDialog(null, "Thang khong hop le, nhap lai!");
        }

        while (true) {
            String input = JOptionPane.showInputDialog(null,
                    "Nhap nam:");

            if (input == null) System.exit(0);

            try {
                year = Integer.parseInt(input);
                if (year >= 0) break;
            } catch (Exception e) {
            }

            JOptionPane.showMessageDialog(null, "Nam khong hop le, nhap lai!");
        }

        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        int days;

        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                days = 31; break;
            case 4: case 6: case 9: case 11:
                days = 30; break;
            case 2:
                days = isLeap ? 29 : 28;
                break;
            default:
                days = 0;
        }

        JOptionPane.showMessageDialog(null,
                "Thang " + month + " nam " + year + " co " + days + " ngay");

        System.exit(0);
    }

    public static int convertMonth(String m) {
        switch (m) {
            case "1": case "jan": case "jan.": case "january":
                return 1;
            case "2": case "feb": case "feb.": case "february":
                return 2;
            case "3": case "mar": case "mar.": case "march":
                return 3;
            case "4": case "apr": case "apr.": case "april":
                return 4;
            case "5": case "may": case "may.":
                return 5;
            case "6": case "jun": case "june":
                return 6;
            case "7": case "jul": case "july":
                return 7;
            case "8": case "aug": case "aug.": case "august":
                return 8;
            case "9": case "sep": case "sept.": case "september":
                return 9;
            case "10": case "oct": case "oct.": case "october":
                return 10;
            case "11": case "nov": case "nov.": case "november":
                return 11;
            case "12": case "dec": case "dec.": case "december":
                return 12;
            default:
                return 0;
        }
    }
}