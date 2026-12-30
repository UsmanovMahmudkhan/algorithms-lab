package org.mahmudkhon.CampusReservationSystem;

public class Campus {
    public static void main(String[] args) {

        Reservation r1 = new Reservation("R001", "Alex", "301");
        Reservation r2 = new Reservation("R001", "John", "402");

        System.out.println(r1 == r2);

        System.out.println(r1.equals(r2));

        System.out.println(r1.hashCode());
        //System.out.println(r2.hashCode());

        ReservationService service=new ReservationService();
        service.addReservation(r1);
        service.addReservation(r2);

        System.out.println(service.all.size());

        System.out.println(service.findByKey("R001"));

        System.out.println(service.cancelReservation("R001"));

        System.out.println(service.all.size());
    }
}
