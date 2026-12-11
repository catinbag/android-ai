package org.demo.ai.core.summarize;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class StubSummarizerTest {

    private final Summarizer summarizer = new StubSummarizer();

    @Test
    public void returnsNonBlankSummary() {
        SummaryResult result = summarizer.summarize("Любой текст описания.");
        assertFalse(result.getSummary().trim().isEmpty());
    }

    @Test
    public void measuresGenerationTime() {
        SummaryResult result = summarizer.summarize("Любой текст описания.");
        // The stub sleeps 300 ms, so a real measurement is well above this bound.
        assertTrue(result.getDurationMs() >= 250);
    }
}
