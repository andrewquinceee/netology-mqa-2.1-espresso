package com.netology.tabbedapplication;

import android.view.View;

import androidx.annotation.StringRes;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.hamcrest.Matcher;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isSelected;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;

@RunWith(AndroidJUnit4.class)
public class TabSwitchingTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void switchesBetweenTabsAndShowsCorrectPage() {
        // Initial screen: both tabs exist, and TAB 1 is active.
        onView(tabWithText(R.string.tab_text_1))
                .check(matches(allOf(isDisplayed(), isSelected())));
        onView(tabWithText(R.string.tab_text_2))
                .check(matches(isDisplayed()));
        checkPage("Page: 1");

        // Select TAB 2 and verify the corresponding page.
        onView(tabWithText(R.string.tab_text_2)).perform(click());
        onView(tabWithText(R.string.tab_text_2))
                .check(matches(allOf(isDisplayed(), isSelected())));
        checkPage("Page: 2");

        // Additional check: navigate back to TAB 1.
        onView(tabWithText(R.string.tab_text_1)).perform(click());
        onView(tabWithText(R.string.tab_text_1))
                .check(matches(allOf(isDisplayed(), isSelected())));
        checkPage("Page: 1");
    }

    private static Matcher<View> tabWithText(@StringRes int title) {
        return allOf(withText(title), isDescendantOfA(withId(R.id.tabs)));
    }

    private static void checkPage(String expectedText) {
        onView(allOf(withId(R.id.section_label), withText(expectedText)))
                .check(matches(isDisplayed()));
    }
}
