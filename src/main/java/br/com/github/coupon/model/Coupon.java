package br.com.github.coupon.model;

import br.com.github.coupon.enums.CouponStatus;
import br.com.github.coupon.exception.BusinessException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.annotations.Where;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
@SQLDelete(sql = "UPDATE coupon SET deleted = true WHERE id_coupon = ?")
@Where(clause = "deleted = false")
@Table(name = "Coupon")
public class Coupon {

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "id_Coupon", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "code_Coupon")
    private String code;

    @Column(name = "description_Coupon")
    private String description;

    @Column(name = "discountValue_Coupon")
    private BigDecimal discountValue;

    @Column(name = "expirationDate_Coupon")
    private LocalDate expirationDate;

    @Column(name = "published_Coupon")
    private Boolean published;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_Coupon")
    private CouponStatus status = CouponStatus.ACTIVE;

    @Column(name = "redeemed_Coupon")
    private Boolean redeemed = Boolean.FALSE;

    @Column(name = "deleted")
    private boolean deleted = Boolean.FALSE;

    public void ajustarCodigo(String codigoOriginal) {
        if (codigoOriginal == null) throw new BusinessException("Código inválido");

        String limpo = codigoOriginal.replaceAll("[^a-zA-Z0-9]", "");
        this.code = limpo.length() > 6 ? limpo.substring(0, 6) : limpo;
    }

    public void publicar() {
        if (this.discountValue.compareTo(new BigDecimal("0.5")) < 0) {
            throw new BusinessException("Não pode publicar cupom com desconto menor que 0.5");
        }
        this.published = true;
    }

}
