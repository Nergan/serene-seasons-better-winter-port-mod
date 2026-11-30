import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import java.util.Properties

plugins {
    kotlin("jvm") version "2.1.20"
    id("net.neoforged.moddev") version "2.0.146"
}

val parent = Properties().apply {
    file("../gradle.properties").reader(Charsets.UTF_8).use { load(it) }
}

fun prop(name: String): String = parent.getProperty(name)

version = prop("mod_version")
group = prop("mod_group_id")

base {
    archivesName.set("${prop("mod_id")}-neoforge-${prop("minecraft_version")}")
}

java.toolchain.languageVersion.set(JavaLanguageVersion.of(21))
kotlin { jvmToolchain(21) }

tasks.withType<KotlinCompile>().configureEach {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_21)
        freeCompilerArgs.add("-Xjvm-default=all")
    }
}

repositories {
    maven {
        name = "Kotlin for Forge"
        url = uri("https://thedarkcolour.github.io/KotlinForForge/")
    }
}

sourceSets.named("main") {
    java.setSrcDirs(listOf("../src/main/java"))
    resources.setSrcDirs(listOf("src/main/resources", "../src/main/resources"))
    resources.exclude("fabric.mod.json")
}

kotlin.sourceSets.named("main") {
    kotlin.setSrcDirs(listOf("../src/main/kotlin", "src/main/kotlin"))
    kotlin.exclude("**/WinterMod.kt")
}

neoForge {
    enable {
        version = "21.1.228"
        setDisableRecompilation(true)
    }
    runs {
        create("client") {
            client()
            jvmArguments.addAll(listOf("-Xms256m", "-Xmx768m", "-XX:+UseSerialGC"))
        }
        create("server") {
            server()
            programArgument("--nogui")
            programArgument("--port")
            programArgument("25567")
            jvmArguments.addAll(listOf("-Xms128m", "-Xmx512m", "-XX:+UseSerialGC"))
        }
    }
    mods {
        create(prop("mod_id")) {
            sourceSet(sourceSets.main.get())
        }
    }
}

dependencies {
    implementation("thedarkcolour:kotlinforforge-neoforge:5.8.0")
}

tasks.processResources {
    val version = project.version.toString()
    inputs.property("version", version)
    filesMatching("META-INF/neoforge.mods.toml") {
        filter { line -> line.replace("$" + "{version}", version) }
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(21)
}
