/*
 * Sonar Plugin API
 * Copyright (C) SonarSource Sàrl
 * mailto:info AT sonarsource DOT com
 *
 * This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 3 of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program; if not, write to the Free Software Foundation,
 * Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301, USA.
 */
package org.sonar.api.batch.sensor;

import java.io.InputStream;
import java.io.Serializable;
import java.util.Optional;
import java.util.OptionalLong;
import org.sonar.api.Beta;
import org.sonar.api.SonarRuntime;
import org.sonar.api.batch.fs.FileSystem;
import org.sonar.api.batch.fs.InputFile;
import org.sonar.api.batch.fs.InputModule;
import org.sonar.api.batch.rule.ActiveRules;
import org.sonar.api.batch.sensor.cache.ReadCache;
import org.sonar.api.batch.sensor.cache.WriteCache;
import org.sonar.api.batch.sensor.code.NewSignificantCode;
import org.sonar.api.batch.sensor.coverage.NewCoverage;
import org.sonar.api.batch.sensor.cpd.NewCpdTokens;
import org.sonar.api.batch.sensor.decision.NewIssueCandidate;
import org.sonar.api.batch.sensor.decision.internal.FallbackIssueCandidate;
import org.sonar.api.batch.sensor.error.NewAnalysisError;
import org.sonar.api.batch.sensor.highlighting.NewHighlighting;
import org.sonar.api.batch.sensor.issue.ExternalIssue;
import org.sonar.api.batch.sensor.issue.Issue;
import org.sonar.api.batch.sensor.issue.IssueResolution;
import org.sonar.api.batch.sensor.issue.NewExternalIssue;
import org.sonar.api.batch.sensor.issue.NewIssue;
import org.sonar.api.batch.sensor.issue.NewIssueResolution;
import org.sonar.api.batch.sensor.measure.Measure;
import org.sonar.api.batch.sensor.measure.NewMeasure;
import org.sonar.api.batch.sensor.rule.AdHocRule;
import org.sonar.api.batch.sensor.rule.NewAdHocRule;
import org.sonar.api.batch.sensor.symbol.NewSymbolTable;
import org.sonar.api.config.Configuration;
import org.sonar.api.config.Settings;
import org.sonar.api.scanner.HostPlatform;
import org.sonar.api.scanner.fs.InputProject;
import org.sonar.api.scanner.sensor.ProjectSensor;
import org.sonar.api.utils.Version;

/**
 * See {@link Sensor#execute(SensorContext)}
 * In order to write unit tests you can use SensorContextTester, available in sonar-plugin-api-impl
 * @since 5.1
 */
public interface SensorContext {

  /**
   * @deprecated since 6.5 use {@link #config()}
   */
  @Deprecated(since = "6.5")
  Settings settings();

  /**
   * Get settings of the project.
   * @since 6.5
   */
  Configuration config();

  /**
   * In some situations, there is no need to analyze unchanged files, as reported by {@link InputFile#status()} as {@link InputFile.Status#SAME},
   * and analyzers can skip reporting any data for those files.
   * Plugins should be prepared for the flag to be always false in the future.
   * @since 9.4
   */
  boolean canSkipUnchangedFiles();

  /**
   * Get filesystem of the project.
   */
  FileSystem fileSystem();

  /**
   * Get list of active rules.
   */
  ActiveRules activeRules();

  /**
   * @since 5.5
   * @deprecated since 7.6 modules are deprecated. Use {@link #project()} instead.
   * @throws UnsupportedOperationException for global {@link ProjectSensor}s
   */
  @Deprecated
  InputModule module();

  /**
   * The current project.
   * @since 7.6
   */
  InputProject project();

  /**
   * Version of API at runtime, not at compilation time. It's a shortcut on
   * {@code runtime().getApiVersion()} since 6.0.
   *
   * @see #runtime() since version 6.0.
   * @since 5.5
   * @deprecated since 10.0. The name is confusing: the API version is different from the SonarQube version since the extraction. Use the
   * advised replacement
   */
  @Deprecated(since = "10.0")
  Version getSonarQubeVersion();

  /**
   * Runtime information, mainly:
   * <ul>
   *   <li>to be able to have different behaviours between SonarQube and SonarLint</li>
   *   <li>to enable new features depending on version of API available at runtime</li>
   * </ul>
   * @since 6.0
   */
  SonarRuntime runtime();

  /**
   * Information about the machine running the Sensor, mainly to select the platform-specific flavour of a resource
   * to download through {@link org.sonar.api.scanner.ResourceFetcher}.
   * <p>
   * Implementations that do not provide this information, such as test doubles of this interface, return
   * {@link HostPlatform#UNKNOWN}. Sensors must handle that case, for example by skipping the platform-specific
   * feature.
   * </p>
   * This API is experimental and can be changed or dropped at any time.
   *
   * @return never {@code null}
   * @see org.sonar.api.SonarRuntime
   * @since 14.2
   */
  @Beta
  default HostPlatform hostPlatform() {
    return HostPlatform.UNKNOWN;
  }

  /**
   * Opaque and stable identifier of the tenant being analyzed, for example to bind a commercial licence to it.
   * <ul>
   *   <li>On SonarQube Cloud, it is the UUID of the organization. It is the same for all the projects of the organization,
   *   and it does not change when the organization key is renamed.</li>
   *   <li>On SonarQube Server, it is the server ID. It is stable for the life of the server database: it changes when the
   *   database is reset or migrated to a new server.</li>
   * </ul>
   * <p>
   * It is empty when the runtime does not provide it, for example on SonarQube for IDE, when the server has no ID, or with
   * test doubles of this interface. Sensors must handle that case. The format of the value is not part of the contract.
   * </p>
   *
   * @since 14.5
   */
  @Beta
  default Optional<String> tenantId() {
    return Optional.empty();
  }

  /**
   * Number of non-comment lines of code of a language across the tenant being analyzed, for example to enforce the
   * lines-of-code limit of a commercial licence. The tenant is the one identified by {@link #tenantId()}.
   * <p>
   * All the projects of the tenant count, public and private. Each project contributes its largest branch by total number
   * of lines of code:
   * </p>
   * <ul>
   *   <li>On SonarQube Cloud, its largest long-lived branch.</li>
   *   <li>On SonarQube Server, its largest branch, pull requests included.</li>
   * </ul>
   * <p>
   * It is 0 when the language has no lines of code in the tenant. It is empty when the value is unavailable: when the
   * language is not declared by the plugin (the plugin defines no {@link org.sonar.api.resources.Language} with that key),
   * when the value cannot be loaded, or when the runtime does not provide it, for example on SonarQube for IDE or with test
   * doubles of this interface. Sensors must handle that case.
   * </p>
   *
   * @param languageKey the key of the language
   * @since 14.5
   */
  @Beta
  default OptionalLong tenantNclocByLanguage(String languageKey) {
    return OptionalLong.empty();
  }

  /**
   * Test if a cancellation of the analysis was requested. Sensors should periodically test this flag
   * and gracefully stop if value is {@code true}. For example it could be tested between each processed file.
   * @since 6.0
   */
  boolean isCancelled();

  // ----------- MEASURES --------------

  /**
   * Fluent builder to create a new {@link Measure}. Don't forget to call {@link NewMeasure#save()} once all parameters are provided.
   */
  <G extends Serializable> NewMeasure<G> newMeasure();

  // ----------- ISSUES --------------

  /**
   * Fluent builder to create a new {@link Issue}. Don't forget to call {@link NewIssue#save()} once all parameters are provided.
   */
  NewIssue newIssue();

  /**
   * Fluent builder to create a new {@link ExternalIssue}. Don't forget to call {@link NewExternalIssue#save()} once all parameters are provided.
   * @since 7.2
   */
  NewExternalIssue newExternalIssue();

  /**
   * Fluent builder to create a new {@link AdHocRule}. Don't forget to call {@link NewAdHocRule#save()} once all parameters are provided.
   * @since 7.4
   */
  NewAdHocRule newAdHocRule();

  // ------------ HIGHLIGHTING ------------

  /**
   * Builder to define highlighting of a file. Don't forget to call {@link NewHighlighting#save()} once all elements are provided.
   */
  NewHighlighting newHighlighting();

  // ------------ SYMBOL TABLE ------------

  /**
   * Builder to define symbol table of a file. Don't forget to call {@link NewSymbolTable#save()} once all symbols are provided.
   * @since 5.6
   */
  NewSymbolTable newSymbolTable();

  // ------------ COVERAGE ------------

  /**
   * Builder to define coverage in a file.
   * Don't forget to call {@link NewCoverage#save()}.
   */
  NewCoverage newCoverage();

  // ------------ CPD ------------

  /**
   * Builder to define CPD tokens in a file.
   * Don't forget to call {@link NewCpdTokens#save()}.
   * @since 5.5
   */
  NewCpdTokens newCpdTokens();

  // ------------ ANALYSIS ERROR ------------

  /**
   * Builder to declare errors that happened while processing a source file.
   * Don't forget to call {@link NewAnalysisError#save()}.
   * @since 6.0
   */
  NewAnalysisError newAnalysisError();

  /**
   * Builder to declare which parts of the code is significant code. 
   * Ranges that are not reported as significant code will be ignored and won't be considered when calculating which lines were modified.
   *
   * If the significant code is not reported for a file, it is assumed that the entire file is significant code.
   *
   * @since 7.2
   */
  NewSignificantCode newSignificantCode();

  /**
   * Add a property to the scanner context. This context is available
   * in Compute Engine when processing the report.
   * <br/>
   * The properties starting with {@code "sonar.analysis."} are included to the
   * payload of webhooks.
   *
   * @throws IllegalArgumentException if key or value parameter is null
   * @see org.sonar.api.ce.posttask.PostProjectAnalysisTask.ProjectAnalysis#getScannerContext()
   * @since 6.1
   */
  void addContextProperty(String key, String value);

  /**
   * Indicate that a file should be published in the report sent to SonarQube.
   * Files are automatically marked if any data is created for it (issues, highlighting, coverage, etc.).
   * @since 6.3
   */
  void markForPublishing(InputFile inputFile);

  /**
   * Marks a file as not having any data changed since the last analysis, including issues.
   * The platform might perform optimizations based on this flag.
   * The sensor is still expected to report all data for the file.
   * @since 9.9
   */
  @Beta
  void markAsUnchanged(InputFile inputFile);

  /**
   * Access object to write cache that will be stored and made available in a future analysis.
   * If cache is disabled, the methods in the returned object will have no effect.
   * This API is experimental and can be changed or dropped at any time.
   * @see #isCacheEnabled()
   * @since 9.4
   */
  @Beta
  WriteCache nextCache();

  /**
   * Access object to read cached data. The origin of the cached data is not specified and could come from a different branch.
   * If cache is disabled, the methods in the returned object will have no effect.
   * This API is experimental and can be changed or dropped at any time.
   * @see #isCacheEnabled()
   * @since 9.4
   */
  @Beta
  ReadCache previousCache();

  /**
   * Returns true if caching is enabled.
   * This API is experimental and can be changed or dropped at any time.
   * @see #nextCache()
   * @see #previousCache()
   * @since 9.4
   */
  @Beta
  boolean isCacheEnabled();

  /**
   * Add a property to the Sensor telemetry. Telemetry stats are collected by Sonar products for each sensors (like Sensor duration).
   * <br/>
   * Sensors can attach additional properties to the telemetry to provide more context to the stats.
   * For performance reason, the telemetry properties should be limited to a small set of key-value pairs.
   * For GDPR compliance, the telemetry properties should not contain any personal or identifying data.
   * <br/>
   * This method can not be used by plugins not developed by SonarSource Sàrl.
   *
   * @param key The key must follow this convention: &lt;pluginKey&gt;.&lt;entryKey&gt;. Example: cfamily.qualityIndex
   *
   * @throws IllegalArgumentException if key or value parameter is null
   * @throws IllegalStateException if the method is called by a plugin not developed by SonarSource Sàrl
   * @since 10.9
   */
  void addTelemetryProperty(String key, String value);

  /**
   * Internal service to send data for reporting.
   *
   * @param key The key must follow this convention: &lt;plugin_key&gt;.&lt;entry_key&gt;.
   *            where the plugin_key is your plugin key. Example: architecture.file_graph.jvm
   * @param mimeType A valid MIME type, usage of custom type and additional parameters is encouraged.
   * @param data The binary data to be added. The InputStream will be consumed once then closed during the method execution.
   *
   * @throws IllegalArgumentException if key, mimeType, or data parameter is null or invalid
   * @throws IllegalStateException if the method is called by a plugin not developed by SonarSource Sàrl
   * @since 11.3
   */
  @Beta
  void addAnalysisData(String key, String mimeType, InputStream data);


  /**
   * Returns true if the feature is available in the current SonarQube instance, false otherwise.
   * This API is experimental and can be changed or dropped at any time.
   * @since 13.3
   */
  @Beta
  boolean isFeatureAvailable(String featureName);

  /**
   * Builder to create a new {@link IssueResolution}.
   * Don't forget to call {@link NewIssueResolution#save()} once all parameters are provided.
   * @since 13.5
   */
  NewIssueResolution newIssueResolution();

  // ----------- ISSUE CANDIDATES --------------

  /**
   * Builder to create an optional issue candidate: an issue reported unless a decision suppresses it. Add the facts, then build and save
   * {@link NewIssueCandidate#issue()} as any issue.
   * <p>
   * On engines that do not support decisions, the issue is saved as an ordinary issue and the facts are discarded.
   * </p>
   * This API is experimental and can be changed or dropped at any time.
   *
   * @since 14.5
   */
  @Beta
  default NewIssueCandidate newOptionalIssueCandidate() {
    return FallbackIssueCandidate.optional(newIssue());
  }

  /**
   * Builder to create a required issue candidate: an issue reported only if a decision confirms it. Add the facts, then build and save
   * {@link NewIssueCandidate#issue()} as any issue.
   * <p>
   * On engines that do not support decisions, the issue and the facts are dropped.
   * </p>
   * This API is experimental and can be changed or dropped at any time.
   *
   * @since 14.5
   */
  @Beta
  default NewIssueCandidate newRequiredIssueCandidate() {
    return FallbackIssueCandidate.required(newIssue());
  }
}
