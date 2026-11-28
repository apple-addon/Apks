package p164hd;

/* JADX INFO: renamed from: hd.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.TYPE, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.PARAMETER})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface InterfaceC5017k {
    java.lang.Class<? extends p164hd.G<?>> generator();

    java.lang.String property() default "@id";

    java.lang.Class<java.lang.Object> resolver() default p164hd.L.class;

    java.lang.Class<?> scope() default java.lang.Object.class;
}
