package com.order.client.service.model;

import com.order.model.Customer;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class CustomerResponse {

    private Customer customer;
    private Boolean isError;
    private String errMsg;

}
