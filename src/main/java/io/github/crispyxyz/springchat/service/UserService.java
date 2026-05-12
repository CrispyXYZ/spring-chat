package io.github.crispyxyz.springchat.service;

import io.github.crispyxyz.springchat.model.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author crispyxyz
* @description 针对表【users】的数据库操作Service
* @createDate 2026-05-06 09:24:03
*/
public interface UserService extends IService<User> {

    User findOrCreateUser(String username, String provider, String providerId, String avatarUrl);
}
