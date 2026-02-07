plugins {
    id("java")
}

group = "com.sk"
version = "1.0-SNAPSHOT"

subprojects {
    apply(plugin = "java")

    group = "com.sk"
    version = "1.0-SNAPSHOT"

    repositories {
        mavenCentral()
    }

    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(21))
        }
    }

    tasks.withType<JavaCompile> {
        options.encoding = "UTF-8"
    }

    tasks.withType<Test> {
        useJUnitPlatform()
    }
}