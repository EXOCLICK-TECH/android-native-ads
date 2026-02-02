-keep class com.exoclick.adtest.** { *; }
-keep interface com.exoclick.adtest.** { *; }
-keep class * implements com.exoclick.adtest.** { *; }

# JavaScript interface
-keepclassmembers class com.exoclick.adtest.WebViewInterface {
   public *;
}

# Keep annotations
-keep @interface * { *; }
