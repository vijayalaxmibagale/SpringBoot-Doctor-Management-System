package com.nit.runner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.entity.Doctor;
import com.nit.service.DoctorService;

@Component
public class DoctorRunner implements CommandLineRunner {

    @Autowired
    private DoctorService service;

    @Override
    public void run(String... args) throws Exception {

        while (true) {

            IO.println("\n===== DOCTOR MANAGEMENT SYSTEM =====");
            IO.println("0. Add Multiple Doctors");
            IO.println("1. Find Doctors By Name Like '%Raj%'");
            IO.println("2. Find Doctors By Specialization IN");
            IO.println("3. Find Doctors By Name Starting With");
            IO.println("4. Find Doctors By Name Ending With");
            IO.println("5. Find Doctors By City IN");
            IO.println("6. Find Hospitals By Name Like");
            IO.println("7. Find Doctors By Email Domain");
            IO.println("8. Find Specialization Starting With");
            IO.println("9. Update Doctor");
            IO.println("10. Verify Audit Fields");
            IO.println("11. Exit");

            int choice = Integer.parseInt(IO.readln("Enter Choice : "));

            switch (choice) {
            
            case 0 -> {

                int count = Integer.parseInt(IO.readln("How Many Doctors To Add ? : "));

                List<Doctor> doctors = new ArrayList<>();

                for (int i = 1; i <= count; i++) {

                    IO.println("\nEnter Details Of Doctor " + i);

                    Doctor doctor = new Doctor();

                    doctor.setDoctorName(IO.readln("Enter Doctor Name : "));

                    doctor.setSpecialization(IO.readln("Enter Specialization : "));

                    doctor.setHospitalName(IO.readln("Enter Hospital Name : "));

                    doctor.setCity(IO.readln("Enter City : "));

                    doctor.setConsultationFee(Double.parseDouble(IO.readln("Enter Consultation Fee : ")));

                    doctor.setExperience(Integer.parseInt(IO.readln("Enter Experience : ")));

                    doctor.setEmail(IO.readln("Enter Email : "));

                    doctors.add(doctor);
                }

                service.addDoctors(doctors);
            }

            case 1 -> {

                String pattern = IO.readln("Enter Pattern (%Raj%) : ");

                service.getDoctorsByNameLike(pattern).forEach(IO::println);
            }

            case 2 -> {

                String sp1 = IO.readln("Enter Specialization 1 : ");
                String sp2 = IO.readln("Enter Specialization 2 : ");

                service.getDoctorsBySpecializations(
                Arrays.asList(sp1, sp2)).forEach(IO::println);
            }

            case 3 -> {

                String prefix = IO.readln("Enter Name Prefix (Dr. A) : ");

                service.getDoctorsByNameStartingWith(prefix).forEach(IO::println);
            }

            case 4 -> {

                String suffix = IO.readln("Enter Name Suffix (Kumar) : ");

                service.getDoctorsByNameEndingWith(suffix).forEach(IO::println);
            }

            case 5 -> {

                String city1 = IO.readln("Enter City 1 : ");

                String city2 = IO.readln("Enter City 2 : ");

                service.getDoctorsByCities(
                Arrays.asList(city1, city2)).forEach(IO::println);
            }

            case 6 -> {

                String pattern = IO.readln("Enter Hospital Pattern (%Care%) : ");

                service.getDoctorsByHospitalLike(pattern).forEach(IO::println);
            }

            case 7 -> {

                String domain = IO.readln("Enter Email Domain (@hospital.com) : ");

                service.getDoctorsByEmailDomain(domain).forEach(IO::println);
            }

            case 8 -> {

                String prefix = IO.readln("Enter Specialization Prefix (Ortho) : ");

                service.getDoctorsBySpecializationStartingWith(prefix).forEach(IO::println);
            }

            case 9 -> {

                Long doctorId = Long.parseLong(IO.readln("Enter Doctor Id : "));

                String newCity = IO.readln("Enter New City : ");

                service.updateDoctorCity(doctorId, newCity);

                IO.println("Doctor Updated Successfully");
                IO.println("Check Version Column Incremented");
            }

            case 10 -> {

                Long doctorId = Long.parseLong(IO.readln("Enter Doctor Id : "));

                service.getDoctorById(doctorId).ifPresent(IO::println);

                IO.println("Verify:");
                IO.println("createdAt remains same");
                IO.println("updatedAt changed");
            }

            case 11 -> {

                IO.println("Thank You...");
                System.exit(0);
            }

            default -> IO.println("Invalid Choice!");
            }
        }
    }
}