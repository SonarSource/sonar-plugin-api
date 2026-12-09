# Changelog

## 14.5
* Introduce the API for decision-model rules (experimental, `@Beta`):
  * Introduce `org.sonar.api.batch.sensor.decision.NewIssueCandidate`
  * Introduce `org.sonar.api.batch.sensor.SensorContext.newOptionalIssueCandidate()` and `newRequiredIssueCandidate()`. Engines that do not support decisions report optional candidates as ordinary issues and drop required ones.
  * Introduce `org.sonar.api.batch.rule.decision.DecisionRulesDefinition`, the scanner-side extension point that declares the decision specifications of rules. Engines that do not support decisions ignore it.
* Introduce `org.sonar.api.batch.sensor.SensorContext.tenantId()`: the stable ID of the tenant being analyzed, the organization UUID on SonarQube Cloud and the server ID on SonarQube Server.
* Introduce `org.sonar.api.batch.sensor.SensorContext.tenantNclocByLanguage(String)`: the number of lines of code of a language declared by the plugin, across the organization on SonarQube Cloud or the instance on SonarQube Server.

## 14.4
* Add `DEFERRED_ISSUES_KEY`, `DEFERRED_ISSUES`, `NEW_DEFERRED_ISSUES_KEY` and `NEW_DEFERRED_ISSUES` to `org.sonar.api.measures.CoreMetrics`. The metrics count deferred issues on overall and new code.
* `CoreMetrics.getMetrics()` now includes `deferred_issues` and `new_deferred_issues`. Platforms registering core metrics reserve these keys; plugins must not declare metrics with the same keys.

## 14.3
* Add `org.sonar.api.issue.IssueStatus.DEFERRED` enum value and map `RESOLVED` with resolution `DEFERRED` to it.
* Add `org.sonar.api.issue.Issue.RESOLUTION_DEFERRED` constant (deprecated immediately), without changing `Issue.RESOLUTIONS`.

## 14.2
* Deprecate `org.sonar.api.platform.Server.getStartedAt()`. There is no replacement.
* Deprecate `org.sonar.api.CoreProperties.SERVER_STARTTIME`. There is no replacement.
* Introduce host platform and static resource fetching APIs (experimental, `@Beta`):
  * Introduce `org.sonar.api.scanner.HostPlatform`, `org.sonar.api.scanner.Os` and `org.sonar.api.scanner.Arch`
  * Introduce `org.sonar.api.batch.sensor.SensorContext.hostPlatform()`
  * Introduce `org.sonar.api.scanner.ResourceFetcher`

## 14.1
* Add `WebService.Action.contentType()` to read the response content type set on an action.
* Add `WebService.NewAction.setContentType(Response.ContentType)` and deprecate `setContentType(Enum)`.
* Remove deprecation on `org.sonar.api.issue.IssueStatus.CONFIRMED`.

## 14.0
* Upgrade the provided `slf4j-api` from 1.7.30 to 2.0.18.
* Raise the minimum required Java version from 11 to 17.
* Upgrade JUnit from 5.x to 6.x for consumers using the test-fixtures module.

## 13.11
* Add MQR mode metrics for worst issue severity for overall code to `org.sonar.api.measures.CoreMetrics`:
  * `RELIABILITY_ISSUE_SEVERITY`, `SECURITY_ISSUE_SEVERITY`, `MAINTAINABILITY_ISSUE_SEVERITY`
* Add the MQR issues count flat metrics to `org.sonar.api.measures.CoreMetrics`:
  * `SOFTWARE_QUALITY_MAINTAINABILITY_ISSUES`, `SOFTWARE_QUALITY_RELIABILITY_ISSUES`, `SOFTWARE_QUALITY_SECURITY_ISSUES`
  * `NEW_SOFTWARE_QUALITY_MAINTAINABILITY_ISSUES`, `NEW_SOFTWARE_QUALITY_RELIABILITY_ISSUES`, `NEW_SOFTWARE_QUALITY_SECURITY_ISSUES`

## 13.10
* Add the `NEW_NCLOC` metric to `org.sonar.api.measures.CoreMetrics`.

## 13.8
* New public API `PropertyDefinition.create(Property)` to create properties from a `@Property` annotations

## 13.6
* Deprecate `org.sonar.api.config.PropertyDefinitions`. Use `PropertyDefinition.builder(String)` to declare properties instead.
* Add severity metric keys to `org.sonar.api.measures.CoreMetrics`:
  * MQR mode: `NEW_RELIABILITY_ISSUE_SEVERITY_KEY`, `NEW_SECURITY_ISSUE_SEVERITY_KEY`, `NEW_MAINTAINABILITY_ISSUE_SEVERITY_KEY`
  * Standard mode: `NEW_BUGS_SEVERITY_KEY`, `NEW_VULNERABILITIES_SEVERITY_KEY`, `NEW_CODE_SMELLS_SEVERITY_KEY`
* Add `org.sonar.api.measures.SeverityValues` with integer constants for severity-based metric thresholds

## 13.5
* Introduce support for issue resolution from sensors:
  * Introduce `org.sonar.api.batch.sensor.issue.NewIssueResolution`
  * Introduce `org.sonar.api.batch.sensor.issue.IssueResolution`
  * Introduce `org.sonar.api.batch.sensor.SensorContext.newIssueResolution()`
  * Introduce `org.sonar.api.batch.sensor.internal.SensorStorage.store(IssueResolution)`

## 13.4
* Add `org.sonar.api.a3s.A3SContextCollector` (internal SonarSource usage)

## 13.3
* Introduce support for feature availability checks:
  * Introduce `org.sonar.api.batch.sensor.SensorContext.isFeatureAvailable`.
* Introduce new security standards for OWASP LLM Top 10 2025, OWASP Top 10 2025, ASVS 5, STIG ASD_V6, and MASVS 2

## 13.2
* Add `org.sonar.api.issue.IssueStatus.IN_SANDBOX` enum value
* Add `org.sonar.api.issue.Issue.STATUS_IN_SANDBOX` constant (deprecated immediately)

## 13.1
* Introduce support for internal tags on issues:
  * Introduce `org.sonar.api.batch.sensor.issue.Issue.internalTags()`
  * Introduce `org.sonar.api.batch.sensor.issue.NewIssue.addInternalTag(String tag)`
  * Introduce `org.sonar.api.batch.sensor.issue.NewIssue.addInternalTags(Collection<String> tags)`
  * Introduce `org.sonar.api.batch.sensor.issue.NewIssue.setInternalTags(@Nullable Collection<String> tags)`

## 13.0
* Remove deprecated complexity metrics:
  * `org.sonar.api.measures.CoreMetrics.FILE_COMPLEXITY`.
  * `org.sonar.api.measures.CoreMetrics.COMPLEXITY_IN_CLASSES`.
  * `org.sonar.api.measures.CoreMetrics.CLASS_COMPLEXITY`.
  * `org.sonar.api.measures.CoreMetrics.COMPLEXITY_IN_FUNCTIONS`.
  * `org.sonar.api.measures.CoreMetrics.FUNCTION_COMPLEXITY`.
  * `org.sonar.api.measures.CoreMetrics.FUNCTION_COMPLEXITY_DISTRIBUTION`. 
  * `org.sonar.api.measures.CoreMetrics.FILE_COMPLEXITY_DISTRIBUTION`.

## 12.0
* Introduced support for hidden file analysis:
  * Introduce `org.sonar.api.batch.fs.IndexedFile.isHidden`.
  * Introduce `org.sonar.api.batch.sensor.SensorDescriptor.processesHiddenFiles`.
* Remove `org.sonar.api.issue.DefaultTransitions.SET_AS_IN_REVIEW`.
* Remove `org.sonar.api.issue.DefaultTransitions.OPEN_AS_VULNERABILITY`.
* Remove `org.sonar.api.issue.Issue.STATUS_IN_REVIEW`.
* Remove `org.sonar.api.issue.Issue.attribute(String key)`.
* Remove `org.sonar.api.issue.Issue.attributes()`.

## 11.4
* Deprecate `org.sonar.api.issue.DefaultTransitions`
* Deprecate `org.sonar.api.web.UserRole`
* Remove deprecated extension points ~~`org.sonar.api.profiles.ProfileExporter`~~ and ~~`org.sonar.api.profiles.ProfileImporter`~~.
* Introduce new security standards for OWASP Mobile 2024

## 11.3
* Introduce `org.sonar.api.batch.sensor.SensorContext.addAnalysisData`.

## 11.2
* Standard Severity BLOCKER is now mapped to Software Quality Impact Severity BLOCKER
* Standard Severity INFO is now mapped to Software Quality Impact Severity INFO

## 11.1
* Remove deprecation on `status` values `TO_REVIEW`, `REVIEWED` and related usages
* Remove deprecation on `resolution` values `FIXED`, `SAFE`, `ACKNOWLEDGED` and related usages
* Indicate that `status` and `resolution` are not deprecated for hotspots

## 11.0
* Remove usage of `javax-servlet-api`:
  * Remove ~~`org.sonar.api.web.ServletFilter`~~
  * Remove ~~`javax.servlet.http.HttpServletRequest`~~
  * Remove ~~`javax.servlet.http.HttpServletResponse`~~

## 10.14

* Remove deprecation on `org.sonar.api.rules.RuleType`, `org.sonar.api.batch.rule.Severity`, `org.sonar.api.rule.Severity` and related usages.
* Remove deprecation on `org.sonar.api.server.rule.internal.ImpactMapper` and `org.sonar.api.server.rule.RuleTagsToTypeConverter`.
* Remove deprecation on metrics `org.sonar.api.measures.CoreMetrics.BLOCKER_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.CRITICAL_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.MAJOR_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.MINOR_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.INFO_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.NEW_BLOCKER_VIOLATIONS`, , `org.sonar.api.measures.CoreMetrics.NEW_CRITICAL_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.NEW_MAJOR_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.NEW_MINOR_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.NEW_INFO_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.CODE_SMELLS`, `org.sonar.api.measures.CoreMetrics.NEW_CODE_SMELLS`, `org.sonar.api.measures.CoreMetrics.BUGS`, `org.sonar.api.measures.CoreMetrics.NEW_BUGS`, `org.sonar.api.measures.CoreMetrics.VULNERABILITIES`, `org.sonar.api.measures.CoreMetrics.NEW_VULNERABILITIES`.
* Deprecate `org.sonar.api.server.rule.internal.ImpactMapper.convertToDeprecatedSeverity`. Use `org.sonar.api.server.rule.internal.ImpactMapper.convertToRuleSeverity` instead.

## 10.13
* Deprecate `org.sonar.api.resources.Qualifiers` and `org.sonar.api.resources.Scopes`
* Add a specialized `ConfigScope` enum on `org.sonar.api.config.PropertyDefinition`, and provide replacements for all `onQualifiers` methods accordingly
* Change the name of `high_impact_accepted_issues` to `Blocker and High Severity Accepted Issues`
* Deprecate metrics `org.sonar.api.measures.CoreMetrics.RELIABILITY_ISSUES`, `org.sonar.api.measures.CoreMetrics.MAINTAINABILITY_ISSUES`, `org.sonar.api.measures.CoreMetrics.SECURITY_ISSUES`, `org.sonar.api.measures.CoreMetrics.NEW_RELIABILITY_ISSUES`, `org.sonar.api.measures.CoreMetrics.NEW_MAINTAINABILITY_ISSUES` and `org.sonar.api.measures.CoreMetrics.NEW_SECURITY_ISSUES`  

## 10.11
* Introduce new impact severities `org.sonar.api.issue.impact.Severity.INFO` and `org.sonar.api.issue.impact.Severity.BLOCKER`

## 10.10
* Introduce `org.sonar.api.server.rule.RulesDefinition.addStig` to support STIG security standards

## 10.8

* Fixed an issue where WebService which was not meant to return any response still showed the warning in the logs when response example was not set.
* Introduce 'org.sonar.api.server.ws.WebService.NewAction.setContentType' for optionally setting a response type of Action.
* Replace internal library `commons-lang:commons-lang` by `org.apache.commons:commons-lang3`.
* Do not throw an exception when a rule parameter is not known in `org.sonar.api.batch.rule.Checks`

## 10.7

* Change domain of metrics `org.sonar.api.measures.CoreMetrics.SECURITY_ISSUES`, `org.sonar.api.measures.CoreMetrics.MAINTAINABILITY_ISSUES`, `org.sonar.api.measures.CoreMetrics.RELIABILITY_ISSUES`, `org.sonar.api.measures.CoreMetrics.NEW_SECURITY_ISSUES`, `org.sonar.api.measures.CoreMetrics.NEW_MAINTAINABILITY_ISSUES` and `org.sonar.api.measures.CoreMetrics.NEW_RELIABILITY_ISSUES` to `SECURITY`, `MAINTAINABILITY` and `RELIABILITY` domains instead of `ISSUES` domain.
* Add new metrics `org.sonar.api.measures.CoreMetrics.NEW_SECURITY_ISSUES`, `org.sonar.api.measures.CoreMetrics.NEW_MAINTAINABILITY_ISSUES` and `org.sonar.api.measures.CoreMetrics.NEW_RELIABILITY_ISSUES`.
* Deprecate metrics `org.sonar.api.measures.CoreMetrics.BLOCKER_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.CRITICAL_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.MAJOR_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.MINOR_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.INFO_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.NEW_BLOCKER_VIOLATIONS`, , `org.sonar.api.measures.CoreMetrics.NEW_CRITICAL_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.NEW_MAJOR_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.NEW_MINOR_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.NEW_INFO_VIOLATIONS`, `org.sonar.api.measures.CoreMetrics.CODE_SMELLS`, `org.sonar.api.measures.CoreMetrics.NEW_CODE_SMELLS`, `org.sonar.api.measures.CoreMetrics.BUGS`, `org.sonar.api.measures.CoreMetrics.NEW_BUGS`, `org.sonar.api.measures.CoreMetrics.VULNERABILITIES`, `org.sonar.api.measures.CoreMetrics.NEW_VULNERABILITIES`.  Use `org.sonar.api.measures.CoreMetrics.SECURITY_ISSUES`, `org.sonar.api.measures.CoreMetrics.MAINTAINABILITY_ISSUES` and `org.sonar.api.measures.CoreMetrics.RELIABILITY_ISSUES` instead.

## 10.6

* Deprecate metric `org.sonar.api.measures.CoreMetrics.HIGH_IMPACT_ACCEPTED_ISSUES`.
* Add new metrics `org.sonar.api.measures.CoreMetrics.SECURITY_ISSUES`, `org.sonar.api.measures.CoreMetrics.MAINTAINABILITY_ISSUES` and `org.sonar.api.measures.CoreMetrics.RELIABILITY_ISSUES`.

## 10.5

* Introduce `org.sonar.api.issue.IssueStatus` to simplify `status` and `resolution` on issues.
* Deprecate `org.sonar.api.ce.measure.Issue.status()` and `org.sonar.api.ce.measure.Issue.resolution()`. Use `org.sonar.api.ce.measure.Issue.issueStatus()` method instead.
* Deprecate `org.sonar.api.issue.Issue.status()` and `org.sonar.api.issue.Issue.resolution()`. No replacement.
* Deprecate `STATUS_OPEN`, `STATUS_CONFIRMED`, `STATUS_REOPENED`, `STATUS_RESOLVED`, `STATUS_CLOSED`,
  `RESOLUTION_FIXED`, `RESOLUTION_FALSE_POSITIVE`, `RESOLUTION_REMOVED`, `RESOLUTION_WONT_FIX`, use `org.sonar.api.issue.IssueStatus` enum instead
* Deprecate `RESOLUTION_SAFE`, `RESOLUTION_ACKNOWLEDGED`, `STATUS_TO_REVIEW`, `STATUS_REVIEWED`. No replacement.
* Deprecate `org.sonar.api.measures.CoreMetrics.REOPENED_ISSUES`, `org.sonar.api.measures.CoreMetrics.OPEN_ISSUES`. Use `org.sonar.api.measures.CoreMetrics.VIOLATIONS` instead.
* Deprecate `org.sonar.api.measures.CoreMetrics.CONFIRMED_ISSUES`. No replacement.

## 10.4

* Add new metrics `org.sonar.api.measures.CoreMetrics.NEW_ACCEPTED_ISSUES` and `org.sonar.api.measures.CoreMetrics.HIGH_IMPACT_ACCEPTED_ISSUES`.
* Add new metric `org.sonar.api.measures.CoreMetrics.PULL_REQUEST_FIXED_ISSUES` to represent issues that would be fixed by the pull request.
* Fixed misleading javadoc of `org.sonar.api.config.Configuration` to make it clear that at Compute Engine level project configuration is not provided.
* Deprecate `org.sonar.api.issue.DefaultTransitions.UNCOMFIRM`. There is no replacement as `org.sonar.api.issue.DefaultTransitions.CONFIRM` is subject to removal in the future.
* Deprecate `org.sonar.api.issue.DefaultTransitions.CONFIRM`. Use `org.sonar.api.issue.DefaultTransitions.ACCEPT` instead.

## 10.3

* Deprecate `org.sonar.api.measures.CoreMetrics.WONT_FIX_ISSUES` metric and related key.
* Introduce `org.sonar.api.measures.CoreMetrics.ACCEPTED_ISSUES` which effectively replaces `org.sonar.api.measures.CoreMetrics.WONT_FIX_ISSUES`
* Introduce `org.sonar.api.issue.DefaultTransitions.ACCEPT` which effectively replaces `org.sonar.api.issue.DefaultTransitions.WONT_FIX`.
* Deprecate `org.sonar.api.issue.DefaultTransitions.WONT_FIX`. Use `org.sonar.api.issue.DefaultTransitions.ACCEPT` instead.

## 10.2

* Introduce email property type: `org.sonar.api.PropertyType.EMAIL`

## 10.1

* Remove @Beta Code Characteristics `org.sonar.api.code.CodeCharacteristic`
* Introduce `org.sonar.api.issue.impact.SoftwareQuality` and `org.sonar.api.issue.impact.Severity` to define impacts of rules and issues
* Introduce `org.sonar.api.rules.CleanCodeAttribute` to define clean code attribute on rules.
* Deprecate `org.sonar.api.rules.RuleType`, `org.sonar.api.batch.rule.Severity` and `org.sonar.api.rule.Severity`. Use impacts with `org.sonar.api.issue.impact.SoftwareQuality` and `org.sonar.api.issue.impact.Severity` instead
* Deprecate `org.sonar.api.server.rule.RuleTagsToTypeConverter`

## 10.0

* Moved out tester classes to the dedicated test-fixtures artifact
* Remove `org.sonar.api.SonarQubeVersion`.
* Deprecate `org.sonar.api.Plugin.Context.getSonarQubeVersion()`. The name is confusing: the API version is different from the SonarQube version since the extraction. Use `org.sonar.api.SonarRuntime.getApiVersion()` instead.
* Remove `org.sonar.api.SonarPlugin`. Use `org.sonar.api.Plugin` instead
* Remove `org.sonar.api.SonarQubeVersion`. No replacement
* Remove `org.sonar.api.security.LoginPasswordAuthenticator` and `org.sonar.api.CoreProperties.CORE_AUTHENTICATOR_CLASS`.
  Use `org.sonar.api.security.Authenticator` instead. Make `org.sonar.api.security.SecurityRealm.doGetAuthenticator()` abstract
* Remove `org.sonar.api.web.UserRole.VIEWER`. Use `org.sonar.api.web.UserRole.USER` instead
* Remove `org.sonar.api.measures.Metric` constructors. Use `org.sonar.api.measures.Metric.Builder.create` instead
* Remove `org.sonar.api.rules.Rule` constructors. Use the `org.sonar.api.rules.Rule.create()` methods instead
* Remove `org.sonar.api.rules.RuleParam` constructors. Use the `org.sonar.api.rules.Rule.createParameter()` methods instead
* Remove `org.sonar.api.rules.AnnotationRuleParser`. Use `org.sonar.api.server.rule.RulesDefinitionAnnotationLoader` instead
* Remove `org.sonar.api.PropertyType.METRIC`, `org.sonar.api.PropertyType.METRIC_LEVEL`, `org.sonar.api.PropertyType.LICENSE`
  and `org.sonar.api.PropertyType.LONG`. There is no replacement as those settings are not used anymore
* Remove `org.sonar.api.profiles.XMLProfileSerializer` and `org.sonar.api.profiles.XMLProfileParser`. No replacement
* Remove `org.sonar.api.utils.ZipUtils.ZipEntryFilter`. Use `java.util.function.Predicate<ZipEntry>` instead
* Remove `org.sonar.api.Property.propertySetKey()`. No replacement
* Remove `org.sonar.api.platform.Server.isSecured()`. Use `org.sonar.api.server.http.HttpRequest.isSecure()` instead
* Remove `org.sonar.api.resources.ResourceType.Builder.availableForFilters()`.
  Use `org.sonar.api.resources.ResourceType.Builder.setProperty(java.lang.String, java.lang.String)` instead
* Remove `org.sonar.api.ce.posttask.QualityGate.Condition.getWarningThreshold()`
  and `org.sonar.api.ce.posttask.QualityGate.Condition.isOnLeakPeriod()`. No replacement
* Remove `org.sonar.api.ce.posttask.QualityGate.Operator.EQUALS` and `org.sonar.api.ce.posttask.QualityGate.Operator.NOT_EQUALS`. No
  replacement
* Remove `org.sonar.api.ce.posttask.QualityGate.EvaluationStatus.WARN`. No replacement
* Remove `org.sonar.api.ce.posttask.QualityGate.Status.WARN`. No replacement
* Remove `org.sonar.api.measures.Metric.Level.WARN`. No replacement
* Remove `org.sonar.api.measures.CoreMetrics.DOMAIN_DUPLICATION`. Use `org.sonar.api.measures.CoreMetrics.DOMAIN_DUPLICATIONS` instead
* Remove `org.sonar.api.measures.CoreMetrics.DIRECTORIES_KEY` and `org.sonar.api.measures.CoreMetrics.DIRECTORIES`. No replacement
* Remove `org.sonar.api.utils.HttpDownloader.TIMEOUT_MILLISECONDS`.
  Use `org.sonar.api.utils.HttpDownloader.DEFAULT_READ_TIMEOUT_IN_MILLISECONDS`
  or `org.sonar.api.utils.HttpDownloader.DEFAULT_CONNECT_TIMEOUT_IN_MILLISECONDS` instead
* Remove `org.sonar.api.resources.Qualifiers.LIBRARY`. No replacement
* Remove `org.sonar.api.resources.Scopes.PROGRAM_UNIT` and `org.sonar.api.resources.Scopes.BLOCK_UNIT`. No replacement
* Remove `org.sonar.api.CoreProperties.CORE_AUTHENTICATOR_CREATE_USERS`, `org.sonar.api.CoreProperties.CORE_AUTHENTICATOR_UPDATE_USER_ATTRIBUTES`, `org.sonar.api.CoreProperties.CORE_AUTHENTICATOR_REALM`,
`org.sonar.api.CoreProperties.LINKS_SOURCES_DEV` and `org.sonar.api.CoreProperties.CORE_AUTHENTICATOR_IGNORE_STARTUP_FAILURE`. No replacement
* Remove `org.sonar.api.issue.IssueComment` and `org.sonar.api.issue.Issue.comments()`. No replacement
* Remove `org.sonar.api.batch.rule.Rules`. No replacement
* Remove `org.sonar.api.notifications.NotificationChannel` and `org.sonar.api.notifications.Notification`. No replacement
* Remove `org.sonar.api.scan.filesystem.PathResolver.RelativePath` and `org.sonar.api.scan.filesystem.PathResolver.relativePath(java.util.Collection<java.io.File>, java.io.File)`. No replacement
* Remove `org.sonar.api.platform.Server.getPermanentServerId()`. Use `org.sonar.api.platform.Server.getId()` instead
* Remove `org.sonar.api.rules.RulePriority.valueOfString(String)`. Use `org.sonar.api.rules.RulePriority.valueOf(String)` instead
* Deprecate `org.sonar.api.Plugin.Context.getSonarQubeVersion()`. The name is confusing: the API version is different from the SonarQube
  version since the extraction. Use `org.sonar.api.SonarRuntime.getApiVersion()` instead.

## 9.17

* Introduce `org.sonar.api.batch.sensor.issue.NewIssue.setCodeVariants(Iterable<String>)` for analyzers to contribute issues for given variants (e.g. different target platforms)
* Introduce 'org.sonar.api.issue.Issue.codeVariants()' 
* Improvements on `org.sonar.api.testfixtures.log.LogTester`:
  * intercepts logged exceptions
  * thread-safe

## 9.16

* Extension point `org.sonar.api.resources.Language` now supports `filenamePatterns` to detect files' language based on more complex filename patterns than only filename extensions.
* Usage of `javax-servlet-api` is now deprecated in favor of custom, framework-agnostic API:
  * Replace ~~`org.sonar.api.web.ServletFilter`~~ by `org.sonar.api.server.web.HttpFilter`
  * Replace ~~`javax.servlet.http.HttpServletRequest`~~ by `org.sonar.api.server.http.HttpRequest`
  * Replace ~~`javax.servlet.http.HttpServletResponse`~~ by `org.sonar.api.server.http.HttpResponse`
  * Other added classes: `org.sonar.api.web.FilterChain`, `org.sonar.api.web.UrlPattern` and `org.sonar.api.server.http.Cookie`

## 9.15

* `org.sonar.api.utils.log.Loggers` and `org.sonar.api.utils.log.Logger` are now deprecated in favor of the direct use of [SLF4J](https://www.slf4j.org/):
  * Replace ~~`org.sonar.api.utils.log.Loggers`~~ by `org.slf4j.LoggerFactory`
  * Replace ~~`org.sonar.api.utils.log.Logger`~~ by `org.slf4j.Logger`
* Utility classes used to test logs have been moved to a separate artifact `org.sonarsource.api.plugin:sonar-plugin-api-test-fixtures` and moved to a new package:
  *  `org.sonar.api.utils.log.LogTester` &rarr; `org.sonar.api.testfixtures.log.LogTester`
  *  `org.sonar.api.utils.log.LogTesterJUnit5` &rarr; `org.sonar.api.testfixtures.log.LogTesterJUnit5`
* **Breaking change for tests**: the default log level when using `LogTester` is now `INFO`. This is consistent with the default behavior of Sonar products. If you want to assert `DEBUG` or `TRACE` logs in your tests, you should first change the log level by using for example `logTester.setLevel(Level.DEBUG)`.

## 9.14

* Properties `sonar.tests.inclusions` and `sonar.tests.exclusions` added to `org.sonar.api.CoreProperties` as alias for `sonar.test.inclusions` and `sonar.test.exclusion`

# 9.13

* Support for plugins to add messages to issue locations with formatting:
  * Added interface `org.sonar.api.batch.sensor.issue.MessageFormatting`
  * Added interface `org.sonar.api.batch.sensor.issue.NewMessageFormatting`
  * Added method `org.sonar.api.batch.sensor.issue.IssueLocation.messageFormattings()` 
  * Added method `org.sonar.api.batch.sensor.issue.NewIssueLocation.message(String, List<NewMessageFormatting>)`
  * Added method `org.sonar.api.batch.sensor.issue.NewIssueLocation.newMessageFormatting`
* Support for plugins to add quick fixes to issues:
  * Added interface `org.sonar.api.batch.sensor.issue.fix.InputFileEdit`
  * Added interface `org.sonar.api.batch.sensor.issue.fix.NewInputFileEdit`
  * Added interface `org.sonar.api.batch.sensor.issue.fix.NewQuickFix`
  * Added interface `org.sonar.api.batch.sensor.issue.fix.NewTextEdit`
  * Added interface `org.sonar.api.batch.sensor.issue.fix.QuickFix`
  * Added interface `org.sonar.api.batch.sensor.issue.fix.TextEdit`
  * Added method `org.sonar.api.batch.sensor.issue.Issue.quickFixes()`
  * Added method `org.sonar.api.batch.sensor.issue.NewIssue.newQuickFix()`
  * Added method `org.sonar.api.batch.sensor.issue.NewIssue.addQuickFix(NewQuickFix)`

## 9.12

* Added a new property type: `org.sonar.api.PropertyType.FORMATTED_TEXT`
