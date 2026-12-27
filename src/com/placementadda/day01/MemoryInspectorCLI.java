package com.placementadda.day01;
public class MemoryInspectorCLI {
    public static void main(String[]args){
        Runtime runtime = Runtime.getRuntime();
        long total = runtime.totalMemory();
        long free = runtime.freeMemory();
        System.out.println("Total memory=" +total/(1024*1024)+ " MB");
        System.out.println("Free memory=" +free/(1024*1024)+ " MB");
        System.out.println(Integer.toBinaryString(126));
        System.out.println(Integer.toBinaryString(130));
    }
}
