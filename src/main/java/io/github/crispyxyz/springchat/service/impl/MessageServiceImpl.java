package io.github.crispyxyz.springchat.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.github.crispyxyz.springchat.model.Message;
import io.github.crispyxyz.springchat.service.MessageService;
import io.github.crispyxyz.springchat.mapper.MessageMapper;
import org.springframework.stereotype.Service;

/**
* @author crispyxyz
* @description 针对表【messages】的数据库操作Service实现
* @createDate 2026-05-06 09:24:03
*/
@Service
public class MessageServiceImpl extends ServiceImpl<MessageMapper, Message>
    implements MessageService{

}




