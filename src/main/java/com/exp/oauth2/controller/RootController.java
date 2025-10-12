package com.exp.oauth2.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RootController {
    @GetMapping("/")
    public String home(@AuthenticationPrincipal Object principal, Model model) {
        String name = "User";
        String email = "";
        String picture = "";

        if (principal instanceof OAuth2User oAuth2User) {
            // Google login
            name = oAuth2User.getAttribute("name");
            email = oAuth2User.getAttribute("email");
            picture = oAuth2User.getAttribute("picture");
        } else if (principal instanceof UserDetails userDetails) {
            // Form login
            name = userDetails.getUsername();
        }

        model.addAttribute("name", name);
        model.addAttribute("email", email);
        model.addAttribute("picture", picture);

        return "home";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
