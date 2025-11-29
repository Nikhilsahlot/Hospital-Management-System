package com.nikhil.project.hospitalManagement.service;

import com.nikhil.project.hospitalManagement.entity.User;
import com.nikhil.project.hospitalManagement.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public List<User> getAllUsers(Integer pageNumber, Integer pageSize) {
        return userRepository.findAllUsers(PageRequest.of(pageNumber, pageSize))
                .getContent();
    }
}
