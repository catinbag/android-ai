# Checks by running

Checks for the on-device AI demo (lecture 8, stages 0–4). The instructor runs
each check and reports the result; it is recorded in the last column. Until then
a check is **pending**. Note the device model, Android version, and the run
configuration with each reported result.

## Prerequisites

- Physical device only: the MediaPipe LLM Inference API does not fully support
  emulators.
- The model file is pushed before the lecture:

  ```
  adb shell mkdir -p /data/local/tmp/llm/
  adb push Qwen2.5-0.5B-Instruct_multi-prefill-seq_q8_ekv1280.task /data/local/tmp/llm/
  adb shell chmod 644 /data/local/tmp/llm/*.task
  ```

- Kill the app process before every cold-start check (clearing it from recents
  is not enough):

  ```
  adb shell am force-stop org.demo.androidai
  ```

- Model: `Qwen2.5-0.5B-Instruct` (`.task`, 547 MB, Apache-2.0,
  litert-community). Library: `com.google.mediapipe:tasks-genai:0.10.21`
  (newest version with Java 8 bytecode; the classroom javac 17 rejects the
  Java 21 bytecode of 0.10.22+).
- Build: `./gradlew :app:installDebug` on AGP 8.1.1, Gradle 8.1, JDK 17,
  compileSdk/targetSdk 34.

## Device record (code brief, "results of the trial run")

| What to record | Result |
|---|---|
| Device, Android version, CPU, RAM, free space | pending |
| Model and library versions, model format and size | pending |
| Model file on the device (`adb shell ls -l /data/local/tmp/llm/`) | pending |
| Language of the example (Java), build result | pending |
| Model preparation: download, push, first app start | pending |

## Checks

| № | Stage | Check | How | Result |
|---|---|---|---|---|
| C1 | 0 | Install and preparation time | Run configuration `app`: the screen opens, the status shows «Модель готова (N.N с). Введите описание и нажмите „Пересказать“.». Record the preparation seconds — the lecture shows it separately | pending |
| C2 | 2 | Path of the request, «Радиомаяк» | Tap «Радиомаяк», then «Пересказать»: the status passes «Пересказываю…» → «Готово.», the summary is one or two sentences, Lena restores the signal before the ferry; «Время ответа: N.N с» appears | pending |
| C3 | 3 | Offline, first entry of «Ночной архив» | Disable Wi-Fi and mobile data; if the device gets network over Ethernet or USB tethering, disable that channel too. `adb shell am force-stop org.demo.androidai`, open the app, wait for «Модель готова». Tap «Ночной архив», «Пересказать»: the summary mentions Ilya and the duty worker saving the maps and is shorter than the source. Record the input, the summary, and the time | pending |
| C4 | 3 | Offline, new variant | Still without network. `adb shell am force-stop org.demo.androidai`, open the app again. Tap «Ночной архив», replace «карты» with «фотографии» in the text field, «Пересказать»: the summary says the photos are saved. Record the input, the summary, and the time | pending |
| C5 | 3 | Measurements, three pairs | Use «Радиомаяк» and identical generation settings. Before each pair: `adb shell am force-stop org.demo.androidai`, open the app, wait for the model. Then send the first request and a repeat request in the same process. Fill the table below. Every request starts with an empty history | pending |
| C6 | 4 | Responsive screen | During a request (C2 in flight) scroll the source text and turn the screen off and on: the UI reacts, no ANR dialog | pending |
| C7 | 4 | Unavailable model | `adb shell chmod 000 /data/local/tmp/llm/*.task`, `adb shell am force-stop org.demo.androidai`, reopen the app: the status shows «Не удалось загрузить модель из …» without a crash. Restore with `chmod 644`. The chmod way needs no rebuild; the brief's alternative — a missing path — works too (temporarily change the model path in `DemoConfig`) | pending |
| C8 | 4 | Empty input | Clear the text field, «Пересказать»: the status shows «Введите описание фильма.» without a crash | pending |
| C9 | 3 | Recording and shots | Record a successful offline run (network settings visible, new input, summary, time). Save screenshots of the input demo, the waiting state, and the error of C7. Record the local paths here | pending |

## Measurements for C5 («Радиомаяк», offline, seconds)

| Pair | Preparation before tap | First request, to full answer | Repeat request, to full answer |
|---|---:|---:|---:|
| 1 | | | |
| 2 | | | |
| 3 | | | |

The app measures from tap to the answer on screen. The model preparation time
is shown in the status before any tap. Streaming is not used, so there is no
"to first token" column.

## Demo-day limits and fallback

- After C5, fix the wait limit for the lecture here: N seconds after which the
  lecturer switches to the recording — pending.
- Fallback on any failure without network or over the limit: show the C9
  recording and the saved screenshots.

## New input variant for the lecture (C4, C9)

«Ночной архив» with one fact replaced, so the model has not seen this text:

> В городском архиве ночью прорывает трубу. Архивист Илья замечает воду у нижних полок. Грузовой лифт закрыт на ремонт. Илья переносит старые фотографии на второй этаж по лестнице вместе с дежурной и успевает убрать их до того, как вода доходит до стеллажа.

Expected summary: Ilya and the duty worker save the photographs from the water.
