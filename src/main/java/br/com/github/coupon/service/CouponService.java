package br.com.github.coupon.service;

import br.com.github.coupon.request.CouponRequest;
import br.com.github.coupon.response.CouponResponse;

import java.util.List;
import java.util.UUID;

public interface CouponService {

    List<CouponResponse> getCoupons();

    CouponResponse getCoupon(UUID id);

    List<CouponResponse> insertCoupon(CouponRequest CouponRequest);

    List<CouponResponse> updateCoupon(CouponRequest CouponRequest);

    void deleteCoupon(UUID id);
}
