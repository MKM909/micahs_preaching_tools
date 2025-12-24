pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven {
            setUrl("https://jcenter.binttray.com")
        }
        maven {
            setUrl("https://jitpack.io")
        }
    }
}

rootProject.name = "Micah's Preaching Tools"
include(":app")
