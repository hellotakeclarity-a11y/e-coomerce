package com.shopsphere.app.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class ProductServiceImpl implements  ProductService{

@Override
     public String getwelcome()
     {
         return "\"Product service running (default)";
     }
}
