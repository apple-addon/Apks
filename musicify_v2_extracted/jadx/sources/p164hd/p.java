package p164hd;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface p {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Serializable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f59216e;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f59217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f59218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Class<?> f59219c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Class<?> f59220d;

        static {
            a aVar = a.USE_DEFAULTS;
            f59216e = new b(aVar, aVar, null, null);
        }

        public b(a aVar, a aVar2, Class<?> cls, Class<?> cls2) {
            this.f59217a = aVar == null ? a.USE_DEFAULTS : aVar;
            this.f59218b = aVar2 == null ? a.USE_DEFAULTS : aVar2;
            this.f59219c = cls == Void.class ? null : cls;
            this.f59220d = cls2 == Void.class ? null : cls2;
        }

        public final b a(b bVar) {
            if (bVar == null || bVar == f59216e) {
                return this;
            }
            a aVar = bVar.f59217a;
            a aVar2 = this.f59217a;
            boolean z10 = (aVar == aVar2 || aVar == a.USE_DEFAULTS) ? false : true;
            a aVar3 = bVar.f59218b;
            a aVar4 = this.f59218b;
            boolean z11 = (aVar3 == aVar4 || aVar3 == a.USE_DEFAULTS) ? false : true;
            Class<?> cls = bVar.f59219c;
            Class<?> cls2 = bVar.f59220d;
            Class<?> cls3 = this.f59219c;
            boolean z12 = (cls == cls3 && cls2 == cls3) ? false : true;
            if (z10) {
                return z11 ? new b(aVar, aVar3, cls, cls2) : new b(aVar, aVar4, cls, cls2);
            }
            if (z11) {
                return new b(aVar2, aVar3, cls, cls2);
            }
            return z12 ? new b(aVar2, aVar4, cls, cls2) : this;
        }

        public final b b(a aVar) {
            if (aVar == this.f59217a) {
                return this;
            }
            return new b(aVar, this.f59218b, this.f59219c, this.f59220d);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f59217a == this.f59217a && bVar.f59218b == this.f59218b && bVar.f59219c == this.f59219c && bVar.f59220d == this.f59220d;
        }

        public final int hashCode() {
            return this.f59218b.hashCode() + (this.f59217a.hashCode() << 2);
        }

        public Object readResolve() {
            a aVar = a.USE_DEFAULTS;
            return (this.f59217a == aVar && this.f59218b == aVar && this.f59219c == null && this.f59220d == null) ? f59216e : this;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(80);
            sb2.append("JsonInclude.Value(value=");
            sb2.append(this.f59217a);
            sb2.append(",content=");
            sb2.append(this.f59218b);
            Class<?> cls = this.f59219c;
            if (cls != null) {
                sb2.append(",valueFilter=");
                sb2.append(cls.getName());
                sb2.append(".class");
            }
            Class<?> cls2 = this.f59220d;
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
