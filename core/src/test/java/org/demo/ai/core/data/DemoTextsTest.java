package org.demo.ai.core.data;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import org.demo.ai.core.model.MovieDescription;
import org.junit.Test;

public class DemoTextsTest {

    @Test
    public void readyInputsComeInDemoOrder() {
        assertEquals("Радиомаяк", DemoTexts.all().get(0).getTitle());
        assertEquals("Ночной архив", DemoTexts.all().get(1).getTitle());
    }

    @Test
    public void textsAreNonBlank() {
        for (MovieDescription description : DemoTexts.all()) {
            assertFalse(description.getText().trim().isEmpty());
        }
    }

    @Test
    public void textsMatchTheSourceTexts() {
        assertEquals("После шторма радиомаяк на острове перестал работать. "
                        + "Техник Лена приезжает проверить повреждения. "
                        + "В машинном зале вода, и старый генератор не запускается. "
                        + "Лена берёт запасной аккумулятор у смотрителя и восстанавливает сигнал до подхода ночного парома.",
                DemoTexts.RADIO_BEACON.getText());
        assertEquals("В городском архиве ночью прорывает трубу. "
                        + "Архивист Илья замечает воду у нижних полок. "
                        + "Грузовой лифт закрыт на ремонт. "
                        + "Илья переносит старые карты на второй этаж по лестнице вместе с дежурной "
                        + "и успевает убрать их до того, как вода доходит до стеллажа.",
                DemoTexts.NIGHT_ARCHIVE.getText());
    }
}
