package com.placementadda.day01;
public class BatchSchedulePrinter {
    public static void main(String[] args){
        String[] days = {"Monday", "Tuesday", "Wednesday","Thursday", "Friday", "Saturday"};
        System.out.printf("%-12s | %-20s | %-20s | %-8s%n","DAY", "SESSION (2 HRS)", "GUIDED LAB (2 HRS)", "TICKET");
        System.out.println("---------------------------------------------------------------");
        for (String d : days)
            System.out.printf("%-12s | %-20s | %-20s | %-8s%n",d, "Java Session", "Java Lab", "CORE-01");
            }
        }

