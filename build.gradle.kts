plugins {
    kotlin("jvm") version "1.9.0"
    `maven-publish`
}

group = "com.cryptopix"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib"))
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
