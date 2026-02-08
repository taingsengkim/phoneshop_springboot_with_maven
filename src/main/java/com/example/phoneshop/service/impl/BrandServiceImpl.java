package com.example.phoneshop.service.impl;

import com.example.phoneshop.entity.Brand;
import com.example.phoneshop.exception.ApiException;
import com.example.phoneshop.exception.ResourceNotFoundException;
import com.example.phoneshop.repository.BrandRepository;
import com.example.phoneshop.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;
import java.util.Optional;

@Service
public class BrandServiceImpl implements BrandService {

    @Autowired
    private BrandRepository brandRepository;

    @Override
    public Brand create(Brand brand) {
        return brandRepository.save(brand);
    }

    @Override
    public Brand getById(Integer id) {
        Optional<Brand> brandOptional = brandRepository.findById(id);
//        if(brandOptional.isPresent()) {
//            return brandOptional.get();
//        }
//            throw new HttpClientErrorException(HttpStatus.NOT_FOUND,"Brand Not Found With This ID!");

//        return brandRepository.findById(id)
//                .orElseThrow(()->  new ApiException("Brand Not Found With This ID!") );

        return brandRepository.findById(id)
                .orElseThrow(()->  new ResourceNotFoundException("Brand",id));
    }

    @Override
    public List<Brand> findAll() {
        return brandRepository.findAll();
    }

    @Override
    public Brand update(Integer id, Brand brandUpate) {
        Brand b = getById(id);
        b.setName(brandUpate.getName());
        return brandRepository.save(b);
    }

}
