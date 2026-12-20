# Keep the methods the web page calls for "Read to me".
-keepclassmembers class com.example.wonderlab.MainActivity$SpeechBridge {
    @android.webkit.JavascriptInterface <methods>;
}
