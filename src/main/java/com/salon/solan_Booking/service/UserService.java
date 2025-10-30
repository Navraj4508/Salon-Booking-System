package com.salon.solan_Booking.service;

import com.salon.solan_Booking.Exception.UserException;
import com.salon.solan_Booking.modal.User;

import java.util.List;

public interface UserService {

    User createUser(User user);
    User getUserById(Long id) throws UserException;
    List<User> getAllUsers();
    void deleteUser(Long id) throws Exception;
    User updateUser(Long id, User user) throws Exception;

}
