package org.example.bai4ss9.model;

import org.example.bai4ss9.validation.StepOneValidation;
import org.example.bai4ss9.validation.StepTwoValidation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class MerchantRegistrationForm {

    @NotBlank(message = "Ho ten khong duoc de trong", groups = StepOneValidation.class)
    @Size(max = 120, message = "Ho ten toi da 120 ky tu", groups = StepOneValidation.class)
    private String fullName;

    @NotBlank(message = "Email khong duoc de trong", groups = StepOneValidation.class)
    @Email(message = "Email khong dung dinh dang", groups = StepOneValidation.class)
    @Size(max = 160, message = "Email toi da 160 ky tu", groups = StepOneValidation.class)
    private String email;

    @NotBlank(message = "So dien thoai khong duoc de trong", groups = StepOneValidation.class)
    @Pattern(regexp = "^(0|\\+84)[0-9]{9,10}$", message = "So dien thoai khong hop le", groups = StepOneValidation.class)
    private String phone;

    @NotBlank(message = "Dia chi ca nhan khong duoc de trong", groups = StepOneValidation.class)
    @Size(max = 255, message = "Dia chi toi da 255 ky tu", groups = StepOneValidation.class)
    private String personalAddress;

    @NotBlank(message = "Ten gian hang khong duoc de trong", groups = StepTwoValidation.class)
    @Size(max = 160, message = "Ten gian hang toi da 160 ky tu", groups = StepTwoValidation.class)
    private String shopName;

    @NotBlank(message = "Slug khong duoc de trong", groups = StepTwoValidation.class)
    @Pattern(regexp = "^[a-z0-9]+(?:-[a-z0-9]+)*$", message = "Slug chi gom chu thuong, so va dau gach noi", groups = StepTwoValidation.class)
    @Size(max = 120, message = "Slug toi da 120 ky tu", groups = StepTwoValidation.class)
    private String shopSlug;

    @NotBlank(message = "Loai hinh kinh doanh khong duoc de trong", groups = StepTwoValidation.class)
    @Size(max = 80, message = "Loai hinh kinh doanh toi da 80 ky tu", groups = StepTwoValidation.class)
    private String businessType;

    @NotBlank(message = "Ma so thue khong duoc de trong", groups = StepTwoValidation.class)
    @Pattern(regexp = "^[0-9]{10,13}$", message = "Ma so thue phai gom 10-13 chu so", groups = StepTwoValidation.class)
    private String taxCode;

    @NotBlank(message = "Dia chi gian hang khong duoc de trong", groups = StepTwoValidation.class)
    @Size(max = 255, message = "Dia chi gian hang toi da 255 ky tu", groups = StepTwoValidation.class)
    private String shopAddress;

    @Size(max = 1000, message = "Mo ta toi da 1000 ky tu", groups = StepTwoValidation.class)
    private String description;

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPersonalAddress() {
        return personalAddress;
    }

    public void setPersonalAddress(String personalAddress) {
        this.personalAddress = personalAddress;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getShopSlug() {
        return shopSlug;
    }

    public void setShopSlug(String shopSlug) {
        this.shopSlug = shopSlug;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    public String getShopAddress() {
        return shopAddress;
    }

    public void setShopAddress(String shopAddress) {
        this.shopAddress = shopAddress;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
