# ДЗ №8. Автоматизация тестирования мобильных приложений

Артемьев Андрей, Нетология.

Исходный проект: [hw_app, ветка mqa-video](https://gitverse.ru/netology/mqa-homeworks/content/mqa-video/2.1%20auto/hw_app).

## Тестируемая функциональность

Переключение между вкладками приложения TabbedApplication.

| Шаг | Действие | Ожидаемый результат |
| :-- | :-- | :-- |
| 1 | Запустить приложение | Обе вкладки отображаются; TAB 1 активна; видно Page: 1 |
| 2 | Нажать TAB 2 | TAB 2 активна; видно Page: 2 |
| 3 | Нажать TAB 1 | TAB 1 активна; снова видно Page: 1 |

## Автотест Espresso

Класс: `app/src/androidTest/java/com/netology/tabbedapplication/TabSwitchingTest.java`.

Метод: `switchesBetweenTabsAndShowsCorrectPage`.

Тест использует ActivityScenarioRule, Espresso, проверки видимости текста и выбранной вкладки. Элементы ищутся по ресурсам оригинального приложения: tabs, section_label, tab_text_1 и tab_text_2. Код приложения не изменён.

Этот тест написан вручную по изученным исходникам как готовый дополнительный тест и образец для сверки с Espresso Test Recorder. Он не является записью Test Recorder; для выполнения требования задания нужно сохранить отдельно тест, записанный через Android Studio.

## Среда и запуск

* JDK 11, Gradle Wrapper 7.0.2, Android Gradle Plugin 7.0.3.
* Android SDK Platform 31, Build Tools 30.0.2.
* Эмулятор QA_Pixel (Android 14 / API 34, ARM64) или физическое Android-устройство.
* Android Studio: открыть корень проекта, выбрать JDK 11 для Gradle и указать расположение Android SDK.
* Файл local.properties является локальным и не публикуется.

Команды из корня проекта на macOS:

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 11)
chmod +x gradlew
./gradlew :app:assembleDebug
adb devices -l
./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.netology.tabbedapplication.TabSwitchingTest
```

Если подключено больше одного устройства, оставить только целевой эмулятор перед запуском. HTML-отчёт после прогона обычно расположен в `app/build/reports/androidTests/connected/`.

## Запись через Espresso Test Recorder

1. Открыть проект в Android Studio и дождаться успешной синхронизации Gradle.
2. Запустить эмулятор; отключить анимации устройства.
3. Открыть Run → Record Espresso Test, выбрать приложение и эмулятор.
4. На начальном экране добавить assertion для Page: 1 (точное соответствие текста). Проверить видимость обеих вкладок.
5. Нажать TAB 2 и добавить assertion для Page: 2.
6. Дополнительно нажать TAB 1 и добавить assertion для Page: 1.
7. Нажать Complete Recording, сохранить класс как TabSwitchingRecordedTest.
8. Запустить сгенерированный класс и проверить результат. Включить его в Git-репозиторий.

Фактические результаты ручной проверки, записи и запуска теста нужно подтвердить на эмуляторе. Успешный прогон заранее не заявляется.
