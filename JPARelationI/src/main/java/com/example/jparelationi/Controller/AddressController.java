package com.example.jparelationi.Controller;

import com.example.jparelationi.Api.Api;
import com.example.jparelationi.DTO.AddressDTO;
import com.example.jparelationi.Service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/address")
@RequiredArgsConstructor
public class AddressController {
    private final AddressService addressService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllAddress(){
        return ResponseEntity.status(200).body(addressService.getAllAddress());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addAddress(@RequestBody @Valid AddressDTO addressDTO){
        addressService.addAddress(addressDTO);
        return ResponseEntity.status(200).body(new Api("done"));
    }
    @PutMapping("/up")
    public ResponseEntity<?> upAddress(@RequestBody @Valid AddressDTO addressDTO){
        addressService.upAddress(addressDTO);
        return ResponseEntity.status(200).body(new Api("done"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAddress(@PathVariable Integer id){
        addressService.deleteAddress(id);
        return ResponseEntity.status(200).body(new Api("deleted"));
    }
}
