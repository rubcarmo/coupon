package br.com.github.coupon;

import br.com.github.coupon.controller.CouponController;
import br.com.github.coupon.repository.CouponRepository;
import br.com.github.coupon.request.CouponRequest;
import br.com.github.coupon.response.CouponResponse;
import br.com.github.coupon.service.CouponService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CouponController.class)
class CouponControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CouponService service;

    @MockBean
    private CouponRepository repositoty;

    @Autowired
    private ObjectMapper objectMapper;

    private CouponResponse couponResponse;
    private CouponRequest couponRequest;

    @BeforeEach
    void setUp() {
        couponResponse = new CouponResponse();

        couponRequest = new CouponRequest();
        couponRequest.setCode("PROMO2");
        couponRequest.setDescription("XPTOXPTO");
        couponRequest.setPublished(true);
        couponRequest.setDiscountValue(BigDecimal.valueOf(10.0));
        couponRequest.setExpirationDate(LocalDate.parse("2026-05-08"));
    }

    @Test
    @DisplayName("GET /coupons - Deve retornar lista de cupons envolta em CouponData")
    void getCoupons_Sucesso() throws Exception {
        when(service.getCoupons()).thenReturn(List.of(couponResponse));

        mockMvc.perform(get("/coupons"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[0]").exists());
    }

    @Test
    @DisplayName("POST /coupon/insert/ - Deve inserir e retornar status 200")
    void insertCoupon_Sucesso() throws Exception {
        when(service.insertCoupon(any(CouponRequest.class))).thenReturn(List.of(couponResponse));

        mockMvc.perform(post("/coupon/insert/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(couponRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    @DisplayName("DELETE /coupon/delete/{id} - Deve remover e retornar mensagem de sucesso")
    void deleteCoupon_Sucesso() throws Exception {
        doNothing().when(service).deleteCoupon(UUID.randomUUID());

        //UUID idDoBanco = this.repositoty.findAll().get(0).getId();

        mockMvc.perform(delete("/coupon/delete/{id}", UUID.randomUUID()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Cupom removido com sucesso!"));
    }

    @Test
    @DisplayName("POST /coupon/insert/ - Deve falhar se o corpo da requisição for inválido")
    void insertCoupon_FalhaValidacao() throws Exception {
        // Simulando corpo vazio para disparar o @Valid
        mockMvc.perform(post("/coupon/insert/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }
}
