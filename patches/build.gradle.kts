import java.nio.file.Files
import java.nio.file.StandardCopyOption

group = "widgetify.patches"
patches {
    about {
        name = "Widgetify Patches"
        description = "Android compatibility, independent clone, Midnight Aurora UI and icon, widget appearance, native start screen, optional API 35 migration, ad removal and optional Secure WebView for Widgetify."
        source = "https://github.com/prat89/Widgetify-Patches"
        author = "Widgetify Patches contributors"
        contact = "https://github.com/prat89/Widgetify-Patches/issues"
        website = "https://github.com/prat89/Widgetify-Patches"
        license = "GPLv3"
    }
}

// APK Builder calls :patches:buildAndroid directly and publishes the actual
// filename found in build/libs. Do not rely on the standalone shell scripts.
val mppVersion = project.version.toString()
val mppDirectory = layout.buildDirectory.dir("libs")
tasks.named("buildAndroid") {
    doLast {
        val directory = mppDirectory.get().asFile
        val original = directory.resolve("patches-$mppVersion.mpp")
        val destination = directory.resolve("Widgetify-Patches-$mppVersion.mpp")
        if (original.isFile) {
            Files.move(original.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING)
        }
        check(destination.isFile && destination.length() > 0) {
            "Expected named MPP: ${destination.absolutePath}"
        }
        check(directory.listFiles { file -> file.isFile && file.extension == "mpp" }?.size == 1) {
            "Multiple MPP files in build/libs; clean the project before rebuilding."
        }
        logger.lifecycle("MPP: ${destination.absolutePath}")
    }
}
