package com.group.libraryapp.controller.user;

import com.group.libraryapp.dto.user.request.UserCreateRequest;
import com.group.libraryapp.dto.user.request.UserUpdateRequest;
import com.group.libraryapp.dto.user.response.UserResponse;
import com.group.libraryapp.service.user.UserServiceV2;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private final UserServiceV2 userService;

    public UserController(UserServiceV2 userService) {
        this.userService = userService;
    }

    @PostMapping("/user") // POST /user
    public void saveUser(@RequestBody UserCreateRequest request) {
        userService.saveUser(request);
    }

    @GetMapping("/user")
    public List<UserResponse> getUsers() {
        return userService.getUsers();
    }

    @PutMapping("/user")
    public void updateUser(@RequestBody UserUpdateRequest request) {
        userService.updateUser(request);
    }

    @DeleteMapping("/user")  // dto 만들수도 있지만,query 하나라 그냥 requestparam으로 사용
    public void deleteUser(@RequestParam String name) {
        userService.deleteUser(name);
    }


// RowMapper는 sql로 실행결과인 user 정보를 UserResponse로 바꿔주는 함수
//    @GetMapping("/fruit")
//    public Fruit fruit() {
//        return new Fruit("banana", 2000);
//    }
    // 객체 반환 시 객체에 getter 존재하면, spring이 JSON으로 바꿔서 응답함.
    // RestController를 붙인 덕분에 이런게 가능한거임.


}
