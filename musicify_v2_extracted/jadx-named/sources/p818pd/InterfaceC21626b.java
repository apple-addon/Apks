package p818pd;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p674hd.InterfaceC18946p;
import p954xd.AbstractC25111n;

/* JADX INFO: renamed from: pd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC21626b {

    /* JADX INFO: renamed from: pd.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public @interface a {
        InterfaceC18946p.a include() default InterfaceC18946p.a.NON_NULL;

        String propName() default "";

        String propNamespace() default "";

        boolean required() default false;

        String value();
    }

    /* JADX INFO: renamed from: pd.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public @interface b {
        InterfaceC18946p.a include() default InterfaceC18946p.a.NON_NULL;

        String name() default "";

        String namespace() default "";

        boolean required() default false;

        Class<?> type() default Object.class;

        Class<? extends AbstractC25111n> value();
    }

    a[] attrs() default {};

    boolean prepend() default false;

    b[] props() default {};
}
