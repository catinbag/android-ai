package org.demo.ai.core.data;

import org.demo.ai.core.model.MovieDescription;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Ready-made inputs for the lecture: two fictional plots from the code brief. */
public final class DemoTexts {
    public static final MovieDescription RADIO_BEACON = new MovieDescription(
            "Радиомаяк",
            "После шторма радиомаяк на острове перестал работать. "
                    + "Техник Лена приезжает проверить повреждения. "
                    + "В машинном зале вода, и старый генератор не запускается. "
                    + "Лена берёт запасной аккумулятор у смотрителя и восстанавливает сигнал до подхода ночного парома.");

    public static final MovieDescription NIGHT_ARCHIVE = new MovieDescription(
            "Ночной архив",
            "В городском архиве ночью прорывает трубу. "
                    + "Архивист Илья замечает воду у нижних полок. "
                    + "Грузовой лифт закрыт на ремонт. "
                    + "Илья переносит старые карты на второй этаж по лестнице вместе с дежурной "
                    + "и успевает убрать их до того, как вода доходит до стеллажа.");

    private static final List<MovieDescription> ALL =
            Collections.unmodifiableList(Arrays.asList(RADIO_BEACON, NIGHT_ARCHIVE));

    private DemoTexts() {
    }

    /** Returns the ready-made inputs in demo order. */
    public static List<MovieDescription> all() {
        return ALL;
    }
}
