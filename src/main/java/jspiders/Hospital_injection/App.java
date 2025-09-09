package jspiders.Hospital_injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import jspiders.Hospital_injection.dto.Hospital;

public class App {
    public static void main(String[] args) {
      
        ApplicationContext context = new ClassPathXmlApplicationContext("META-INF/beans.xml");
        
   
        Hospital hospital = context.getBean("hospital1", Hospital.class);
        System.out.println(hospital);

    }
}
