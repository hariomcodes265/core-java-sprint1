package com.placementadda.day05;

public class LeadTeacher extends Teacher {

    private int teamSize;

    public LeadTeacher(String name, String email,
                       double basePay, int teamSize) {

        super(name, email, "L-101", basePay);

        this.teamSize = teamSize;
    }

    @Override
    public String getRole() {
        return "Lead Teacher";
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + (teamSize * 4000);
    }

    @Override
    public void conductSession() {
        super.introduce();

        System.out.println("Mentoring " + teamSize + " trainers");
    }
}