package org.example.bai4ss9.service;

import org.example.bai4ss9.entity.MerchantSeller;
import org.example.bai4ss9.model.MerchantRegistrationForm;
import org.example.bai4ss9.repository.MerchantSellerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class MerchantRegistrationService {

    private final MerchantSellerRepository merchantSellerRepository;

    public MerchantRegistrationService(MerchantSellerRepository merchantSellerRepository) {
        this.merchantSellerRepository = merchantSellerRepository;
    }

    @Transactional
    public MerchantSeller register(MerchantRegistrationForm form) {
        MerchantSeller merchantSeller = new MerchantSeller();
        merchantSeller.setFullName(form.getFullName());
        merchantSeller.setEmail(form.getEmail());
        merchantSeller.setPhone(form.getPhone());
        merchantSeller.setPersonalAddress(form.getPersonalAddress());
        merchantSeller.setShopName(form.getShopName());
        merchantSeller.setShopSlug(form.getShopSlug());
        merchantSeller.setBusinessType(form.getBusinessType());
        merchantSeller.setTaxCode(form.getTaxCode());
        merchantSeller.setShopAddress(form.getShopAddress());
        merchantSeller.setDescription(form.getDescription());
        merchantSeller.setCreatedAt(LocalDateTime.now());
        return merchantSellerRepository.save(merchantSeller);
    }
}
