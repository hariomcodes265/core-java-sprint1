package com.placementadda.day01;

public class FeeReceiptFormatter {
    public static void main(String[]args){
        System.out.println("======== PLACEMENT ADDA =========");
        String coursename="Java+Full Stack";
        int basefee =90_000;
        int discount=5000;
        int total=basefee-discount;
        double gst=(double)total*18/100;
        double totalpay=total+gst;
        System.out.println("==========  FEE RECEIPT  ========");
        System.out.println("==================================");
        System.out.printf("%-15s : %,10.2f%n", "Base Fee",(double) basefee);
        System.out.printf("%-15s : %,10.2f%n", "Discount",(double) discount);
        System.out.printf("%-15s : %,10.2f%n", "GST (18%)", gst);
        System.out.println("==================================");
        System.out.printf("%-15s : %,10.2f%n", "TotalPay", totalpay);
        double drift =0.1+0.2;
        System.out.println("==================================");
        System.out.println("Drift="+drift);


    }
}
