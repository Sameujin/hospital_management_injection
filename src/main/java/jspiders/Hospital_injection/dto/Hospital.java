package jspiders.Hospital_injection.dto;

import lombok.Data;

@Data
public class Hospital {
    private int id;
    private String name;
    private String address;

    private Doctor doctor;  // 👈 must exist with proper getter/setter
}
