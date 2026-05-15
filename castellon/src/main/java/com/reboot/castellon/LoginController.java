package com.reboot.castellon;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class LoginController {

    @GetMapping("/user/info")
    public Map<String, Object> getUserInfo(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) return null;

        Map<String, Object> userData = new HashMap<>();
        userData.put("name", principal.getAttribute("name"));
        userData.put("email", principal.getAttribute("email"));
        userData.put("picture", principal.getAttribute("picture"));
        userData.put("id", principal.getAttribute("sub"));
        return userData;
    }
}
