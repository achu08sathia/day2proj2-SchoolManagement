package com.day2proj2;

import com.day2proj2.models.AdminStaff;
import com.day2proj2.models.Intern;
import com.day2proj2.models.Principal;
import com.day2proj2.models.Teacher;
import com.day2proj2.services.StaffService;

public class App {

    public static void main(String[] args) {

        StaffService service = new StaffService();

        
        System.out.println("\n====== ADDING STAFF ======\n");
        service.addStaff(new Principal(1, "Dr. Ramesh",   "Science", 80000, 10000, 20000));
        service.addStaff(new Teacher  (2, "Meena",        "Maths",   50000, 5000));
        service.addStaff(new Teacher  (3, "Karthik",      "English", 48000, 4000));
        service.addStaff(new AdminStaff(4, "Suresh",                 35000, 10, 200));
        service.addStaff(new Intern   (5, "Priya",                   8000));

        
        service.displayAllStaff();

        
        System.out.println("\n====== SALARY SUMMARY ======\n");
        service.calculateTotalPayout();
    }
}