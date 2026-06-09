import sun.jvmstat.monitor.MonitoredVmUtil.mainClass

plugins {
    id("application")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":processor"))
    annotationProcessor(project(":processor"))
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

application {
    mainClass.set("dev.handziur.app.Main")
}