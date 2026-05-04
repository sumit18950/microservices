package com.microservice.student_service.feignclients;


import com.microservice.student_service.response.AddressResponse;
import com.microservice.student_service.response.StudentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "api-gateway")
public interface AddressFeignClient {
@GetMapping("/address-service/api/address/getById/{id}")
public AddressResponse getById (@PathVariable long id);

}
