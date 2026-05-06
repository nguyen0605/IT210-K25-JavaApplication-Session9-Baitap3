package com.rikkeimall.bai3.controller;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.Duration;
import java.util.Set;

@Controller
public class ThemeController {

    private static final String THEME_COOKIE = "theme";
    private static final Set<String> ALLOWED_THEMES = Set.of("light", "dark");

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme,
                              HttpServletResponse response) {
        String safeTheme = normalizeTheme(theme);

        ResponseCookie cookie = ResponseCookie.from(THEME_COOKIE, safeTheme)
                .path("/")
                .maxAge(Duration.ofDays(30))
                .httpOnly(true)
                .sameSite("Lax")
                .secure(false)
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        return "redirect:/";
    }

    @GetMapping("/")
    public String home(@CookieValue(value = THEME_COOKIE, defaultValue = "light") String theme,
                       Model model) {
        model.addAttribute("theme", normalizeTheme(theme));
        return "home";
    }

    private String normalizeTheme(String theme) {
        if (theme == null) {
            return "light";
        }

        String normalized = theme.trim().toLowerCase();
        return ALLOWED_THEMES.contains(normalized) ? normalized : "light";
    }
}
