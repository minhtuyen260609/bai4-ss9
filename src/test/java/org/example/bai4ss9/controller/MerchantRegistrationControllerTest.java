package org.example.bai4ss9.controller;

import org.example.bai4ss9.repository.MerchantSellerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MerchantRegistrationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MerchantSellerRepository merchantSellerRepository;

    @BeforeEach
    void setUp() {
        merchantSellerRepository.deleteAll();
    }

    @Test
    void completeWizardShouldPersistDataAndClearSession() throws Exception {
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/merchant-registration/step-1")
                        .session(session)
                        .param("fullName", "Nguyen Van A")
                        .param("email", "seller@example.com")
                        .param("phone", "0987654321")
                        .param("personalAddress", "Ha Noi"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/merchant-registration/step-2"));

        mockMvc.perform(post("/merchant-registration/step-2")
                        .session(session)
                        .param("shopName", "A Shop")
                        .param("shopSlug", "a-shop")
                        .param("businessType", "Thoi trang")
                        .param("taxCode", "0101234567")
                        .param("shopAddress", "Kho Ha Noi")
                        .param("description", "Mo ta"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/merchant-registration/step-3"));

        mockMvc.perform(post("/merchant-registration/complete").session(session))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/merchant-registration/success"));

        assertThat(merchantSellerRepository.count()).isEqualTo(1);
        assertThat(session.getAttribute("merchantRegistration")).isNull();
    }
}
