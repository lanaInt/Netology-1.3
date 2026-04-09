package org.example;

public class CustomsService {
    public static int daysPerYear (int year) {
        int qtyDays;
        if (year % 400 == 0) {
            qtyDays = 366;
        } else if (year % 100 == 0) {
            qtyDays = 365;
        } else if (year % 4 == 0) {
            qtyDays = 366;
        } else {
            qtyDays = 365;
        }
        return qtyDays;
    }
    public static int calculateCustoms(int price, int weight) {
        int dutyAmount ;

        dutyAmount = price /100 + (weight * 100);
        return dutyAmount;
    }

}
