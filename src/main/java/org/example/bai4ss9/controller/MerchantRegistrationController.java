package org.example.bai4ss9.controller;

import org.example.bai4ss9.entity.MerchantSeller;
import org.example.bai4ss9.model.MerchantRegistrationForm;
import org.example.bai4ss9.service.MerchantRegistrationService;
import org.example.bai4ss9.validation.StepOneValidation;
import org.example.bai4ss9.validation.StepTwoValidation;
import jakarta.validation.groups.Default;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/merchant-registration")
@SessionAttributes("merchantRegistration")
public class MerchantRegistrationController {

    private final MerchantRegistrationService merchantRegistrationService;

    public MerchantRegistrationController(MerchantRegistrationService merchantRegistrationService) {
        this.merchantRegistrationService = merchantRegistrationService;
    }

    @ModelAttribute("merchantRegistration")
    public MerchantRegistrationForm merchantRegistration() {
        return new MerchantRegistrationForm();
    }

    @GetMapping({"", "/"})
    public String root() {
        return "redirect:/merchant-registration/step-1";
    }

    @GetMapping("/step-1")
    public String showStepOne() {
        return "merchant-registration/step-1";
    }

    @PostMapping("/step-1")
    public String submitStepOne(
            @Validated({StepOneValidation.class, Default.class})
            @ModelAttribute("merchantRegistration") MerchantRegistrationForm merchantRegistration,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "merchant-registration/step-1";
        }
        return "redirect:/merchant-registration/step-2";
    }

    @GetMapping("/step-2")
    public String showStepTwo(@ModelAttribute("merchantRegistration") MerchantRegistrationForm merchantRegistration) {
        if (!isStepOneComplete(merchantRegistration)) {
            return "redirect:/merchant-registration/step-1";
        }
        return "merchant-registration/step-2";
    }

    @PostMapping("/step-2")
    public String submitStepTwo(
            @Validated({StepTwoValidation.class, Default.class})
            @ModelAttribute("merchantRegistration") MerchantRegistrationForm merchantRegistration,
            BindingResult bindingResult) {
        if (!isStepOneComplete(merchantRegistration)) {
            return "redirect:/merchant-registration/step-1";
        }
        if (bindingResult.hasErrors()) {
            return "merchant-registration/step-2";
        }
        return "redirect:/merchant-registration/step-3";
    }

    @GetMapping("/step-3")
    public String showStepThree(@ModelAttribute("merchantRegistration") MerchantRegistrationForm merchantRegistration,
                                Model model) {
        if (!isReadyForConfirmation(merchantRegistration)) {
            return "redirect:/merchant-registration/step-1";
        }
        model.addAttribute("preview", merchantRegistration);
        return "merchant-registration/step-3";
    }

    @PostMapping("/complete")
    public String completeRegistration(@ModelAttribute("merchantRegistration") MerchantRegistrationForm merchantRegistration,
                                       SessionStatus sessionStatus,
                                       RedirectAttributes redirectAttributes) {
        if (!isReadyForConfirmation(merchantRegistration)) {
            return "redirect:/merchant-registration/step-1";
        }

        MerchantSeller savedMerchant = merchantRegistrationService.register(merchantRegistration);

        // Clear temporary wizard data after the final DB write to avoid stale session memory.
        sessionStatus.setComplete();

        redirectAttributes.addFlashAttribute("merchantId", savedMerchant.getId());
        redirectAttributes.addFlashAttribute("shopName", savedMerchant.getShopName());
        return "redirect:/merchant-registration/success";
    }

    @GetMapping("/success")
    public String success() {
        return "merchant-registration/success";
    }

    private boolean isStepOneComplete(MerchantRegistrationForm merchantRegistration) {
        return StringUtils.hasText(merchantRegistration.getFullName())
                && StringUtils.hasText(merchantRegistration.getEmail())
                && StringUtils.hasText(merchantRegistration.getPhone())
                && StringUtils.hasText(merchantRegistration.getPersonalAddress());
    }

    private boolean isStepTwoComplete(MerchantRegistrationForm merchantRegistration) {
        return StringUtils.hasText(merchantRegistration.getShopName())
                && StringUtils.hasText(merchantRegistration.getShopSlug())
                && StringUtils.hasText(merchantRegistration.getBusinessType())
                && StringUtils.hasText(merchantRegistration.getTaxCode())
                && StringUtils.hasText(merchantRegistration.getShopAddress());
    }

    private boolean isReadyForConfirmation(MerchantRegistrationForm merchantRegistration) {
        return isStepOneComplete(merchantRegistration) && isStepTwoComplete(merchantRegistration);
    }
}
