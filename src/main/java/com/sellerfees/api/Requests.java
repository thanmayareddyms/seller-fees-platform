package com.sellerfees.api;
import jakarta.validation.constraints.*; import java.math.BigDecimal;
public final class Requests { private Requests(){}
 public record CreateSeller(@NotBlank String name,@NotBlank @Email String email){}
 public record CreateFeeRule(@NotNull @Positive Long sellerId,@NotBlank String category,@NotNull @DecimalMin("0.0") @DecimalMax("100.0") BigDecimal percentage,@NotNull @DecimalMin("0.0") BigDecimal fixedFee){}
 public record CreateOrder(@NotNull @Positive Long sellerId,@NotBlank String category,@NotNull @DecimalMin(value="0.01") BigDecimal subtotal){}
}
