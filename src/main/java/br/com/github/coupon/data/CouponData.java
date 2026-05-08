package br.com.github.coupon.data;

import br.com.github.coupon.response.CouponResponse;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class CouponData {

    List<CouponResponse> data;

}
