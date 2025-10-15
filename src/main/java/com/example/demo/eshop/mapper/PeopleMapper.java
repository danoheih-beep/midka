package com.example.demo.eshop.mapper;


import com.example.demo.eshop.entity.People;
import com.example.demo.eshop.dto.;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(target = "firstNameCustomer", source = "firstName")
    @Mapping(target = "lastNameCustomer", source = "lastName")
    PeopleDto toDto(People people)

    @Mapping(target = "firstName", source = "firstNameCustomer")
    @Mapping(target = "lastName", source = "lastNameCustomer")
    People toEntity(peopleDto peopleDto);

    List<PeopleDto> toDtoList(List<People> people);
}

