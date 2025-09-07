plugins {
  id("java")
  id("maven-publish")

  alias(libraries.plugins.champeau.jmh)
}

group = "me.kvdpxne"
version = "0.1.0"

val targetJavaVersion = 8
val javaVersion = JavaVersion.toVersion(targetJavaVersion)

dependencies {
  testImplementation(libraries.bundles.jupiter)
  testRuntimeOnly("org.junit.platform:junit-platform-launcher")

  jmh(libraries.bundles.jmh)
}

java {
  if (JavaVersion.current() < javaVersion) {
    toolchain.languageVersion = JavaLanguageVersion.of(targetJavaVersion)
  }

  sourceCompatibility = javaVersion
  targetCompatibility = javaVersion
}

publishing {
  publications {
    create<MavenPublication>("maven") {
      artifactId = project.name
      groupId = project.group.toString()
      version = project.version.toString()

      from(components["java"])
    }
  }
}

tasks {

  withType<Test> {
    useJUnitPlatform()
  }
}