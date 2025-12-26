package com.order.client.service;

import com.order.client.CustomerClient;
import com.order.client.service.model.CustomerResponse;
import com.order.exception.CustomerNotFoundException;
import com.order.model.Customer;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerClientService {

    @Autowired
    private CustomerClient customerClient;

    @CircuitBreaker(name = "techCustomerServiceCB", fallbackMethod = "fallbackGetCustomer")
    public CustomerResponse getCustomer(Long id){
        Customer customer = customerClient.getCustomerById(id);
        CustomerResponse customerResponse=new CustomerResponse();
        if(customer!=null) {
            customerResponse.setCustomer(customer);
            customerResponse.setIsError(false);
        }
        return customerResponse;
    }

    public CustomerResponse fallbackGetCustomer(Long id, Throwable throwable){
        System.out.println("fallbackGetCustomer : " + throwable.getMessage());
        CustomerResponse customerResponse=new CustomerResponse();
        if(throwable instanceof CustomerNotFoundException) {
            customerResponse.setIsError(true);
            customerResponse.setErrMsg(throwable.getMessage());
        }else {
            customerResponse.setIsError(true);
            customerResponse.setErrMsg("Customer Service Temporarily Unavailable. Please try later.");
        }

        return customerResponse;
    }
}
