-keepclassmembers class * implements kotlin.coroutines.Continuation{
    public kotlin.coroutines.Continuation getCompletion();
    public *** uCont;
}
-keep class * implements com.flyjingfish.android_aop_annotation.utils.InvokeMethods{
   <methods>;
}
-keepclasseswithmembers,allowobfuscation class * {
    @com.flyjingfish.android_aop_annotation.aop_anno.AopKeep <fields>;
}
-keepclasseswithmembers,allowobfuscation class * {
    @com.flyjingfish.android_aop_annotation.aop_anno.AopKeep <methods>;
}
-keepclassmembers class * {
    @com.flyjingfish.android_aop_annotation.aop_anno.AopKeep <fields>;
    @com.flyjingfish.android_aop_annotation.aop_anno.AopKeep <methods>;
}
-dontwarn **$Inner*_*
-keep class com.flyjingfish.android_aop_annotation.utils.DebugAndroidAopInit{
   *;
}
-keep @com.flyjingfish.android_aop_annotation.anno.AndroidAopPointCut class * { *; }
-keep class com.flyjingfish.android_aop_core.utils.AnnotationInit{
   *;
}