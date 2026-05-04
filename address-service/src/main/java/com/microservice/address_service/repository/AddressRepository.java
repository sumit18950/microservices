package com.microservice.address_service.repository;

import com.microservice.address_service.entity.Address;
import org.slf4j.MDC;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {


}
