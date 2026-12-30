package org.mahmudkhon.CampusReservationSystem;

import java.util.Objects;

public class Reservation {
    String id;
    String studentName;
    String roomNumber;

    public Reservation(String id, String studentName, String roomNumber) {
        this.id = id;
        this.studentName = studentName;
        this.roomNumber = roomNumber;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Reservation that = (Reservation) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id='" + id + '\'' +
                ", studentName='" + studentName + '\'' +
                ", roomNumber='" + roomNumber + '\'' +
                '}';
    }
}
