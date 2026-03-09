package com.ltc.codepolisrequestresponsedtolearning.controller;

import com.ltc.codepolisrequestresponsedtolearning.dto.request.UserRequestDTO;
import com.ltc.codepolisrequestresponsedtolearning.dto.response.ApiResponse;
import com.ltc.codepolisrequestresponsedtolearning.dto.response.UserResponseDTO;
import com.ltc.codepolisrequestresponsedtolearning.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/create")
    public ResponseEntity<ApiResponse<UserResponseDTO>> createUser(
            @RequestBody @Valid UserRequestDTO userRequestDTO) {

        UserResponseDTO userResponseDTO = userService.createUser(userRequestDTO);

        ApiResponse<UserResponseDTO> apiResponse =  new ApiResponse<>("Ugurla icra edildi ",userResponseDTO);

        return  ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);

    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse<List<UserResponseDTO>>> getAllUsers() {

        List<UserResponseDTO> userResponseDTOs = userService.getAllUsers();

        ApiResponse<List<UserResponseDTO>> api = new ApiResponse<>("Butun Datalar geldi",userResponseDTOs);

        return ResponseEntity.status(HttpStatus.OK)
                .body(api);
    }

    @GetMapping("{id}")
    public ResponseEntity<UserResponseDTO> getUserById(
            @PathVariable int id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(userService.getUserById(id));
    }




}
