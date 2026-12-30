package org.mahmudkhon.CampusReservationSystem;

import java.util.HashMap;
import java.util.Map;

public class ReservationService {

    Map<String,Reservation> all=new HashMap<>();

    public void addReservation(Reservation reservation){
        if(all.containsKey(reservation.id)){
            throw new ReservationException("Student is already registered");
        }
        all.put(reservation.getId(),reservation);
    }

    public Reservation findByKey(String key){
        if(!all.containsKey(key)){
            throw new ReservationException("Student not found");
        }
        return all.get(key);
    }

    public boolean cancelReservation(String id){
        if(!all.containsKey(id)){
            throw new ReservationException("Student not found");
        }
        return all.remove(id,all.get(id));
    }


}
