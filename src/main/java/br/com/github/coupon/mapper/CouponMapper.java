package br.com.github.coupon.mapper;

import br.com.github.coupon.model.Coupon;
import br.com.github.coupon.request.CouponRequest;
import br.com.github.coupon.response.CouponResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CouponMapper {

    List<CouponResponse> toCouponResponse(List<Coupon> Coupons);

    CouponResponse toSingleCouponResponse(Coupon coupon);

    Coupon toCoupon(CouponRequest CouponRequest);
}
