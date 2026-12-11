package org.demo.ai.core.summarize;

/** Generation result: the summary text and the generation time in milliseconds. */
public final class SummaryResult {
    private final String summary;
    private final long durationMs;

    public SummaryResult(String summary, long durationMs) {
        this.summary = summary;
        this.durationMs = durationMs;
    }

    public String getSummary() {
        return summary;
    }

    public long getDurationMs() {
        return durationMs;
    }
}
