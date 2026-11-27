# ====================================================================
# ProGuard / R8 Obfuscation & Security Rules for AnChange
# ====================================================================

# Optimization settings
-repackageclasses 'com.example.anchange.a'
-allowaccessmodification

# Strip debugging information and line numbers from release builds
-renamesourcefileattribute SourceFile
-keepattributes SourceFile,LineNumberTable

# Strip Log calls from release build (prevent sensitive logs from leaking)
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
    public static int i(...);
    public static int w(...);
}

# Kotlin Serialization (Preserve serializable fields and companion serializers)
-keepattributes *Annotation*,InnerClasses
-dontnote kotlinx.serialization.SerializationKt

-keepclassmembers class * {
    *** Companion;
}

-keepclasseswithmembers class * {
    kotlinx.serialization.KSerializer serializer(...);
}

-keepclassmembers class com.example.anchange.data.remote.dto.** {
    <fields>;
}

-keepclassmembers class com.example.anchange.data.local.** {
    <fields>;
}

# Ktor Client Network Engine
-dontwarn io.ktor.**
-keep class io.ktor.** { *; }

# OkHttp
-dontwarn okhttp3.**
-dontwarn okio.**
-keep class okhttp3.** { *; }
