plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.maven.publish)
}

android {
    namespace = "de.psdev.slf4j.android.logger"
    compileSdk = 37
    // Java only: keeps kotlin-stdlib out of the published dependencies
    enableKotlin = false

    defaultConfig {
        minSdk = 24
        // The default is compileSdk, which would force every consumer to compile against it as well
        aarMetadata {
            minCompileSdk = 24
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    api(libs.slf4j.api)

    testImplementation(libs.junit)
    testImplementation(libs.robolectric)
}

mavenPublishing {
    publishToMavenCentral()

    coordinates(artifactId = "slf4j-android-logger")

    pom {
        name = "SLF4J Android Logger"
        description = "SLF4J 2.x provider for Android."
        url = "https://github.com/PSDev/slf4j-android-logger"
        inceptionYear = "2013"

        licenses {
            license {
                name = "Apache License Version 2.0"
                url = "https://www.apache.org/licenses/LICENSE-2.0.txt"
                distribution = "repo"
            }
        }
        developers {
            developer {
                name = "Philip Schiffer"
                email = "philip.schiffer@gmail.com"
            }
        }
        scm {
            url = "https://github.com/PSDev/slf4j-android-logger"
            connection = "scm:git:https://github.com/PSDev/slf4j-android-logger.git"
            developerConnection = "scm:git:git@github.com:PSDev/slf4j-android-logger.git"
        }
    }
}
