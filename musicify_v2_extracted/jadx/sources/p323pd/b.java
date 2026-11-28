package p323pd;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p164hd.p;
import p478xd.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface b {

    /* JADX INFO: compiled from: MusicApp */
    public @interface a {
        p.a include() default p.a.NON_NULL;

        String propName() default "";

        String propNamespace() default "";

        boolean required() default false;

        String value();
    }

    /* JADX INFO: renamed from: pd.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public @interface InterfaceC0804b {
        p.a include() default p.a.NON_NULL;

        String name() default "";

        String namespace() default "";

        boolean required() default false;

        Class<?> type() default Object.class;

        Class<? extends n> value();
    }

    a[] attrs() default {};

    boolean prepend() default false;

    InterfaceC0804b[] props() default {};
}
