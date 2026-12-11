package org.demo.androidai;

import android.os.Bundle;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.demo.ai.core.data.DemoTexts;
import org.demo.ai.core.summarize.Summarizer;
import org.demo.ai.core.summarize.SummarizerUnavailableException;
import org.demo.ai.core.summarize.SummaryResult;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * The demo screen: source text, waiting state, summary, and the click-to-answer time.
 * All model work runs on one background thread; only the views change on the UI thread.
 */
public class MainActivity extends AppCompatActivity {

    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private volatile Summarizer summarizer;
    private EditText descriptionInput;
    private Button summarizeButton;
    private TextView statusView;
    private TextView resultView;
    private TextView timeView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        descriptionInput = findViewById(R.id.description_input);
        summarizeButton = findViewById(R.id.summarize_button);
        statusView = findViewById(R.id.status_view);
        resultView = findViewById(R.id.result_view);
        timeView = findViewById(R.id.time_view);

        findViewById(R.id.radio_beacon_button)
                .setOnClickListener(v -> insertText(DemoTexts.RADIO_BEACON.getText()));
        findViewById(R.id.night_archive_button)
                .setOnClickListener(v -> insertText(DemoTexts.NIGHT_ARCHIVE.getText()));
        summarizeButton.setOnClickListener(v -> summarize());

        prepareSummarizer();
    }

    /** Loads the model in the background and measures the preparation time. */
    private void prepareSummarizer() {
        summarizeButton.setEnabled(false);
        statusView.setText(R.string.status_preparing);
        final long start = SystemClock.elapsedRealtime();
        executor.execute(() -> {
            try {
                summarizer = DemoConfig.createSummarizer(this);
                runOnUiThread(() -> {
                    double seconds = (SystemClock.elapsedRealtime() - start) / 1000.0;
                    summarizeButton.setEnabled(true);
                    statusView.setText(getString(R.string.status_ready, formatSeconds(seconds)));
                });
            } catch (SummarizerUnavailableException e) {
                runOnUiThread(() -> {
                    summarizeButton.setEnabled(true);
                    statusView.setText(e.getMessage());
                });
            } catch (Throwable t) {
                runOnUiThread(() -> {
                    summarizeButton.setEnabled(true);
                    statusView.setText(R.string.error_unexpected);
                });
            }
        });
    }

    private void summarize() {
        if (summarizer == null) {
            prepareSummarizer();
            return;
        }
        String description = descriptionInput.getText().toString().trim();
        if (description.isEmpty()) {
            statusView.setText(R.string.error_empty_input);
            return;
        }
        summarizeButton.setEnabled(false);
        statusView.setText(R.string.status_working);
        resultView.setText("");
        timeView.setText("");
        final long start = SystemClock.elapsedRealtime();
        executor.execute(() -> {
            try {
                SummaryResult result = summarizer.summarize(description);
                runOnUiThread(() -> {
                    double seconds = (SystemClock.elapsedRealtime() - start) / 1000.0;
                    summarizeButton.setEnabled(true);
                    statusView.setText(R.string.status_done);
                    resultView.setText(result.getSummary());
                    timeView.setText(getString(R.string.answer_time, formatSeconds(seconds)));
                });
            } catch (SummarizerUnavailableException e) {
                runOnUiThread(() -> {
                    summarizeButton.setEnabled(true);
                    statusView.setText(e.getMessage());
                });
            } catch (Throwable t) {
                runOnUiThread(() -> {
                    summarizeButton.setEnabled(true);
                    statusView.setText(R.string.error_unexpected);
                });
            }
        });
    }

    private void insertText(String text) {
        descriptionInput.setText(text);
        descriptionInput.setSelection(text.length());
        statusView.setText("");
        resultView.setText("");
        timeView.setText("");
    }

    private static String formatSeconds(double seconds) {
        return String.format(Locale.US, "%.1f", seconds);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdownNow();
        if (summarizer instanceof AutoCloseable) {
            try {
                ((AutoCloseable) summarizer).close();
            } catch (Exception ignored) {
                // The demo screen is closing; a failed release must not crash the app.
            }
        }
    }
}
