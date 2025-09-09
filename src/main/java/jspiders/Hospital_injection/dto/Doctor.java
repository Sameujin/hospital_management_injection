package jspiders.Hospital_injection.dto;

import java.util.List;
import lombok.Data;

@Data
public class Doctor {
    private int id;
    private String name;
    private String email;
    private String contact;

    // New field
    private List<String> qualifications;
}
