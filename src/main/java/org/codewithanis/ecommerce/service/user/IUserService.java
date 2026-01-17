package org.codewithanis.ecommerce.service.user;

import org.codewithanis.ecommerce.dto.UserDto;
import org.codewithanis.ecommerce.model.User;
import org.codewithanis.ecommerce.request.CreateUserRequest;
import org.codewithanis.ecommerce.request.UserUpdateRequest;

public interface IUserService {
    User getUserById(Long userId);

    User createUser(CreateUserRequest request);

    User updateUser(UserUpdateRequest request, Long userId);

    void deleteUser(Long userId);

    UserDto convertUserToDto(User user);

    User getAuthenticatedUser();

}
