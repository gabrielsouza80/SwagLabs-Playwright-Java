package com.playwright.java.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.options.WaitForSelectorState;

// isVisible() answers immediately and does not wait for the page to change.
// These helpers wait for the element and return false only after the timeout.
final class Waits {
    private static final double TIMEOUT_MS = 15_000;

    private Waits() {
    }

    static boolean visible(Locator locator) {
        return reaches(locator, WaitForSelectorState.VISIBLE);
    }

    static boolean hidden(Locator locator) {
        return reaches(locator, WaitForSelectorState.HIDDEN);
    }

    private static boolean reaches(Locator locator, WaitForSelectorState state) {
        try {
            locator.waitFor(new Locator.WaitForOptions().setState(state).setTimeout(TIMEOUT_MS));
            return true;
        } catch (TimeoutError error) {
            return false;
        }
    }
}
