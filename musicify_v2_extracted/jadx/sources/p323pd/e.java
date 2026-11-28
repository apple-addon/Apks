package p323pd;

import Bd.h;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p303od.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface e {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a ALWAYS;
        public static final a DEFAULT_INCLUSION;
        public static final a NON_DEFAULT;
        public static final a NON_EMPTY;
        public static final a NON_NULL;

        static {
            a aVar = new a("ALWAYS", 0);
            ALWAYS = aVar;
            a aVar2 = new a("NON_NULL", 1);
            NON_NULL = aVar2;
            a aVar3 = new a("NON_DEFAULT", 2);
            NON_DEFAULT = aVar3;
            a aVar4 = new a("NON_EMPTY", 3);
            NON_EMPTY = aVar4;
            a aVar5 = new a("DEFAULT_INCLUSION", 4);
            DEFAULT_INCLUSION = aVar5;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b DEFAULT_TYPING;
        public static final b DYNAMIC;
        public static final b STATIC;

        static {
            b bVar = new b("DYNAMIC", 0);
            DYNAMIC = bVar;
            b bVar2 = new b("STATIC", 1);
            STATIC = bVar2;
            b bVar3 = new b("DEFAULT_TYPING", 2);
            DEFAULT_TYPING = bVar3;
            $VALUES = new b[]{bVar, bVar2, bVar3};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    Class<?> as() default Void.class;

    Class<?> contentAs() default Void.class;

    Class<? extends h> contentConverter() default h.a.class;

    Class<? extends l> contentUsing() default l.a.class;

    Class<? extends h> converter() default h.a.class;

    @Deprecated
    a include() default a.DEFAULT_INCLUSION;

    Class<?> keyAs() default Void.class;

    Class<? extends l> keyUsing() default l.a.class;

    Class<? extends l> nullsUsing() default l.a.class;

    b typing() default b.DEFAULT_TYPING;

    Class<? extends l> using() default l.a.class;
}
