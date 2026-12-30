package org.mahmudkhon.CampusReservationSystem;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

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
       // service.addReservation(r2);

        System.out.println(service.all.size());

        System.out.println(service.findByKey("R001"));

        System.out.println(service.cancelReservation("R001"));

        System.out.println(service.all.size());

        Set<Integer> set=new HashSet<>();

        set.add(1);
        set.add(1);
        set.add(1);
        System.out.println(set);
        int[] arr={1,1,1,2,2,3,3,4};

        System.out.println(arr.length);

        System.out.println(set.size());

        for(int i=0;i< arr.length;i++){
            set.add(arr[i]);
        }

        System.out.println(set);

    }
}
