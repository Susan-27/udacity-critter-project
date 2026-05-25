package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.user.Customer;
import com.udacity.jdnd.course3.critter.user.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/pet")
public class PetController {
    @Autowired
    private PetService petService;

    @Autowired
    private UserService userService;

    @PostMapping
    public PetDTO savePet(@RequestBody PetDTO petDTO) {
        Customer customer= userService.getCustomer(petDTO.getOwnerId());
        Pet pet=convertDTOToPet(petDTO);
        pet.setCustomer(customer);

        return convertPetToDTO(petService.savePet(pet));
    }

    @GetMapping("/{petId}")
    public PetDTO getPet(@PathVariable long petId) {
        return convertPetToDTO(petService.getPet(petId));
    }

    @GetMapping
    public List<PetDTO> getPets(){

       List<Pet>pets=petService.getPets();
       List<PetDTO>petDTOS=pets.stream().map(pet -> convertPetToDTO(pet)).collect(Collectors.toList());

       return petDTOS;
    }

    @GetMapping("/owner/{ownerId}")
    public List<PetDTO> getPetsByOwner(@PathVariable long ownerId) {

      List<Pet>pets=petService.getPetsByOwner(ownerId);
      List<PetDTO>petDTOS=pets.stream().map(pet -> convertPetToDTO(pet)).collect(Collectors.toList());
      return petDTOS;
    }

    private PetDTO convertPetToDTO(Pet pet){
        PetDTO petDTO=new PetDTO();
        BeanUtils.copyProperties(pet,petDTO);

        petDTO.setOwnerId(pet.getCustomer().getId());
        return petDTO;
    }

    public Pet convertDTOToPet(PetDTO petDTO){
        Pet pet=new Pet();
        BeanUtils.copyProperties(petDTO,pet);
        return pet;
    }
}
