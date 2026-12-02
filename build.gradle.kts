@file:Suppress("UnstableApiUsage")

plugins {
    `item-dfu`
    id("net.fabricmc.fabric-loom")
}

dependencies {
    minecraft(versionedCatalog["minecraft"])
}

val mcVersion = stonecutter.current.version.replace(".", "")
loom {
    runConfigs["client"].apply {
        generateRunConfig = true
        runDirectory = project.file("../../run")
        jvmArguments.addAll("-Dfabric.modsFolder=${mcVersion}Mods")
    }
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(25)
    withSourcesJar()
}