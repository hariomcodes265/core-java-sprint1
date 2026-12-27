package com.placementadda.day02;
public class RolePermissionCLI {

    static final int READ = 1;
    static final int WRITE = 2;
    static final int DELETE = 4;
    static final int ADMIN = 8;
    static boolean hasFlag(int mask, int flag) {
        return (mask & flag) != 0;
    }
    static int grantFlag(int mask, int flag) {
        return mask | flag;
    }
    static int revokeFlag(int mask, int flag) {
        return mask & ~flag;
    }
    static int toggleFlag(int mask, int flag) {
        return mask ^ flag;
    }
    static String toBinary(int mask) {
        return String.format(
                        "%4s",
                        Integer.toBinaryString(mask))
                .replace(' ', '0');
    }

    public static void main(String[] args) {

        int guest = READ;

        int editor = READ | WRITE;

        int manager = READ | WRITE | DELETE;

        int admin = READ | WRITE | DELETE | ADMIN;

        System.out.println("ROLE PERMISSION TABLE");

        System.out.println("Role       Mask   Binary");

        System.out.println(
                "Guest      " + guest + "      " + toBinary(guest));

        System.out.println(
                "Editor     " + editor + "      " + toBinary(editor));

        System.out.println(
                "Manager    " + manager + "      " + toBinary(manager));

        System.out.println(
                "Admin      " + admin + "     " + toBinary(admin));

        System.out.println("\n===== PERMISSION TEST =====");

        System.out.println(
                "Editor can READ: "
                        + hasFlag(editor, READ));

        System.out.println(
                "Editor can DELETE: "
                        + hasFlag(editor, DELETE));

        int updated = grantFlag(editor, DELETE);

        System.out.println(
                "After Grant DELETE: " + toBinary(updated));

        updated = revokeFlag(updated, WRITE);

        System.out.println(
                "After Revoke WRITE: " + toBinary(updated));

        updated = toggleFlag(updated, ADMIN);

        System.out.println(
                "After Toggle ADMIN: " + toBinary(updated));
    }
}