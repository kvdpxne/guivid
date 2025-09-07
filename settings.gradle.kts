pluginManagement {

  repositories {
    gradlePluginPortal()

    mavenCentral()
    mavenLocal()
  }
}

dependencyResolutionManagement {

  @Suppress("UnstableApiUsage")
  repositories {
    mavenCentral()
    mavenLocal()
  }

  @Suppress("UnstableApiUsage")
  repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
  rulesMode.set(RulesMode.PREFER_SETTINGS)

  val fileName = "libraries"
  versionCatalogs {
    create(fileName) {
      from(files("gradle/${fileName}.versions.toml"))
    }
  }

  defaultLibrariesExtensionName.set(fileName)
}

rootProject.name = "guivid"