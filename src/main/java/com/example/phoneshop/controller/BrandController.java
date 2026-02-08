package com.example.phoneshop.controller;


import com.example.phoneshop.dto.BrandDTO;
import com.example.phoneshop.entity.Brand;
import com.example.phoneshop.service.BrandService;
import com.example.phoneshop.util.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.rmi.MarshalledObject;

@RestController
@RequestMapping("brands")
public class BrandController {

    @Autowired
    private BrandService brandService ;

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<?>  create(@RequestBody BrandDTO brandDTO){
        Brand brand = Mapper.toBrand(brandDTO);
        brand= brandService.create(brand);
        return ResponseEntity.ok(Mapper.toBrandDTO(brand));
    }


    @GetMapping("{id}")
    public ResponseEntity<?> getOneBrand(@PathVariable("id") Integer brandId){
        Brand brand = brandService.getById(brandId);
        return ResponseEntity.ok(Mapper.toBrandDTO(brand));
    }

    @GetMapping
    public ResponseEntity<?> findAll(){
        return ResponseEntity.ok(brandService.findAll().stream().map(Mapper::toBrandDTO).toList());
    }

    @PutMapping("{id}")
    public ResponseEntity<?> update(@PathVariable("id") Integer brandId, @RequestBody BrandDTO brandDTO){
        Brand brand = Mapper.toBrand(brandDTO);
        Brand updatedBrand = brandService.update(brandId,brand);
        return ResponseEntity.ok(Mapper.toBrandDTO(updatedBrand));
    }
}
