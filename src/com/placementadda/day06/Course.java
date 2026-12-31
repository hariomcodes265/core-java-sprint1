package com.placementadda.day06;

public class Course {

    private String code;
    private String title;
    private int batchSize;

    private Classroom room;

    public Course(String code, String title, int batchSize) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
    }

    public String getTitle() {
        return title;
    }

    public void assignRoom(Classroom room) {

        if (batchSize > room.capacity()) {
            throw new IllegalArgumentException("Room too small!");
        }

        this.room = room;

        System.out.println("Room: " + room.roomNo()
                + " -> ASSIGNED");
    }
}