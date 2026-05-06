package com.re.bai4.controller;

import com.re.bai4.dto.SellerRegistrationDto;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/seller")
@SessionAttributes("sellerForm")
public class SellerRegistrationController {

    @ModelAttribute("sellerForm")
    public SellerRegistrationDto initForm(){
        return new SellerRegistrationDto();
    }

    @GetMapping("/step1")
    public String showStep1(){
        return "seller/step1";
    }

    @PostMapping("/step1")
    public String processStep1(@ModelAttribute("sellerForm") SellerRegistrationDto form) {
        return "redirect:/seller/step2";
    }

    @GetMapping("/step2")
    public String showStep2(){
        return "seller/step2";
    }

    @PostMapping("/step2")
    public String processStep2(@ModelAttribute("sellerForm") SellerRegistrationDto form) {
        return "redirect:/seller/step3";
    }

    @GetMapping("/step3")
    public String showStep3() {
        return "seller/step3";
    }
    @PostMapping("/step3")
    public String processStep3(
            @ModelAttribute("sellerForm") SellerRegistrationDto form,
            SessionStatus sessionStatus) {

        System.out.println("Đã lưu");
        System.out.println(form);

        sessionStatus.setComplete();
        return "redirect:/seller/success";
    }

    @GetMapping("/success")
    public String showSuccess() {
        return "seller/success";
    }
}
