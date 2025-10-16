package com.bach.sdk.infrastructure.ai;

import com.bach.sdk.infrastructure.ai.dto.ChatCompletionRequestDTO;
import com.bach.sdk.infrastructure.ai.dto.ChatCompletionSyncResponseDTO;


public interface IAI {
    ChatCompletionSyncResponseDTO completions(ChatCompletionRequestDTO requestDTO) throws Exception;
}
