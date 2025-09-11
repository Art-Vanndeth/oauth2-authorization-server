package dev.dcoder.authorizationserver.features.businessowner;

import dev.dcoder.authorizationserver.domain.BusinessOwner;
import dev.dcoder.authorizationserver.features.businessowner.dto.BusinessOwnerResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BusinessOwnerMapper {

    BusinessOwnerResponse toBusinessOwnerResponse(BusinessOwner businessOwner);

}
