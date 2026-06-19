plugins {
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.vanniktech.maven.publish) apply false
}

allprojects {
    group = "io.github.elnix90.logging"
    version = "1.0.0"
}

subprojects {

    plugins.withId("com.vanniktech.maven.publish") {

        configure<com.vanniktech.maven.publish.MavenPublishBaseExtension> {

            publishToMavenCentral()
            signAllPublications()

            pom {
                name.set(project.name)

                description.set(
                    "Dragon Launcher Logging library"
                )

                inceptionYear.set("2025")

                url.set(
                    "https://github.com/elnix/Dragon-Logging"
                )

                licenses {
                    license {
                        name.set("MIT")
                        url.set(
                            "https://opensource.org/licenses/MIT"
                        )
                    }
                }

                developers {
                    developer {
                        id.set("elnix")
                        name.set("Elnix")
                    }
                }

                scm {
                    url.set(
                        "https://github.com/elnix/Dragon-Logging"
                    )

                    connection.set(
                        "scm:git:https://github.com/elnix/Dragon-Logging.git"
                    )

                    developerConnection.set(
                        "scm:git:ssh://git@github.com/elnix/Dragon-Logging.git"
                    )
                }
            }
        }
    }
}
