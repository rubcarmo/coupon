package br.com.github.coupon.controller;

import br.com.github.coupon.data.CouponData;
import br.com.github.coupon.data.SingleCouponData;
import br.com.github.coupon.request.CouponRequest;
import br.com.github.coupon.service.CouponService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
public class CouponController {

    @Autowired
    private CouponService service;

    @GetMapping(value = "/coupons", produces = {"application/json"})
    public ResponseEntity<CouponData> getCoupons(){
        return ResponseEntity.status(HttpStatus.OK).body(CouponData.builder().data(this.service.getCoupons()).build());
    }


    @GetMapping(value = "/coupon/{id}", produces = {"application/json"})
    public ResponseEntity<SingleCouponData> getCoupon(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(SingleCouponData.builder().data(this.service.getCoupon(id)).build());
    }

    @PostMapping(value = "/coupon/insert/", produces = {"application/json"})
    public ResponseEntity<CouponData> insertCoupon(@Valid @RequestBody CouponRequest CouponRequest){
        return ResponseEntity.status(HttpStatus.OK).body(CouponData.builder().data(this.service.insertCoupon(CouponRequest)).build());
    }

    @DeleteMapping(value = "/coupon/delete/{id}", produces = {"application/json"})
    public ResponseEntity<Map<String, String>> deleteCoupon(@PathVariable UUID id){
        this.service.deleteCoupon(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Cupom removido com sucesso!");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
