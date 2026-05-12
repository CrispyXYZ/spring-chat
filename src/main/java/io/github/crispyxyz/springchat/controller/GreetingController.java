package io.github.crispyxyz.springchat.controller;

import io.github.crispyxyz.springchat.model.Greeting;
import io.github.crispyxyz.springchat.model.HelloMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.util.HtmlUtils;

@Controller
public class GreetingController {

    @MessageMapping("/hello") // 监听发送到 "/app/hello" 的消息
    @SendTo("/topic/greetings") // 将方法返回值广播到 "/topic/greetings"
    public Greeting greeting(HelloMessage message) throws Exception {
        // 模拟服务器处理耗时 (如数据库操作)
        Thread.sleep(1000);
        // 返回消息，将自动发送给所有订阅了 "/topic/greetings" 的客户端
        return new Greeting("Hello, " + HtmlUtils.htmlEscape(message.getName()) + "!");
    }
}