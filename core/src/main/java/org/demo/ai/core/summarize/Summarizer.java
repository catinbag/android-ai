package org.demo.ai.core.summarize;

/** Summarizes a movie description with a local model. Implementations must be called off the UI thread. */
public interface Summarizer {

    /** Returns the summary and its generation time.
     * @throws SummarizerUnavailableException if the model is missing or fails; the message is safe to show */
    SummaryResult summarize(String description);
}
