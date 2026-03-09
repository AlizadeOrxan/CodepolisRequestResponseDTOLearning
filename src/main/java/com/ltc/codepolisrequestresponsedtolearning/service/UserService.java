package com.ltc.codepolisrequestresponsedtolearning.service;

import com.ltc.codepolisrequestresponsedtolearning.dto.request.UserRequestDTO;
import com.ltc.codepolisrequestresponsedtolearning.dto.response.UserResponseDTO;
import com.ltc.codepolisrequestresponsedtolearning.exception.UserNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    List<UserRequestDTO> users = new ArrayList<>();


    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
        users.add(userRequestDTO);

        UserResponseDTO userResponseDTO = new UserResponseDTO();
        userResponseDTO.setUserName(userRequestDTO.getUserName());
        userResponseDTO.setSurName(userRequestDTO.getSurName());
        userResponseDTO.setEmail(userRequestDTO.getEmail());

        return userResponseDTO;
    }

    public List<UserResponseDTO> getAllUsers() {
      return users.stream()
                .map(user -> {
                    UserResponseDTO userResponseDTO = new UserResponseDTO();

                    userResponseDTO.setUserName(user.getUserName());
                    userResponseDTO.setSurName(user.getSurName());
                    userResponseDTO.setEmail(user.getEmail());

                    return userResponseDTO;

                }).toList();
    }

    public UserResponseDTO getUserById(int id ){
        if (users.isEmpty() || id >= users.size()) {
            throw new UserNotFoundException("Teessuf ki bele bir data yoxdur");
        }

        UserRequestDTO userRequestDTO = users.get(id);


        UserResponseDTO userResponseDTO = new UserResponseDTO();
        userResponseDTO.setUserName(userRequestDTO.getUserName());
        userResponseDTO.setSurName(userRequestDTO.getSurName());
        userResponseDTO.setEmail(userRequestDTO.getEmail());

        return userResponseDTO;

    }






}
