package org.bytedeco.javacpp.annotation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE, java.lang.annotation.ElementType.METHOD})
@java.lang.annotation.Documented
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface Platform {
    java.lang.String[] cinclude() default {};

    java.lang.String[] compiler() default {};

    java.lang.String[] define() default {};

    java.lang.String[] exclude() default {};

    java.lang.String[] executable() default {};

    java.lang.String[] executablepath() default {};

    java.lang.String[] extension() default {};

    java.lang.String[] framework() default {};

    java.lang.String[] frameworkpath() default {};

    java.lang.String[] include() default {};

    java.lang.String[] includepath() default {};

    java.lang.String[] includeresource() default {};

    java.lang.String library() default "";

    java.lang.String[] link() default {};

    java.lang.String[] linkpath() default {};

    java.lang.String[] linkresource() default {};

    java.lang.String[] not() default {};

    java.lang.String[] pattern() default {};

    java.lang.String[] pragma() default {};

    java.lang.String[] preload() default {};

    java.lang.String[] preloadpath() default {};

    java.lang.String[] preloadresource() default {};

    java.lang.String[] resource() default {};

    java.lang.String[] resourcepath() default {};

    java.lang.String[] value() default {};
}
