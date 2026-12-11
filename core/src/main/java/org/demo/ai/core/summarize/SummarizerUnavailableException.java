package org.demo.ai.core.summarize;

/** The model is missing or failed; the message is safe to show on screen. */
public class SummarizerUnavailableException extends RuntimeException {

    public SummarizerUnavailableException(String message) {
        super(message);
    }

    public SummarizerUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
