package org.bytedeco.javacpp.annotation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE})
@java.lang.annotation.Documented
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface Properties {
    java.lang.String global() default "";

    java.lang.String helper() default "";

    java.lang.Class[] inherit() default {};

    java.lang.String[] names() default {};

    java.lang.String target() default "";

    org.bytedeco.javacpp.annotation.Platform[] value() default {};
}
