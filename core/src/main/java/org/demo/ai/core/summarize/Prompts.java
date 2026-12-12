package org.demo.ai.core.summarize;

/** The request sent to the model: one fixed instruction plus one description. */
public final class Prompts {
    /** The fixed instruction sent with every description. The app never changes it. */
    public static final String INSTRUCTION =
            "Кратко перескажи описание фильма по-русски в одном или двух предложениях. "
                    + "Сохрани главные факты. Используй только сведения из описания.";

    private Prompts() {
    }

    /** Builds the full prompt for one description. */
    public static String summary(String description) {
        return INSTRUCTION + "\n\n" + description;
    }
}
