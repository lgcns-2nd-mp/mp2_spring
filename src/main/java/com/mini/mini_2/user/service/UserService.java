package com.mini.mini_2.user.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mini.mini_2.user.domain.dto.UserRequestDTO;
import com.mini.mini_2.user.domain.dto.UserResponseDTO;
import com.mini.mini_2.user.domain.entity.UserEntity;
import com.mini.mini_2.user.repository.UserRepository;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    // 회원 가입
    public UserResponseDTO create(UserRequestDTO request) {
        System.out.println("[UserService] create : " +request);
        
        UserEntity entity = userRepository.save(request.toEntity());
        return UserResponseDTO.fromEntity(entity);
    }
    
    // 회원 로그인
    public UserResponseDTO login(UserRequestDTO request) {
        System.out.println("[UserService] login");
        
        UserEntity entity = userRepository.findByUserEmailAndPassword(request.getUserEmail(), request.getPassword());
        if (entity == null) return null;
        return UserResponseDTO.fromEntity(entity);
    }
    
    // 회원 정보 수정
    public UserResponseDTO update(UserRequestDTO request) {
        System.out.println("[UserService] change password");
        
        UserEntity entity = userRepository.findByUserEmail(request.getUserEmail());

        entity.setUserNickname(request.getUserNickname());
        entity.setPassword(request.getPassword());

        return UserResponseDTO.fromEntity(userRepository.save(entity));
    }
    
    // 회원 정보 삭제
    public Integer delete(UserRequestDTO request) {
        System.out.println("[UserService] delete user");
        
        UserEntity entity = userRepository.findByUserEmail(request.getUserEmail());
        
        if (entity == null) return 0;
        
        userRepository.deleteById(entity.getUserId());
        
        return 1;
        
    }

    // 회원 조회 (by ID)
    public UserResponseDTO findById(Integer userId) {
        System.out.println("[UserService] findById : " + userId);
        UserEntity entity = userRepository.findById(userId).orElse(null);
        if (entity == null) return null;
        return UserResponseDTO.fromEntity(entity);
    }
}
