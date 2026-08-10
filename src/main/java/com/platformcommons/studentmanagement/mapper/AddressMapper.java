package com.platformcommons.studentmanagement.mapper;

import com.platformcommons.studentmanagement.dto.AddressDTO;
import com.platformcommons.studentmanagement.entity.Address;

public class AddressMapper {

	private AddressMapper() {
		// TODO Auto-generated constructor stub
	}

	public static AddressDTO toDTO(Address address) {

		if (address == null) {
			return null;
		}

		return AddressDTO.builder().addressType(address.getAddressType()).houseNo(address.getHouseNo())
				.street(address.getStreet()).city(address.getCity()).state(address.getState())
				.country(address.getCountry()).pincode(address.getPincode()).build();
	}

	public static Address toEntity(AddressDTO dto) {

		if (dto == null) {
			return null;
		}

		return Address.builder().addressType(dto.getAddressType()).houseNo(dto.getHouseNo()).street(dto.getStreet())
				.city(dto.getCity()).state(dto.getState()).country(dto.getCountry()).pincode(dto.getPincode()).build();
	}

}
