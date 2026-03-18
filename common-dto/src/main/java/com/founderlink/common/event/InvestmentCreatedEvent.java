package com.founderlink.common.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InvestmentCreatedEvent implements Serializable {

    private Long investmentId;
    private Long startupId;
    private Long investorId;
    private BigDecimal amount;
}
