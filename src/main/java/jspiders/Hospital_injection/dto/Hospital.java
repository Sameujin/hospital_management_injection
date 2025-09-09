package jspiders.Hospital_injection.dto;

import lombok.Data;
import java.util.List;

@Data
public class Hospital {
    private int id;
    private String name;
    private String address;

    private List<Doctor> doctors;  // many doctors
}
