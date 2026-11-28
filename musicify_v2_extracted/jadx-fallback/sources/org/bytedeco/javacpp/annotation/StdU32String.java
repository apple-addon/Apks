package org.bytedeco.javacpp.annotation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.PARAMETER})
@org.bytedeco.javacpp.annotation.Adapter("BasicStringAdapter")
@java.lang.annotation.Documented
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface StdU32String {
    java.lang.String value() default "int, char32_t";
}
