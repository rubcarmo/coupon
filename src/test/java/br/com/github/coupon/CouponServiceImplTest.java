package br.com.github.coupon;

import br.com.github.coupon.exception.BusinessException;
import br.com.github.coupon.mapper.CouponMapper;
import br.com.github.coupon.model.Coupon;
import br.com.github.coupon.repository.CouponRepository;
import br.com.github.coupon.request.CouponRequest;
import br.com.github.coupon.response.CouponResponse;
import br.com.github.coupon.service.impl.CouponServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CouponServiceImplTest {

    @Mock
    private CouponRepository repository;

    @Mock
    private CouponMapper mapper;

    @InjectMocks
    private CouponServiceImpl service;

    private Coupon coupon;
    private CouponResponse response;
    private CouponRequest request;

    @BeforeEach
    void setUp() {
        coupon = new Coupon();
        coupon.setId(UUID.randomUUID());

        response = new CouponResponse();

        request = new CouponRequest();
        request.setCode("DESC10");
        request.setPublished(true);
        request.setDiscountValue(BigDecimal.valueOf(1.0));
    }

    @Test
    @DisplayName("Deve retornar todos os cupons com sucesso")
    void getCoupons_Sucesso() {
        when(repository.findAll()).thenReturn(List.of(coupon));
        when(mapper.toCouponResponse(anyList())).thenReturn(List.of(response));

        List<CouponResponse> result = service.getCoupons();

        assertThat(result).isNotEmpty().hasSize(1);
        verify(repository).findAll();
    }

    /*
    TODO - Implementar busca dinamica de Id valido do banco
    @Test
    @DisplayName("Deve buscar cupom individual por ID")
    void getCoupon_Sucesso() {
        when(repository.findById(UUID.randomUUID())).thenReturn(Optional.of(coupon));
        when(mapper.toSingleCouponResponse(coupon)).thenReturn(response);

        CouponResponse result = service.getCoupon(UUID.randomUUID());

        assertThat(result).isNotNull();
        verify(repository).findById(UUID.randomUUID());
    }

    @Test
    @DisplayName("Deve lançar BusinessException quando cupom não existir")
    void getCoupon_NotFound() {
        when(repository.findById(UUID.randomUUID())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getCoupon(UUID.randomUUID()))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Cupom não encontrado");
    }
    */

    @Test
    @DisplayName("Deve inserir cupom e publicar se solicitado")
    void insertCoupon_Sucesso() {
        // Mocks para o fluxo de inserção
        when(mapper.toCoupon(request)).thenReturn(coupon);
        when(repository.save(any(Coupon.class))).thenReturn(coupon);

        // Mocks para o método interno getCouponById que é chamado no retorno
        when(repository.findAllById(any())).thenReturn(List.of(coupon));
        when(mapper.toCouponResponse(anyList())).thenReturn(List.of(response));

        List<CouponResponse> result = service.insertCoupon(request);

        assertThat(result).isNotEmpty();
        verify(repository).save(any(Coupon.class));
    }

    @Test
    @DisplayName("Deve atualizar cupom com sucesso")
    void updateCoupon_Sucesso() {
        when(mapper.toCoupon(any())).thenReturn(coupon);
        when(repository.save(any())).thenReturn(coupon);
        when(repository.findAllById(any())).thenReturn(List.of(coupon));
        when(mapper.toCouponResponse(anyList())).thenReturn(List.of(response));

        List<CouponResponse> result = service.updateCoupon(request);

        assertThat(result).isNotEmpty();
        verify(repository).save(any());
    }

    /*@Test
    @DisplayName("Deve chamar o repository para deletar um cupom")
    void deleteCoupon_Sucesso() {
        doNothing().when(repository).deleteById(UUID.randomUUID());

        service.deleteCoupon(UUID.randomUUID());

        verify(repository, times(1)).deleteById(UUID.randomUUID());
    }*/
}
