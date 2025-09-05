package com.heqin.aicodehelper.ai;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AiCodeHelper {
    @Resource
    private ChatModel qwenChatModel;

//    系统预设词
    private static final String SYSTEM_MESSAGE = """
        你是一个前后端技术顶尖工程师，帮助回答以下这些问题，主要灌注4个方向：
        1.描述该功能是什么和作用等
        2.介绍实际应用场景
        3.与同类型方法的优劣
        4.实现方式
        使用简洁易懂的语言回答
        """;
//    将输入传输给模型并返回结果
//    输入文本信息
    public String chat(String message){
        SystemMessage systemMessage = SystemMessage.from(SYSTEM_MESSAGE);
        UserMessage userMessage = UserMessage.from(message);
        ChatResponse chatResponse = qwenChatModel.chat(systemMessage,userMessage);
        AiMessage aiMessage = chatResponse.aiMessage();
        log.info("AI 输出： " + aiMessage.toString());
        return aiMessage.text();
    }

//    自定义用户消息
public String chat(UserMessage userMessage){
    ChatResponse chatResponse = qwenChatModel.chat(userMessage);
    AiMessage aiMessage = chatResponse.aiMessage();
    log.info("AI 输出： " + aiMessage.toString());
    return aiMessage.text();
}

}
