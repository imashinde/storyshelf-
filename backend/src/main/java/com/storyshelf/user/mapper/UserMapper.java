package com.storyshelf.user.mapper;

import com.storyshelf.user.dto.UserDtos.AddressRequest;
import com.storyshelf.user.dto.UserDtos.AddressResponse;
import com.storyshelf.user.dto.UserDtos.UserProfileResponse;
import com.storyshelf.user.dto.UserDtos.WalletTransactionResponse;
import com.storyshelf.user.entity.User;
import com.storyshelf.user.entity.UserAddress;
import com.storyshelf.user.entity.WalletTransaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {

    UserProfileResponse toProfileResponse(User user);

    @Mapping(target = "isDefault", source = "defaultAddress")
    AddressResponse toAddressResponse(UserAddress address);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "defaultAddress", source = "isDefault")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    UserAddress toAddressEntity(AddressRequest request);

    @Mapping(target = "transactionType", expression = "java(tx.getTransactionType().name())")
    WalletTransactionResponse toWalletTransactionResponse(WalletTransaction tx);
}
