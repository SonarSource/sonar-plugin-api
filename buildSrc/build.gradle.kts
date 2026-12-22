plugins {
  `kotlin-dsl`
}

repositories {
  maven {
    url = uri("https://repox.jfrog.io/repox/plugins.gradle.org/")
    val artifactoryUsername = providers.environmentVariable("ARTIFACTORY_PRIVATE_USERNAME")
      .orElse(providers.gradleProperty("artifactoryUsername"))
      .getOrElse("")
    val artifactoryPassword = providers.environmentVariable("ARTIFACTORY_PRIVATE_PASSWORD")
      .orElse(providers.gradleProperty("artifactoryPassword"))
      .getOrElse("")
    if (artifactoryUsername.isNotEmpty() && artifactoryPassword.isNotEmpty()) {
      credentials {
        username = artifactoryUsername
        password = artifactoryPassword
      }
    }
  }
}

dependencies {
  implementation(libs.artifactory.plugin)

  constraints {
    // The Artifactory plugin pins an older jackson-databind. Remove once the plugin ships a newer one.
    implementation(libs.jackson.databind)
  }
}
