package br.com.github.coupon.service.impl;

import br.com.github.coupon.exception.BusinessException;
import br.com.github.coupon.mapper.CouponMapper;
import br.com.github.coupon.model.Coupon;
import br.com.github.coupon.repository.CouponRepository;
import br.com.github.coupon.request.CouponRequest;
import br.com.github.coupon.response.CouponResponse;
import br.com.github.coupon.service.CouponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
public class CouponServiceImpl implements CouponService {

    @Autowired
    private CouponRepository repository;

    @Autowired
    private CouponMapper mapper;

    @Override
    public List<CouponResponse> getCoupons() {
        List<CouponResponse> listReturn = new ArrayList<>();

        List<Coupon> coupons = this.repository.findAll();
        listReturn = this.mapper.toCouponResponse(coupons);
        return listReturn;
    }

    public CouponResponse getCoupon(UUID id) {
        Coupon coupon = this.repository.findById(id)
                .orElseThrow(() -> new BusinessException("Cupom não encontrado com o ID: " + id));

        return this.mapper.toSingleCouponResponse(coupon);
    }


    public List<CouponResponse> getCouponById(UUID id) {
        List<CouponResponse> listReturn = new ArrayList<>();

        List<Coupon> coupons = this.repository.findAllById(Collections.<UUID>singleton(id));
        listReturn = this.mapper.toCouponResponse(coupons);

        return listReturn;
    }

    @Override
    public List<CouponResponse> insertCoupon(CouponRequest couponRequest) {
        Coupon coupon = this.mapper.toCoupon(couponRequest);

        coupon.ajustarCodigo(couponRequest.getCode());
        coupon.setDiscountValue(couponRequest.getDiscountValue());
        coupon.setExpirationDate(couponRequest.getExpirationDate());

        if (couponRequest.getPublished()) {
            coupon.publicar();
        }

        this.repository.save(coupon);
        List<CouponResponse> listReturn = getCouponById(coupon.getId());
        return listReturn;
    }

    @Override
    public List<CouponResponse> updateCoupon(CouponRequest CouponRequest) {
        Coupon Coupon = this.mapper.toCoupon(CouponRequest);
        this.repository.save(Coupon);
        List<CouponResponse> listReturn = getCouponById(Coupon.getId());
        return listReturn;
    }

    @Override
    public void deleteCoupon(UUID id) {
        this.repository.deleteById(id);
    }

}
