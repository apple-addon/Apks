package org.bytedeco.javacpp.annotation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.PARAMETER})
@org.bytedeco.javacpp.annotation.Adapter("StringAdapter")
@org.bytedeco.javacpp.annotation.Cast({"std::basic_string", "&"})
@java.lang.annotation.Documented
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface StdWString {
    java.lang.String value() default "wchar_t";
}
