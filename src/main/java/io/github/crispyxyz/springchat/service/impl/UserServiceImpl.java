package io.github.crispyxyz.springchat.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.github.crispyxyz.springchat.model.User;
import io.github.crispyxyz.springchat.service.UserService;
import io.github.crispyxyz.springchat.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
* @author crispyxyz
* @description 针对表【users】的数据库操作Service实现
* @createDate 2026-05-06 09:24:03
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

    private final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public User findOrCreateUser(String username, String provider, String providerId, String avatarUrl) {
        User user = userMapper.findByProviderAndProviderId(provider, providerId);
        if (user == null) {
            user = new User();
            user.setUsername(username);
            user.setProvider(provider);
            user.setProviderId(providerId);
            user.setAvatarUrl(avatarUrl);
            userMapper.insert(user);
        }
        return user;
    }
}




