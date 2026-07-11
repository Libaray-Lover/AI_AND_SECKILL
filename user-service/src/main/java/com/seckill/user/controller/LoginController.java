package com.seckill.user.controller;

import com.seckill.common.dto.Result;
import com.seckill.common.util.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/** 用户登录接口 — 骨架，后续 AI 工具填充 MyBatis-Plus 查询逻辑 */
@RestController
@RequestMapping("/user")
public class LoginController {

    @PostMapping("/login")
    public Result<Map<String, String>> login(@RequestParam String username) {
        // TODO: [AI填充] 查询 user 表，校验用户名是否存在，返回 JWT
        String token = JwtUtil.create(1L, username);
        return Result.ok(Map.of("token", token));
    }
}
