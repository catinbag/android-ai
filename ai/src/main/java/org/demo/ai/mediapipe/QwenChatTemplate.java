package org.demo.ai.mediapipe;

/** Wraps a request into the Qwen2.5 chat template, so the instruct model answers properly. */
final class QwenChatTemplate {

    private QwenChatTemplate() {
    }

    /** Builds the full prompt text: system line, user request, and the assistant marker. */
    static String userPrompt(String systemLine, String userRequest) {
        return "<|im_start|>system\n" + systemLine + "<|im_end|>\n"
                + "<|im_start|>user\n" + userRequest + "<|im_end|>\n"
                + "<|im_start|>assistant\n";
    }
}
