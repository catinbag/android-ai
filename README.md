# Android AI

One task, three modules. The app summarizes a movie description with a local
LLM on the device. The screen shows the source text, the waiting state, the
summary, and the answer time. A missing or failing model produces a readable
message, not a crash. This is the demo app for lecture 8 (stages 0–4). After
the model is prepared, the app works offline.

## Modules

| Module | What it shows |
|---|---|
| `core` | Pure Java. `MovieDescription`, two ready texts (`DemoTexts`), the fixed instruction and prompt builder (`Prompts`), the `Summarizer` contract, `SummaryResult`, `SummarizerUnavailableException`, `StubSummarizer`, JUnit tests |
| `ai` | Android library. `MediaPipeSummarizer`: MediaPipe LLM Inference (`tasks-genai`) behind the `Summarizer` contract; the Qwen2.5 chat template (`QwenChatTemplate`); a JUnit test for the template |
| `app` | The demo screen: insert buttons for the ready texts, an editable description, «Пересказать», waiting status, summary, click-to-answer time. `DemoConfig` picks the implementation in one place |

Dependencies: `app` → `core`, `ai`; `ai` → `core`. No cycles. `core` has no
Android imports.

## Entry points

| What | Where |
|---|---|
| The screen | `app/src/main/java/org/demo/androidai/MainActivity.java` |
| Implementation switch (stub vs real model) | `app/src/main/java/org/demo/androidai/DemoConfig.java`, `USE_STUB` |
| Model file path | `DemoConfig.java`, `MODEL_PATH` |
| The request path (instruction + description → template → model → screen) | `Prompts.summary()` → `QwenChatTemplate.userPrompt()` → `MediaPipeSummarizer.summarize()` → `MainActivity.summarize()` |

## Run

```
./gradlew :app:installDebug
```

The real model needs a file on the device (547 MB). Push commands and the
on-device checks are in `docs/checks.md`. The model runs on a physical device
only; the MediaPipe LLM Inference API does not fully support emulators.

For a screen check without the model, set `USE_STUB = true` in `DemoConfig`:
the stub answers after a 300 ms pause.

## Test

```
./gradlew :core:test :ai:testDebugUnitTest
```

The MediaPipe call itself has no unit tests; the trial run on a device covers
it (`docs/checks.md`, C1–C9).

## Requirements

- JDK 17, Gradle 7.5 (the wrapper), AGP 7.4.2, compileSdk/targetSdk 33, minSdk 26.
- Plugin and library versions are in `gradle/libs.versions.toml`. Java source
  level is 1.8 in all modules.
- Library: `com.google.mediapipe:tasks-genai:0.10.21` — the newest version with
  Java 8 bytecode. From 0.10.22 the classes are Java 21 bytecode, and javac 17
  rejects them.

## Notes

- Model: `Qwen2.5-0.5B-Instruct`, `.task`, 547 MB, Apache-2.0 (litert-community).
  Pushed to `/data/local/tmp/llm/` with `chmod 644`.
- One `LlmInference` instance per process; calls are sequential on one
  background thread. Preparation time is shown in the status before any tap.
- The pairing of tasks-genai 0.10.21 with this `.task` file is confirmed by the
  trial run, not by documentation.
- Not covered: streaming output, chat history, GPU backend, other model formats.
