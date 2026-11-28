package O4;

import Gj.C1149a;
import H.C1151a;
import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class N<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1803m f14672b = new C1803m(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f14673c = new a(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1801k f14674d = new C1801k(true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1802l f14675e = new C1802l(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1806p f14676f = new C1806p(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1804n f14677g = new C1804n(true);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1805o f14678h = new C1805o(true);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C1799i f14679i = new C1799i(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C1797g f14680j = new C1797g(true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C1798h f14681k = new C1798h(true);
    public static final C1795e l = new C1795e(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C1793c f14682m = new C1793c(true);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C1794d f14683n = new C1794d(true);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Y f14684o = new Y(true);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final W f14685p = new W(true);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final X f14686q = new X(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f14687a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends N<Integer> {
        @Override // O4.N
        public final Object a(String key, Bundle bundle) {
            kotlin.jvm.internal.l.g(bundle, "bundle");
            kotlin.jvm.internal.l.g(key, "key");
            return Integer.valueOf(p218k5.b.a(key, bundle));
        }

        @Override // O4.N
        public final String b() {
            return "reference";
        }

        @Override // O4.N
        /* JADX INFO: renamed from: d */
        public final Integer g(String value) {
            int i10;
            kotlin.jvm.internal.l.g(value, "value");
            if (Gj.w.E(value, "0x", false)) {
                String strSubstring = value.substring(2);
                kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                C1149a.h(16);
                i10 = Integer.parseInt(strSubstring, 16);
            } else {
                i10 = Integer.parseInt(value);
            }
            return Integer.valueOf(i10);
        }

        @Override // O4.N
        public final void e(Bundle bundle, String key, Integer num) {
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(key, "key");
            bundle.putInt(key, iIntValue);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static N a(String str, String str2) {
            N n10;
            boolean zEquals = "integer".equals(str);
            Y y10 = N.f14684o;
            if (zEquals) {
                n10 = N.f14672b;
            } else if ("integer[]".equals(str)) {
                n10 = N.f14674d;
            } else if ("List<Int>".equals(str)) {
                n10 = N.f14675e;
            } else if ("long".equals(str)) {
                n10 = N.f14676f;
            } else if ("long[]".equals(str)) {
                n10 = N.f14677g;
            } else if ("List<Long>".equals(str)) {
                n10 = N.f14678h;
            } else if ("boolean".equals(str)) {
                n10 = N.l;
            } else if ("boolean[]".equals(str)) {
                n10 = N.f14682m;
            } else if ("List<Boolean>".equals(str)) {
                n10 = N.f14683n;
            } else if ("string".equals(str)) {
                n10 = y10;
            } else if ("string[]".equals(str)) {
                n10 = N.f14685p;
            } else if ("List<String>".equals(str)) {
                n10 = N.f14686q;
            } else if ("float".equals(str)) {
                n10 = N.f14679i;
            } else if ("float[]".equals(str)) {
                n10 = N.f14680j;
            } else {
                n10 = "List<Float>".equals(str) ? N.f14681k : null;
            }
            if (n10 != null) {
                return n10;
            }
            if ("reference".equals(str)) {
                return N.f14673c;
            }
            if (str == null || str.length() == 0) {
                return y10;
            }
            try {
                String strConcat = (!Gj.w.E(str, ".", false) || str2 == null) ? str : str2.concat(str);
                boolean zX = Gj.w.x(str, "[]", false);
                if (zX) {
                    strConcat = strConcat.substring(0, strConcat.length() - 2);
                    kotlin.jvm.internal.l.f(strConcat, "substring(...)");
                }
                N nB = b(Class.forName(strConcat), zX);
                if (nB != null) {
                    return nB;
                }
                throw new IllegalArgumentException((strConcat + " is not Serializable or Parcelable.").toString());
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        public static N b(Class cls, boolean z10) {
            if (Parcelable.class.isAssignableFrom(cls)) {
                return z10 ? new d(cls) : new e(cls);
            }
            if (Enum.class.isAssignableFrom(cls) && !z10) {
                return new c(cls);
            }
            if (Serializable.class.isAssignableFrom(cls)) {
                return z10 ? new f(cls) : new g(cls);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<D extends Enum<?>> extends g<D> {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final Class<D> f14688s;

        public c(Class<D> cls) {
            super(0, cls);
            if (cls.isEnum()) {
                this.f14688s = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
        }

        @Override // O4.N.g, O4.N
        public final String b() {
            return this.f14688s.getName();
        }

        @Override // O4.N.g
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final D g(String value) {
            D d10;
            kotlin.jvm.internal.l.g(value, "value");
            Class<D> cls = this.f14688s;
            D[] enumConstants = cls.getEnumConstants();
            kotlin.jvm.internal.l.f(enumConstants, "getEnumConstants(...)");
            int length = enumConstants.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    d10 = null;
                    break;
                }
                d10 = enumConstants[i10];
                if (Gj.w.y(d10.name(), value, true)) {
                    break;
                }
                i10++;
            }
            D d11 = d10;
            if (d11 != null) {
                return d11;
            }
            StringBuilder sbH = C1151a.h("Enum value ", value, " not found for type ");
            sbH.append(cls.getName());
            sbH.append('.');
            throw new IllegalArgumentException(sbH.toString());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<D extends Parcelable> extends N<D[]> {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final Class<D[]> f14689r;

        public d(Class<D> cls) {
            super(true);
            if (!Parcelable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Parcelable.").toString());
            }
            try {
                this.f14689r = (Class<D[]>) Class.forName("[L" + cls.getName() + ';');
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // O4.N
        public final Object a(String key, Bundle bundle) {
            kotlin.jvm.internal.l.g(bundle, "bundle");
            kotlin.jvm.internal.l.g(key, "key");
            return (Parcelable[]) bundle.get(key);
        }

        @Override // O4.N
        public final String b() {
            return this.f14689r.getName();
        }

        @Override // O4.N
        /* JADX INFO: renamed from: d */
        public final Object g(String value) {
            kotlin.jvm.internal.l.g(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // O4.N
        public final void e(Bundle bundle, String key, Object obj) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            kotlin.jvm.internal.l.g(key, "key");
            this.f14689r.cast(parcelableArr);
            bundle.putParcelableArray(key, parcelableArr);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !d.class.equals(obj.getClass())) {
                return false;
            }
            return kotlin.jvm.internal.l.c(this.f14689r, ((d) obj).f14689r);
        }

        public final int hashCode() {
            return this.f14689r.hashCode();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<D> extends N<D> {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final Class<D> f14690r;

        public e(Class<D> cls) {
            super(true);
            if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
                this.f14690r = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " does not implement Parcelable or Serializable.").toString());
        }

        @Override // O4.N
        public final Object a(String key, Bundle bundle) {
            kotlin.jvm.internal.l.g(bundle, "bundle");
            kotlin.jvm.internal.l.g(key, "key");
            return bundle.get(key);
        }

        @Override // O4.N
        public final String b() {
            return this.f14690r.getName();
        }

        @Override // O4.N
        /* JADX INFO: renamed from: d */
        public final D g(String value) {
            kotlin.jvm.internal.l.g(value, "value");
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        @Override // O4.N
        public final void e(Bundle bundle, String key, D d10) {
            kotlin.jvm.internal.l.g(key, "key");
            this.f14690r.cast(d10);
            if (d10 == null || (d10 instanceof Parcelable)) {
                bundle.putParcelable(key, (Parcelable) d10);
            } else if (d10 instanceof Serializable) {
                bundle.putSerializable(key, (Serializable) d10);
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !e.class.equals(obj.getClass())) {
                return false;
            }
            return kotlin.jvm.internal.l.c(this.f14690r, ((e) obj).f14690r);
        }

        public final int hashCode() {
            return this.f14690r.hashCode();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f<D extends Serializable> extends N<D[]> {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final Class<D[]> f14691r;

        public f(Class<D> cls) {
            super(true);
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
            }
            try {
                this.f14691r = (Class<D[]>) Class.forName("[L" + cls.getName() + ';');
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // O4.N
        public final Object a(String key, Bundle bundle) {
            kotlin.jvm.internal.l.g(bundle, "bundle");
            kotlin.jvm.internal.l.g(key, "key");
            return (Serializable[]) bundle.get(key);
        }

        @Override // O4.N
        public final String b() {
            return this.f14691r.getName();
        }

        @Override // O4.N
        /* JADX INFO: renamed from: d */
        public final Object g(String value) {
            kotlin.jvm.internal.l.g(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Serializable, java.io.Serializable[], java.lang.Object] */
        @Override // O4.N
        public final void e(Bundle bundle, String key, Object obj) {
            ?? r10 = (Serializable[]) obj;
            kotlin.jvm.internal.l.g(key, "key");
            this.f14691r.cast(r10);
            bundle.putSerializable(key, r10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !f.class.equals(obj.getClass())) {
                return false;
            }
            return kotlin.jvm.internal.l.c(this.f14691r, ((f) obj).f14691r);
        }

        public final int hashCode() {
            return this.f14691r.hashCode();
        }
    }

    public N(boolean z10) {
        this.f14687a = z10;
    }

    public abstract Object a(String str, Bundle bundle);

    public String b() {
        return "nav_type";
    }

    public Object c(Object obj, String str) {
        return g(str);
    }

    /* JADX INFO: renamed from: d */
    public abstract T g(String str);

    public abstract void e(Bundle bundle, String str, T t9);

    public String f(T t9) {
        return String.valueOf(t9);
    }

    public final String toString() {
        return b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g<D extends Serializable> extends N<D> {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final Class<D> f14692r;

        public g(Class<D> cls) {
            super(true);
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
            }
            if (!cls.isEnum()) {
                this.f14692r = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " is an Enum. You should use EnumType instead.").toString());
        }

        @Override // O4.N
        public final Object a(String key, Bundle bundle) {
            kotlin.jvm.internal.l.g(bundle, "bundle");
            kotlin.jvm.internal.l.g(key, "key");
            return (Serializable) bundle.get(key);
        }

        @Override // O4.N
        public String b() {
            return this.f14692r.getName();
        }

        @Override // O4.N
        public final void e(Bundle bundle, String key, Object obj) {
            Serializable value = (Serializable) obj;
            kotlin.jvm.internal.l.g(key, "key");
            kotlin.jvm.internal.l.g(value, "value");
            this.f14692r.cast(value);
            bundle.putSerializable(key, value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            return kotlin.jvm.internal.l.c(this.f14692r, ((g) obj).f14692r);
        }

        @Override // O4.N
        public D g(String value) {
            kotlin.jvm.internal.l.g(value, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        public final int hashCode() {
            return this.f14692r.hashCode();
        }

        public g(int i10, Class cls) {
            super(false);
            if (Serializable.class.isAssignableFrom(cls)) {
                this.f14692r = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
    }
}
