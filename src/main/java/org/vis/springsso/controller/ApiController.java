package org.vis.springsso.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {
    @RequestMapping("/user-info")
    public Map<String, Object> getUserInfo(@AuthenticationPrincipal OidcUser user) {
        return user.getAttributes();
    }

}
