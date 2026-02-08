package com.example.phoneshop.service;

import com.example.phoneshop.entity.Brand;

import java.util.List;

public interface BrandService {
    Brand create(Brand brand);
    Brand getById(Integer id);
    List<Brand> findAll();
    Brand update(Integer id, Brand brandUpate);
}
