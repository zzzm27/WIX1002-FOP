/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package viva2;
import java.util.Scanner;


public class Question6 {
 public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.print("Enter departure month (1-12): ");
        int depMonth = sc.nextInt();
        while (depMonth < 1 || depMonth > 12) {
            System.out.println("Please enter a number between 1 and 12");
            System.out.print("Enter departure month (1-12): ");
            depMonth = sc.nextInt();
        }

                System.out.print("Enter departure year (1901-2100): ");
        int depYear = sc.nextInt();
        while (depYear < 1901 || depYear > 2100) {
            System.out.println("Please enter a year between 1901 and 2100");
            System.out.print("Enter departure year (1901-2100): ");
            depYear = sc.nextInt();
        }

        System.out.print("Enter departure day: ");
        int depDay = sc.nextInt();
        while (!isValidDate(depDay, depMonth, depYear)) {
            System.out.println("Invalid day for " + getMonthName(depMonth) + " " + depYear);
            System.out.print("Enter departure day: ");
            depDay = sc.nextInt();
        }

        sc.nextLine(); 

        System.out.print("Enter departure time (HH:MM): ");
        String timeInput = sc.nextLine();
        int depMinutesOfDay = parseTime(timeInput);
        while (depMinutesOfDay == -1) {
            System.out.println("Invalid time. Use HH:MM (24-hour)");
            System.out.print("Enter departure time (HH:MM): ");
            timeInput = sc.nextLine();
            depMinutesOfDay = parseTime(timeInput);
        }

        System.out.print("Enter flight hours (0-48): ");
        int flightHours = sc.nextInt();
        while (flightHours < 0 || flightHours > 48) {
            System.out.println("Please enter flight hours between 0 and 48");
            System.out.print("Enter flight hours (0-48): ");
            flightHours = sc.nextInt();
        }

        System.out.print("Enter flight minutes (0-59): ");
        int flightMinutes = sc.nextInt();
        while (flightMinutes < 0 || flightMinutes > 59) {
            System.out.println("Please enter flight minutes between 0 and 59");
            System.out.print("Enter flight minutes (0-59): ");
            flightMinutes = sc.nextInt();
        }

        System.out.print("Enter departure UTC offset (-12 to 14): ");
        int depOffset = sc.nextInt();
        while (depOffset < -12 || depOffset > 14) {
            System.out.println("Please enter an offset between -12 and 14");
            System.out.print("Enter departure UTC offset (-12 to 14): ");
            depOffset = sc.nextInt();
        }

        System.out.print("Enter arrival UTC offset (-12 to 14): ");
        int arrOffset = sc.nextInt();
        while (arrOffset < -12 || arrOffset > 14) {
            System.out.println("Please enter an offset between -12 and 14");
            System.out.print("Enter arrival UTC offset (-12 to 14): ");
            arrOffset = sc.nextInt();
        }

        int depDays = daysSince1900(depDay, depMonth, depYear);
        int totalDepMinutes = (depDays * 1440) + depMinutesOfDay;

        int durationMinutes = (flightHours * 60) + flightMinutes;
        int offsetDiffMinutes = (arrOffset - depOffset) * 60;

        int totalArrMinutes = totalDepMinutes + durationMinutes + offsetDiffMinutes;

        int arrDays = totalArrMinutes / 1440;
        int arrMinutesOfDay = totalArrMinutes % 1440;

        
        int[] arrDate = dateFromDays(arrDays);
        int arrDay = arrDate[0];
        int arrMonth = arrDate[1];
        int arrYear = arrDate[2];

        System.out.println("Departure: " + dayName(depDays) + ", " + twoDigits(depDay) + " "
                + getMonthName(depMonth) + " " + depYear + ", "
                + formatTime(depMinutesOfDay) + " (" + formatOffset(depOffset) + ")");

        System.out.println("Flight time: " + flightHours + "h " + flightMinutes + "m");

        System.out.println("Arrival: " + dayName(arrDays) + ", " + twoDigits(arrDay) + " "
                + getMonthName(arrMonth) + " " + arrYear + ", "
                + formatTime(arrMinutesOfDay) + " (" + formatOffset(arrOffset) + ")");

        int dayDiff = arrDays - depDays;
        if (dayDiff == 0) {
            System.out.println("Arrival is on the same calendar date.");
        } else if (dayDiff > 0) {
            System.out.println("Arrival is " + dayDiff + " calendar day(s) later.");
        } else {
            System.out.println("Arrival is " + (-dayDiff) + " calendar day(s) earlier.");
        }

        sc.close();
    }


    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }
        if (year % 100 == 0) {
            return false;
        }
        if (year % 4 == 0) {
            return true;
        }
        return false;
    }


    public static int daysInMonth(int month, int year) {
        int[] days = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (month == 2 && isLeapYear(year)) {
            return 29;
        }
        return days[month];
    }


    public static boolean isValidDate(int day, int month, int year) {
        if (year < 1901 || year > 2100) {
            return false;
        }
        if (month < 1 || month > 12) {
            return false;
        }
        int maxDay = daysInMonth(month, year);
        if (day < 1 || day > maxDay) {
            return false;
        }
        return true;
    }

    public static int daysSince1900(int day, int month, int year) {
        int totalDays = 0;

  
        for (int y = 1900; y < year; y++) {
            totalDays = totalDays + daysInYear(y);
        }

   
        for (int m = 1; m < month; m++) {
            totalDays = totalDays + daysInMonth(m, year);
        }

     
        totalDays = totalDays + (day - 1);
        return totalDays;
    }


    public static int[] dateFromDays(int days) {
        int year = 1900;
        while (days >= daysInYear(year)) {
            days = days - daysInYear(year);
            year++;
        }

        int month = 1;
        while (days >= daysInMonth(month, year)) {
            days = days - daysInMonth(month, year);
            month++;
        }

        int day = days + 1;
        return new int[]{day, month, year};
    }


    public static String dayName(int days) {
        String[] week = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        return week[days % 7];
    }

    
    public static int parseTime(String t) {
        if (t.length() != 5 || t.charAt(2) != ':') {
            return -1;
        }

 
        for (int i = 0; i < 5; i++) {
            if (i == 2) {
                continue; 
            }
            char c = t.charAt(i);
            if (c < '0' || c > '9') {
                return -1;
            }
        }

        int hours = Integer.parseInt(t.substring(0, 2));
        int mins = Integer.parseInt(t.substring(3, 5));

        if (hours > 23 || mins > 59) {
            return -1;
        }

        return (hours * 60) + mins;
    }


    public static String formatTime(int minutes) {
        int hours = minutes / 60;
        int mins = minutes % 60;
        return twoDigits(hours) + ":" + twoDigits(mins);
    }

   
    public static String formatOffset(int offset) {
        if (offset >= 0) {
            return "UTC+" + offset;
        } else {
            return "UTC" + offset;
        }
    }



 
    public static int daysInYear(int year) {
        if (isLeapYear(year)) {
            return 366;
        } else {
            return 365;
        }
    }


    public static String twoDigits(int num) {
        if (num < 10) {
            return "0" + num;
        } else {
            return "" + num;
        }
    }

 
    public static String getMonthName(int month) {
        String[] months = {
            "", "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };
        return months[month];
    }
}
        
   
