import 'external_user_agent.dart';

mixin AuthorizationParameters {
  /// Hint to the Authorization Server about the login identifier the End-User
  /// might use to log in.
  String? loginHint;

  /// List of ASCII string values that specifies whether the Authorization
  /// Server prompts the End-User for reauthentication and consent.
  List<String>? promptValues;

  /// Specifies the external user-agent to use.
  ExternalUserAgent? externalUserAgent;

  /// Specifies the response mode to use.
  String? responseMode;

  /// Android package names of the browsers to prefer for this request.
  ///
  /// On Android, when one of these packages is an installed and enabled browser
  /// that can handle the request, AppAuth uses it. Otherwise AppAuth's normal
  /// browser selection applies, so the request never fails because none of
  /// the packages is installed. This property is ignored on iOS and macOS.
  List<String>? preferredBrowserPackages;
}
