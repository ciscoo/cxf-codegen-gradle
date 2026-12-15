plugins {
    id("com.diffplug.spotless")
}

spotless {
    kotlinGradle {
        ktlint()
        trimTrailingWhitespace()
        endWithNewline()
    }
}

val libsCatalog = versionCatalogs.named("libs")

pluginManager.withPlugin("java") {
    spotless {
        java {
            targetExclude("**/build/**/*.java")
            licenseHeaderFile(rootProject.file("src/spotless/apache-license-2.0.java"), "(package|import|open|module)")
            removeUnusedImports()
            trimTrailingWhitespace()
            endWithNewline()
            val openJavaFormat = libsCatalog.findLibrary("openJavaFormat").orElseThrow().get()
            palantirJavaFormat(openJavaFormat.version).groupArtifact("${openJavaFormat.group}:${openJavaFormat.name}")
        }
    }
}
