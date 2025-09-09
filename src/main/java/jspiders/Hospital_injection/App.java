package jspiders.Hospital_injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import jspiders.Hospital_injection.dto.Hospital;

public class App {
    public static void main(String[] args) {
        // Load the Spring container using XML
        ApplicationContext context = new ClassPathXmlApplicationContext("META-INF/beans.xml");
        
        // Get the hospital bean
        Hospital hospital = context.getBean("hospital1", Hospital.class);
        System.out.println(hospital);

    }
}
