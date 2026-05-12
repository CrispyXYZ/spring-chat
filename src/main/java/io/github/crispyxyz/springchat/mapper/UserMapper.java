package io.github.crispyxyz.springchat.mapper;

import io.github.crispyxyz.springchat.model.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

/**
* @author crispyxyz
* @description 针对表【users】的数据库操作Mapper
* @createDate 2026-05-06 09:24:03
* @Entity io.github.crispyxyz.springchat.model.User
*/
@Mapper
public interface UserMapper extends BaseMapper<User> {
    @Select("SELECT * FROM users WHERE username = #{username}")
    User findByUsername(String username);

    @Select("SELECT * FROM users WHERE provider = #{provider} AND provider_id = #{providerId}")
    User findByProviderAndProviderId(String provider, String providerId);
}




