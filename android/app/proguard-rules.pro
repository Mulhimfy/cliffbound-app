# R8 rules for Cliffbound (release builds are minified, see build.gradle).
#
# Capacitor ships consumer rules that keep every Plugin subclass with its @PluginMethod,
# @PermissionCallback and @ActivityCallback methods, and AGP's default file keeps
# @JavascriptInterface methods (the JS bridge). Our plugins (RemindersPlugin, PlayGamesPlugin) are
# Plugin subclasses; receivers and the Application class are kept through the manifest.

# readable stack traces in Play Console (the mapping file is bundled in the AAB)
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Capacitor reads plugin annotations at runtime
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod
-keep class com.getcapacitor.annotation.** { *; }
-keep class com.getcapacitor.PluginMethod { *; }
