package io.casehub.drafthouse;

import io.casehub.agency.communication.dispatch.AgentTask;
import io.casehub.drafthouse.debate.DebateAgentProvider;
import io.casehub.platform.agent.AgentEvent;
import io.casehub.platform.agent.AgentProvider;
import io.casehub.platform.agent.AgentSessionConfig;
import io.quarkus.arc.DefaultBean;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@DefaultBean
@ApplicationScoped
public class PlatformDebateAgentProvider implements DebateAgentProvider {

    @Inject
    dev.langchain4j.model.chat.ChatModel chatModel;

    @Override
    public String analyse(AgentTask task) {
        var messages = new java.util.ArrayList<dev.langchain4j.data.message.ChatMessage>();
        if (task.systemPrompt() != null && !task.systemPrompt().isBlank()) {
            messages.add(dev.langchain4j.data.message.SystemMessage.from(task.systemPrompt()));
        }
        messages.add(dev.langchain4j.data.message.UserMessage.from(task.assembledInput()));
        var response = chatModel.chat(
                dev.langchain4j.model.chat.request.ChatRequest.builder().messages(messages).build());
        return response.aiMessage().text();
    }
}
