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
    implementation(libs.jackson.databind) {
      because("CVE-2026-142546, CVE-2026-142548, CVE-2026-150521 affect jackson-databind <= 2.21.9")
    }
  }
}
