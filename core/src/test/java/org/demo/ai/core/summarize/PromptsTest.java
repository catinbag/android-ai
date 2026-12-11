package org.demo.ai.core.summarize;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class PromptsTest {

    @Test
    public void promptIsInstructionThenBlankLineThenDescription() {
        String prompt = Prompts.summary("Текст описания.");
        assertEquals(Prompts.INSTRUCTION + "\n\n" + "Текст описания.", prompt);
    }
}
