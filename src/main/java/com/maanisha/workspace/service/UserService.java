//structure
package com.maanisha.workspace.service;

import java.util.List;

import com.maanisha.workspace.model.User;

public interface UserService {
    //crud
    User createUser(User user);
    List<User> getAllUsers();
    User updateUserByID(Long id, User user);
    void deleteUserById(Long id);
}
