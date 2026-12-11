package org.demo.ai.mediapipe;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class QwenChatTemplateTest {

    @Test
    public void wrapsRequestIntoQwenTemplate() {
        String prompt = QwenChatTemplate.userPrompt("SYSTEM", "REQUEST");
        assertEquals(
                "<|im_start|>system\nSYSTEM<|im_end|>\n"
                        + "<|im_start|>user\nREQUEST<|im_end|>\n"
                        + "<|im_start|>assistant\n",
                prompt);
    }
}
