package org.demo.ai.mediapipe;

import android.content.Context;

import com.google.mediapipe.tasks.genai.llminference.LlmInference;

import org.demo.ai.core.summarize.Prompts;
import org.demo.ai.core.summarize.Summarizer;
import org.demo.ai.core.summarize.SummarizerUnavailableException;
import org.demo.ai.core.summarize.SummaryResult;

/**
 * Summarizer backed by MediaPipe LLM Inference and a local .task model file.
 * Holds one loaded model: create once and reuse. Calls must stay off the UI thread.
 */
public final class MediaPipeSummarizer implements Summarizer, AutoCloseable {

    /** System line of the chat template: it fixes the language and the task. */
    private static final String SYSTEM_LINE =
            "Ты помощник, который кратко пересказывает описания фильмов по-русски.";

    // Fixed generation settings: identical settings give comparable measurements (code brief requirement).
    // maxTokens bounds input + output tokens together; the API has no separate output cap.
    private static final int MAX_TOKENS = 512;

    private final LlmInference llm;

    /** Loads the model from modelPath. Takes seconds; call once, off the UI thread. */
    public static MediaPipeSummarizer create(Context context, String modelPath) {
        LlmInference.LlmInferenceOptions options = LlmInference.LlmInferenceOptions.builder()
                .setModelPath(modelPath)
                .setMaxTokens(MAX_TOKENS)
                .build();
        try {
            return new MediaPipeSummarizer(LlmInference.createFromOptions(context, options));
        } catch (RuntimeException e) {
            throw new SummarizerUnavailableException("Не удалось загрузить модель из " + modelPath, e);
        }
    }

    private MediaPipeSummarizer(LlmInference llm) {
        this.llm = llm;
    }

    @Override
    public SummaryResult summarize(String description) {
        String prompt = QwenChatTemplate.userPrompt(SYSTEM_LINE, Prompts.summary(description));
        long start = System.nanoTime();
        try {
            String summary = llm.generateResponse(prompt);
            long durationMs = (System.nanoTime() - start) / 1_000_000;
            return new SummaryResult(summary.trim(), durationMs);
        } catch (RuntimeException e) {
            throw new SummarizerUnavailableException("Модель не ответила на запрос.", e);
        }
    }

    /** Releases the native model. Call when the demo screen closes. */
    public void close() {
        llm.close();
    }
}
