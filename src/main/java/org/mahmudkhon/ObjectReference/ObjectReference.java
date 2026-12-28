package org.mahmudkhon.ObjectReference;

public class ObjectReference {

    public static void main(String[] args) {
        Reservation roomA=new Reservation(1,"A");
        Reservation roomB=roomA;
        roomB.setRoomName("Changed RoomC");

        System.out.println(roomA.getRoomName());
        System.out.println(roomB.getRoomName());


        // simply they are pointing to the same object through reference


    }
}
