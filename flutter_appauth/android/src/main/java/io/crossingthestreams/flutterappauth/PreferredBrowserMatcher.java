package io.crossingthestreams.flutterappauth;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import net.openid.appauth.browser.BrowserDescriptor;
import net.openid.appauth.browser.BrowserMatcher;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Matches only the browsers whose package name is one of the preferred ones. */
final class PreferredBrowserMatcher implements BrowserMatcher {
  private final Set<String> packageNames;

  private PreferredBrowserMatcher(Set<String> packageNames) {
    this.packageNames = packageNames;
  }

  /**
   * Returns a matcher for the preferred packages that are among the installed browsers, or null
   * when none of them is, so that the caller keeps AppAuth's own browser selection.
   */
  @Nullable
  static PreferredBrowserMatcher createForInstalledBrowsers(
      @NonNull List<BrowserDescriptor> installedBrowsers,
      @Nullable List<String> preferredPackages) {
    if (preferredPackages == null || preferredPackages.isEmpty()) {
      return null;
    }
    Set<String> installedPreferredPackages = new HashSet<>();
    for (BrowserDescriptor browser : installedBrowsers) {
      if (preferredPackages.contains(browser.packageName)) {
        installedPreferredPackages.add(browser.packageName);
      }
    }
    if (installedPreferredPackages.isEmpty()) {
      return null;
    }
    return new PreferredBrowserMatcher(installedPreferredPackages);
  }

  @Override
  public boolean matches(@NonNull BrowserDescriptor descriptor) {
    return packageNames.contains(descriptor.packageName);
  }
}
