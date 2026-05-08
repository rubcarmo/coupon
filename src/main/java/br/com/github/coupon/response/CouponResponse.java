package br.com.github.coupon.response;

import br.com.github.coupon.enums.CouponStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class CouponResponse {

    //private Long id;
    private UUID id;
    private String code;
    private String description;
    private BigDecimal discountValue;
    private String expirationDate;
    private Boolean published;
    private Boolean redeemed;
    private CouponStatus status;


}
