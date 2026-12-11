package org.demo.ai.core.summarize;

/** Fakes the model: one fixed summary text, so the screen works before the real library lands. */
public class StubSummarizer implements Summarizer {
    private static final String STUB_SUMMARY =
            "Это учебный пересказ: приложение показывает фиксированный текст без модели.";

    /** The pause imitates generation, so the waiting state is visible on screen. */
    private static final long FAKE_DELAY_MS = 300;

    @Override
    public SummaryResult summarize(String description) {
        long start = System.nanoTime();
        try {
            Thread.sleep(FAKE_DELAY_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new SummarizerUnavailableException("Запрос прерван.", e);
        }
        long durationMs = (System.nanoTime() - start) / 1_000_000;
        return new SummaryResult(STUB_SUMMARY, durationMs);
    }
}
