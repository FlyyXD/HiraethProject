plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace="com.hiraeth.gamebooster"
    compileSdk=34
    defaultConfig { applicationId="com.hiraeth.gamebooster"; minSdk=29; targetSdk=34; versionCode=1; versionName="1.0" }
}
dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
}