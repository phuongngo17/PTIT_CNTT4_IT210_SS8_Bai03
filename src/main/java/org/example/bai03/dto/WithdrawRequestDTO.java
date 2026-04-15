package org.example.bai03.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.example.bai03.validator.MultipleOfTenThousand;

public class WithdrawRequestDTO {
    @NotNull(message = "Số tiền không được để trống")
    @Min(value = 50000, message = "Số tiền phải >= 50.000 VNĐ")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}