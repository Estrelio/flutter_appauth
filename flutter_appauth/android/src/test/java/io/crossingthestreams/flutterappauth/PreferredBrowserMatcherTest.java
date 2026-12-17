package io.crossingthestreams.flutterappauth;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import net.openid.appauth.browser.BrowserDescriptor;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PreferredBrowserMatcherTest {
  private static final String HUAWEI_BROWSER = "com.huawei.browser";
  private static final String FIREFOX = "org.mozilla.firefox";
  private static final String CHROME = "com.android.chrome";

  private static BrowserDescriptor browser(String packageName) {
    return new BrowserDescriptor(
        packageName, Collections.singleton("hash"), "1.0", true);
  }

  private final List<BrowserDescriptor> installedBrowsers =
      Arrays.asList(browser(FIREFOX), browser(HUAWEI_BROWSER));

  @Test
  public void matchesOnlyThePreferredBrowserWhenItIsInstalled() {
    PreferredBrowserMatcher matcher =
        PreferredBrowserMatcher.createForInstalledBrowsers(
            installedBrowsers, Collections.singletonList(HUAWEI_BROWSER));

    assertNotNull(matcher);
    assertTrue(matcher.matches(browser(HUAWEI_BROWSER)));
    assertFalse(matcher.matches(browser(FIREFOX)));
  }

  @Test
  public void ignoresPreferredPackagesThatAreNotInstalled() {
    PreferredBrowserMatcher matcher =
        PreferredBrowserMatcher.createForInstalledBrowsers(
            installedBrowsers, Arrays.asList(CHROME, HUAWEI_BROWSER));

    assertNotNull(matcher);
    assertTrue(matcher.matches(browser(HUAWEI_BROWSER)));
    assertFalse(matcher.matches(browser(CHROME)));
  }

  @Test
  public void fallsBackWhenNoPreferredBrowserIsInstalled() {
    assertNull(
        PreferredBrowserMatcher.createForInstalledBrowsers(
            Collections.singletonList(browser(FIREFOX)),
            Collections.singletonList(HUAWEI_BROWSER)));
  }

  @Test
  public void fallsBackWhenNoBrowserIsInstalled() {
    assertNull(
        PreferredBrowserMatcher.createForInstalledBrowsers(
            Collections.<BrowserDescriptor>emptyList(),
            Collections.singletonList(HUAWEI_BROWSER)));
  }

  @Test
  public void fallsBackWhenNothingIsPreferred() {
    assertNull(PreferredBrowserMatcher.createForInstalledBrowsers(installedBrowsers, null));
    assertNull(
        PreferredBrowserMatcher.createForInstalledBrowsers(
            installedBrowsers, Collections.<String>emptyList()));
  }
}
