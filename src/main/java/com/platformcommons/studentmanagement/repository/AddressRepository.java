package com.platformcommons.studentmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.platformcommons.studentmanagement.entity.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

}
