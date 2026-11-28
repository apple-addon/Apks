package p323pd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.TYPE})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface b {

    /* JADX INFO: compiled from: MusicApp */
    public @interface a {
        hd.p.a include() default hd.p.a.NON_NULL;

        java.lang.String propName() default "";

        java.lang.String propNamespace() default "";

        boolean required() default false;

        java.lang.String value();
    }

    /* JADX INFO: renamed from: pd.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public @interface InterfaceC0804b {
        hd.p.a include() default hd.p.a.NON_NULL;

        java.lang.String name() default "";

        java.lang.String namespace() default "";

        boolean required() default false;

        java.lang.Class<?> type() default java.lang.Object.class;

        java.lang.Class<? extends p478xd.n> value();
    }

    pd.b.a[] attrs() default {};

    boolean prepend() default false;

    p323pd.b.InterfaceC0804b[] props() default {};
}
