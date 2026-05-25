package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.user.Customer;
import com.udacity.jdnd.course3.critter.user.CustomerDTO;
import com.udacity.jdnd.course3.critter.user.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PetService {
    @Autowired
    PetRepository petRepository;

    @Autowired
     private CustomerRepository customerRepository;

    public Pet savePet(Pet pet){
        Pet persistedPet=petRepository.save(pet);

        Customer customer = persistedPet.getCustomer();
        customer.addPet(persistedPet);
        customerRepository.save(customer);
        return persistedPet;
    }
    public Pet getPet(long id){
        return petRepository.getOne(id);
    }
    public List<Pet>getPets(){
        return petRepository.findAll();
    }
    public List<Pet> getPetsByOwner(Long ownerId){
        return petRepository.findAllByCustomerId(ownerId);
    }
    public List<Pet>getPetsByIds(List<Long>petIds){
        return petRepository.findAllById(petIds);
    }

}
