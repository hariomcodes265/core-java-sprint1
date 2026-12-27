package com.placementadda.day01;

public class StudentProfileCLI {
    public static void main(String[] args) {
        byte batchno = 1;
        short gradyear = 2028;
        int rollid = 82222;
        long mobile = 6264420716L;
        float cgpa = 7.0f;
        double targetsalarylpa = 5.0;
        char section = 'A';
        boolean active = true;
        var fullname = "Hariom kushwaha";
        System.out.println("====================================");
        System.out.println("Name=" + fullname);
        System.out.println("Batch no.=" + batchno);
        System.out.println("Gradyear=" + gradyear);
        System.out.println("rollId=" + rollid);
        System.out.println("Mobile=" + mobile);
        System.out.println("cgpa=" + cgpa);
        System.out.println("TargetSalary=" +targetsalarylpa);
        System.out.println("Section=" + section);
        System.out.println("Active=" + active);
        System.out.println("========= DATA TYPES==============");
        System.out.println("BYTE=" + Byte.BYTES);
        System.out.println("SHORT=" + Short.BYTES);
        System.out.println("Int=" + Integer.BYTES);
        System.out.println("Long=" + Long.BYTES);
    }
}
