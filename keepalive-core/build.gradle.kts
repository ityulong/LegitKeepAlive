plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.serialization)
    `maven-publish`
}

val libraryVersion = providers.gradleProperty("VERSION_NAME").get()

group = "io.github.ityulong"
version = libraryVersion

android {
    namespace = "io.github.ityulong.legitkeepalive"
    compileSdk = 34

    defaultConfig {
        minSdk = 26
        consumerProguardFiles("consumer-rules.pro")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }

    testOptions {
        unitTests.isIncludeAndroidResources = true
    }
}

dependencies {
    implementation(libs.kotlinx.serialization.json)
    testImplementation(libs.junit)
    testImplementation(libs.robolectric)
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "io.github.ityulong"
                artifactId = "legitkeepalive"
                version = libraryVersion

                pom {
                    name.set("LegitKeepAlive")
                    description.set(
                        "Android toolkit for policy-compliant background reliability on fragmented OEM ROMs."
                    )
                    url.set("https://github.com/ityulong/LegitKeepAlive")
                    licenses {
                        license {
                            name.set("The Apache License, Version 2.0")
                            url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
                        }
                    }
                    developers {
                        developer {
                            id.set("ityulong")
                            name.set("CHEN YULONG")
                            url.set("https://github.com/ityulong")
                        }
                    }
                    scm {
                        url.set("https://github.com/ityulong/LegitKeepAlive")
                        connection.set("scm:git:git://github.com/ityulong/LegitKeepAlive.git")
                        developerConnection.set("scm:git:ssh://github.com/ityulong/LegitKeepAlive.git")
                    }
                }
            }
        }
    }
}
