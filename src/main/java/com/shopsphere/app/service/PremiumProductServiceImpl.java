package com.shopsphere.app.service;

import org.springframework.stereotype.Service;

@Service("PremiumProductServiceImpl")

public class PremiumProductServiceImpl implements ProductService{
@Override
    public String getwelcome()
    {
        return "Premium Product service running";
    }
}
