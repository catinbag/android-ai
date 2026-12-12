package org.demo.androidai;

import android.content.Context;

import org.demo.ai.core.summarize.StubSummarizer;
import org.demo.ai.core.summarize.Summarizer;
import org.demo.ai.mediapipe.MediaPipeSummarizer;

/** Chooses the Summarizer implementation in one place. Switch implementations by editing this file only. */
final class DemoConfig {

    /** Model file pushed to the device before the run (adb push, see docs/checks.md). */
    static final String MODEL_PATH =
            "/data/local/tmp/llm/Qwen2.5-0.5B-Instruct_multi-prefill-seq_q8_ekv1280.task";

    /** true: the stub answers without a model, for screen checks. false: the real MediaPipe model. */
    private static final boolean USE_STUB = false;

    private DemoConfig() {
    }

    /** Creates the one Summarizer for the whole app. Must run off the UI thread: loading takes seconds. */
    static Summarizer createSummarizer(Context context) {
        if (USE_STUB) {
            return new StubSummarizer();
        }
        return MediaPipeSummarizer.create(context.getApplicationContext(), MODEL_PATH);
    }
}
