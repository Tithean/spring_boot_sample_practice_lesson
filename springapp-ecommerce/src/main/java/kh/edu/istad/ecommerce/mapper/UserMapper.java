package kh.edu.istad.ecommerce.mapper;

import kh.edu.istad.ecommerce.dto.UserAddDto;
import kh.edu.istad.ecommerce.dto.UserDto;
import kh.edu.istad.ecommerce.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // TODO: Implement mapping logic
    // 1. source type
    // 2. destination type or target type

    User userAddDtoUser(UserAddDto userAddDto);

    UserDto userToUserDto(User user);
}
