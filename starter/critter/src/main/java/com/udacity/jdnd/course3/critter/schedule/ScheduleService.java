package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.pet.PetRepository;
import com.udacity.jdnd.course3.critter.user.Customer;
import com.udacity.jdnd.course3.critter.user.CustomerRepository;
import com.udacity.jdnd.course3.critter.user.Employee;
import com.udacity.jdnd.course3.critter.user.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private CustomerRepository customerRepository;

    public Schedule createSchedule(ScheduleDTO scheduleDTO) {

        Schedule schedule = new Schedule();

        schedule.setDate(scheduleDTO.getDate());
        schedule.setActivities(scheduleDTO.getActivities());

        List<Employee> employees = employeeRepository.findAllById(
                scheduleDTO.getEmployeeIds()
        );

        List<Pet> pets = petRepository.findAllById(
                scheduleDTO.getPetIds()
        );

        schedule.setEmployees(employees);
        schedule.setPets(pets);

        return scheduleRepository.save(schedule);
    }

    public List<Schedule> getAllSchedules() {

        return scheduleRepository.findAll();
    }

    public List<Schedule> getScheduleForPet(long petId) {

        Pet pet = petRepository.findById(petId).orElse(null);

        return scheduleRepository.findAll()
                .stream()
                .filter(schedule -> schedule.getPets().contains(pet))
                .collect(Collectors.toList());
    }

    public List<Schedule> getScheduleForEmployee(long employeeId) {

        Employee employee = employeeRepository.findById(employeeId).orElse(null);

        return scheduleRepository.findAll()
                .stream()
                .filter(schedule -> schedule.getEmployees().contains(employee))
                .collect(Collectors.toList());
    }

    public List<Schedule> getScheduleForCustomer(long customerId) {

        Customer customer = customerRepository.findById(customerId).orElse(null);

        return scheduleRepository.findAll()
                .stream()
                .filter(schedule ->
                        schedule.getPets()
                                .stream()
                                .anyMatch(pet ->
                                        pet.getCustomer() != null &&
                                                pet.getCustomer().getId() == customer.getId()
                                )
                )
                .collect(Collectors.toList());
    }
}