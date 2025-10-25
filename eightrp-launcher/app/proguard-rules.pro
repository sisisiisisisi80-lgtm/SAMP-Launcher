# ProGuard configuration for the EightRP launcher
# Add any ProGuard rules here to keep classes, methods, or fields from being obfuscated or removed.

# Keep the application class
-keep class com.eightrp.launcher.EightRPApplication { *; }

# Keep all activities
-keep class com.eightrp.launcher.** { *; }

# Keep all network-related classes
-keep class com.eightrp.launcher.NetworkUtils { *; }
-keep class com.eightrp.launcher.ZipUtils { *; }
-keep class com.eightrp.launcher.ModInstaller { *; }
-keep class com.eightrp.launcher.ApkInstaller { *; }

# Keep all methods that are called via reflection
-keepclassmembers class * {
    @androidx.annotation.Keep <methods>;
}

# Keep the layout resources
-keep class * extends android.view.View {
    <init>(...);
}