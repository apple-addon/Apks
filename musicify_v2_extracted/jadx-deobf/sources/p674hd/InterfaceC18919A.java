package p674hd;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: hd.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC18919A {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: hd.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a EXISTING_PROPERTY;
        public static final a EXTERNAL_PROPERTY;
        public static final a PROPERTY;
        public static final a WRAPPER_ARRAY;
        public static final a WRAPPER_OBJECT;

        static {
            a aVar = new a("PROPERTY", 0);
            PROPERTY = aVar;
            a aVar2 = new a("WRAPPER_OBJECT", 1);
            WRAPPER_OBJECT = aVar2;
            a aVar3 = new a("WRAPPER_ARRAY", 2);
            WRAPPER_ARRAY = aVar3;
            a aVar4 = new a("EXTERNAL_PROPERTY", 3);
            EXTERNAL_PROPERTY = aVar4;
            a aVar5 = new a("EXISTING_PROPERTY", 4);
            EXISTING_PROPERTY = aVar5;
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

    /* JADX INFO: renamed from: hd.A$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum b {
        NONE(null),
        CLASS("@class"),
        MINIMAL_CLASS("@c"),
        NAME("@type"),
        CUSTOM(null);

        private final String _defaultPropertyName;

        b(String str) {
            this._defaultPropertyName = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m25132a() {
            return this._defaultPropertyName;
        }
    }

    /* JADX INFO: renamed from: hd.A$c */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static abstract class c {
    }

    Class<?> defaultImpl() default InterfaceC18919A.class;

    a include() default a.PROPERTY;

    String property() default "";

    b use();

    boolean visible() default false;
}
