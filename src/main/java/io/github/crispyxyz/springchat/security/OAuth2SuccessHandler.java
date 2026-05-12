package io.github.crispyxyz.springchat.security;

import io.github.crispyxyz.springchat.model.User;
import io.github.crispyxyz.springchat.service.UserService;
import io.github.crispyxyz.springchat.util.JwtUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JwtUtil jwtUtil;
    private final UserService userService;

    @Override
    public void onAuthenticationSuccess(@NonNull HttpServletRequest request,
                                        @NonNull HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        if (oAuth2User == null) {
            throw new ServletException("Authentication object is null");
        }
        String login = oAuth2User.getAttribute("login");
        String providerId = oAuth2User.getName();
        String avatarUrl = oAuth2User.getAttribute("avatar_url");

        User user = userService.findOrCreateUser(login, "github", providerId, avatarUrl);
        String jwt = jwtUtil.generateToken(user.getId().toString());

        Cookie jwtCookie = new Cookie("JWT-TOKEN", jwt);
        jwtCookie.setHttpOnly(true);            // 禁止 JavaScript 读取
        jwtCookie.setSecure(false);             // 开发环境暂不启用 HTTPS
        jwtCookie.setPath("/");                 // 全局生效
        jwtCookie.setMaxAge(24 * 60 * 60);             // 过期时间，单位秒（1天）
        jwtCookie.setAttribute("SameSite", "Lax"); // 防御 CSRF，同站请求携带

        response.addCookie(jwtCookie);

        // 重定向到前端首页，不再携带 token
        getRedirectStrategy().sendRedirect(request, response, "http://localhost:3000/");
    }
}