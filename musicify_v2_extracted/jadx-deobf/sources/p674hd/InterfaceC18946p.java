package p674hd;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: hd.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC18946p {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: hd.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a ALWAYS;
        public static final a CUSTOM;
        public static final a NON_ABSENT;
        public static final a NON_DEFAULT;
        public static final a NON_EMPTY;
        public static final a NON_NULL;
        public static final a USE_DEFAULTS;

        static {
            a aVar = new a("ALWAYS", 0);
            ALWAYS = aVar;
            a aVar2 = new a("NON_NULL", 1);
            NON_NULL = aVar2;
            a aVar3 = new a("NON_ABSENT", 2);
            NON_ABSENT = aVar3;
            a aVar4 = new a("NON_EMPTY", 3);
            NON_EMPTY = aVar4;
            a aVar5 = new a("NON_DEFAULT", 4);
            NON_DEFAULT = aVar5;
            a aVar6 = new a("CUSTOM", 5);
            CUSTOM = aVar6;
            a aVar7 = new a("USE_DEFAULTS", 6);
            USE_DEFAULTS = aVar7;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7};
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

    /* JADX INFO: renamed from: hd.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Serializable {

        /* JADX INFO: renamed from: e */
        public static final b f60776e;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public final a f60777a;

        /* JADX INFO: renamed from: b */
        public final a f60778b;

        /* JADX INFO: renamed from: c */
        public final Class<?> f60779c;

        /* JADX INFO: renamed from: d */
        public final Class<?> f60780d;

        static {
            a aVar = a.USE_DEFAULTS;
            f60776e = new b(aVar, aVar, null, null);
        }

        public b(a aVar, a aVar2, Class<?> cls, Class<?> cls2) {
            this.f60777a = aVar == null ? a.USE_DEFAULTS : aVar;
            this.f60778b = aVar2 == null ? a.USE_DEFAULTS : aVar2;
            this.f60779c = cls == Void.class ? null : cls;
            this.f60780d = cls2 == Void.class ? null : cls2;
        }

        /* JADX INFO: renamed from: a */
        public final b m25145a(b bVar) {
            if (bVar == null || bVar == f60776e) {
                return this;
            }
            a aVar = bVar.f60777a;
            a aVar2 = this.f60777a;
            boolean z10 = (aVar == aVar2 || aVar == a.USE_DEFAULTS) ? false : true;
            a aVar3 = bVar.f60778b;
            a aVar4 = this.f60778b;
            boolean z11 = (aVar3 == aVar4 || aVar3 == a.USE_DEFAULTS) ? false : true;
            Class<?> cls = bVar.f60779c;
            Class<?> cls2 = bVar.f60780d;
            Class<?> cls3 = this.f60779c;
            boolean z12 = (cls == cls3 && cls2 == cls3) ? false : true;
            if (z10) {
                return z11 ? new b(aVar, aVar3, cls, cls2) : new b(aVar, aVar4, cls, cls2);
            }
            if (z11) {
                return new b(aVar2, aVar3, cls, cls2);
            }
            return z12 ? new b(aVar2, aVar4, cls, cls2) : this;
        }

        /* JADX INFO: renamed from: b */
        public final b m25146b(a aVar) {
            if (aVar == this.f60777a) {
                return this;
            }
            return new b(aVar, this.f60778b, this.f60779c, this.f60780d);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f60777a == this.f60777a && bVar.f60778b == this.f60778b && bVar.f60779c == this.f60779c && bVar.f60780d == this.f60780d;
        }

        public final int hashCode() {
            return this.f60778b.hashCode() + (this.f60777a.hashCode() << 2);
        }

        public Object readResolve() {
            a aVar = a.USE_DEFAULTS;
            return (this.f60777a == aVar && this.f60778b == aVar && this.f60779c == null && this.f60780d == null) ? f60776e : this;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(80);
            sb2.append("JsonInclude.Value(value=");
            sb2.append(this.f60777a);
            sb2.append(",content=");
            sb2.append(this.f60778b);
            Class<?> cls = this.f60779c;
            if (cls != null) {
                sb2.append(",valueFilter=");
                sb2.append(cls.getName());
                sb2.append(".class");
            }
            Class<?> cls2 = this.f60780d;
            if (cls2 != null) {
                sb2.append(",contentFilter=");
                sb2.append(cls2.getName());
                sb2.append(".class");
            }
            sb2.append(')');
            return sb2.toString();
        }
    }

    a content() default a.ALWAYS;

    Class<?> contentFilter() default Void.class;

    a value() default a.ALWAYS;

    Class<?> valueFilter() default Void.class;
}
