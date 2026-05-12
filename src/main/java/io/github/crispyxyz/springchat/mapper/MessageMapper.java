package io.github.crispyxyz.springchat.mapper;

import io.github.crispyxyz.springchat.model.Message;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author crispyxyz
* @description 针对表【messages】的数据库操作Mapper
* @createDate 2026-05-06 09:24:03
* @Entity io.github.crispyxyz.springchat.model.Message
*/
@Mapper
public interface MessageMapper extends BaseMapper<Message> {

}




