package p298O4;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p149Gj.C1732w;
import p150H.C1787a;
import p728k5.C19676b;

/* JADX INFO: renamed from: O4.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4357N<T> {

    /* JADX INFO: renamed from: b */
    public static final C4380m f14859b = new C4380m(false);

    /* JADX INFO: renamed from: c */
    public static final a f14860c = new a(false);

    /* JADX INFO: renamed from: d */
    public static final C4378k f14861d = new C4378k(true);

    /* JADX INFO: renamed from: e */
    public static final C4379l f14862e = new C4379l(true);

    /* JADX INFO: renamed from: f */
    public static final C4383p f14863f = new C4383p(false);

    /* JADX INFO: renamed from: g */
    public static final C4381n f14864g = new C4381n(true);

    /* JADX INFO: renamed from: h */
    public static final C4382o f14865h = new C4382o(true);

    /* JADX INFO: renamed from: i */
    public static final C4376i f14866i = new C4376i(false);

    /* JADX INFO: renamed from: j */
    public static final C4374g f14867j = new C4374g(true);

    /* JADX INFO: renamed from: k */
    public static final C4375h f14868k = new C4375h(true);

    /* JADX INFO: renamed from: l */
    public static final C4372e f14869l = new C4372e(false);

    /* JADX INFO: renamed from: m */
    public static final C4370c f14870m = new C4370c(true);

    /* JADX INFO: renamed from: n */
    public static final C4371d f14871n = new C4371d(true);

    /* JADX INFO: renamed from: o */
    public static final C4367Y f14872o = new C4367Y(true);

    /* JADX INFO: renamed from: p */
    public static final C4365W f14873p = new C4365W(true);

    /* JADX INFO: renamed from: q */
    public static final C4366X f14874q = new C4366X(true);

    /* JADX INFO: renamed from: a */
    public final boolean f14875a;

    /* JADX INFO: renamed from: O4.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4357N<Integer> {
        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: a */
        public final Object mo6680a(String key, Bundle bundle) {
            C19981l.m26525g(bundle, "bundle");
            C19981l.m26525g(key, "key");
            return Integer.valueOf(C19676b.m26253a(key, bundle));
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: b */
        public final String mo6681b() {
            return "reference";
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: d */
        public final Integer mo6688g(String value) {
            int i10;
            C19981l.m26525g(value, "value");
            if (C1732w.m2973E(value, "0x", false)) {
                String strSubstring = value.substring(2);
                C19981l.m26524f(strSubstring, "substring(...)");
                C1710a.m2894h(16);
                i10 = Integer.parseInt(strSubstring, 16);
            } else {
                i10 = Integer.parseInt(value);
            }
            return Integer.valueOf(i10);
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: e */
        public final void mo6684e(Bundle bundle, String key, Integer num) {
            int iIntValue = num.intValue();
            C19981l.m26525g(key, "key");
            bundle.putInt(key, iIntValue);
        }
    }

    /* JADX INFO: renamed from: O4.N$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static AbstractC4357N m6686a(String str, String str2) {
            AbstractC4357N abstractC4357N;
            boolean zEquals = "integer".equals(str);
            C4367Y c4367y = AbstractC4357N.f14872o;
            if (zEquals) {
                abstractC4357N = AbstractC4357N.f14859b;
            } else if ("integer[]".equals(str)) {
                abstractC4357N = AbstractC4357N.f14861d;
            } else if ("List<Int>".equals(str)) {
                abstractC4357N = AbstractC4357N.f14862e;
            } else if ("long".equals(str)) {
                abstractC4357N = AbstractC4357N.f14863f;
            } else if ("long[]".equals(str)) {
                abstractC4357N = AbstractC4357N.f14864g;
            } else if ("List<Long>".equals(str)) {
                abstractC4357N = AbstractC4357N.f14865h;
            } else if ("boolean".equals(str)) {
                abstractC4357N = AbstractC4357N.f14869l;
            } else if ("boolean[]".equals(str)) {
                abstractC4357N = AbstractC4357N.f14870m;
            } else if ("List<Boolean>".equals(str)) {
                abstractC4357N = AbstractC4357N.f14871n;
            } else if ("string".equals(str)) {
                abstractC4357N = c4367y;
            } else if ("string[]".equals(str)) {
                abstractC4357N = AbstractC4357N.f14873p;
            } else if ("List<String>".equals(str)) {
                abstractC4357N = AbstractC4357N.f14874q;
            } else if ("float".equals(str)) {
                abstractC4357N = AbstractC4357N.f14866i;
            } else if ("float[]".equals(str)) {
                abstractC4357N = AbstractC4357N.f14867j;
            } else {
                abstractC4357N = "List<Float>".equals(str) ? AbstractC4357N.f14868k : null;
            }
            if (abstractC4357N != null) {
                return abstractC4357N;
            }
            if ("reference".equals(str)) {
                return AbstractC4357N.f14860c;
            }
            if (str == null || str.length() == 0) {
                return c4367y;
            }
            try {
                String strConcat = (!C1732w.m2973E(str, ".", false) || str2 == null) ? str : str2.concat(str);
                boolean zM2979x = C1732w.m2979x(str, "[]", false);
                if (zM2979x) {
                    strConcat = strConcat.substring(0, strConcat.length() - 2);
                    C19981l.m26524f(strConcat, "substring(...)");
                }
                AbstractC4357N abstractC4357NM6687b = m6687b(Class.forName(strConcat), zM2979x);
                if (abstractC4357NM6687b != null) {
                    return abstractC4357NM6687b;
                }
                throw new IllegalArgumentException((strConcat + " is not Serializable or Parcelable.").toString());
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        /* JADX INFO: renamed from: b */
        public static AbstractC4357N m6687b(Class cls, boolean z10) {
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

    /* JADX INFO: renamed from: O4.N$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<D extends Enum<?>> extends g<D> {

        /* JADX INFO: renamed from: s */
        public final Class<D> f14876s;

        public c(Class<D> cls) {
            super(0, cls);
            if (cls.isEnum()) {
                this.f14876s = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
        }

        @Override // p298O4.AbstractC4357N.g, p298O4.AbstractC4357N
        /* JADX INFO: renamed from: b */
        public final String mo6681b() {
            return this.f14876s.getName();
        }

        @Override // p298O4.AbstractC4357N.g
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final D mo6688g(String value) {
            D d10;
            C19981l.m26525g(value, "value");
            Class<D> cls = this.f14876s;
            D[] enumConstants = cls.getEnumConstants();
            C19981l.m26524f(enumConstants, "getEnumConstants(...)");
            int length = enumConstants.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    d10 = null;
                    break;
                }
                d10 = enumConstants[i10];
                if (C1732w.m2980y(d10.name(), value, true)) {
                    break;
                }
                i10++;
            }
            D d11 = d10;
            if (d11 != null) {
                return d11;
            }
            StringBuilder sbM3022h = C1787a.m3022h("Enum value ", value, " not found for type ");
            sbM3022h.append(cls.getName());
            sbM3022h.append('.');
            throw new IllegalArgumentException(sbM3022h.toString());
        }
    }

    /* JADX INFO: renamed from: O4.N$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<D extends Parcelable> extends AbstractC4357N<D[]> {

        /* JADX INFO: renamed from: r */
        public final Class<D[]> f14877r;

        public d(Class<D> cls) {
            super(true);
            if (!Parcelable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Parcelable.").toString());
            }
            try {
                this.f14877r = (Class<D[]>) Class.forName("[L" + cls.getName() + ';');
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: a */
        public final Object mo6680a(String key, Bundle bundle) {
            C19981l.m26525g(bundle, "bundle");
            C19981l.m26525g(key, "key");
            return (Parcelable[]) bundle.get(key);
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: b */
        public final String mo6681b() {
            return this.f14877r.getName();
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: d */
        public final Object mo6688g(String value) {
            C19981l.m26525g(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: e */
        public final void mo6684e(Bundle bundle, String key, Object obj) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            C19981l.m26525g(key, "key");
            this.f14877r.cast(parcelableArr);
            bundle.putParcelableArray(key, parcelableArr);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !d.class.equals(obj.getClass())) {
                return false;
            }
            return C19981l.m26521c(this.f14877r, ((d) obj).f14877r);
        }

        public final int hashCode() {
            return this.f14877r.hashCode();
        }
    }

    /* JADX INFO: renamed from: O4.N$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<D> extends AbstractC4357N<D> {

        /* JADX INFO: renamed from: r */
        public final Class<D> f14878r;

        public e(Class<D> cls) {
            super(true);
            if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
                this.f14878r = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " does not implement Parcelable or Serializable.").toString());
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: a */
        public final Object mo6680a(String key, Bundle bundle) {
            C19981l.m26525g(bundle, "bundle");
            C19981l.m26525g(key, "key");
            return bundle.get(key);
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: b */
        public final String mo6681b() {
            return this.f14878r.getName();
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: d */
        public final D mo6688g(String value) {
            C19981l.m26525g(value, "value");
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: e */
        public final void mo6684e(Bundle bundle, String key, D d10) {
            C19981l.m26525g(key, "key");
            this.f14878r.cast(d10);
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
            return C19981l.m26521c(this.f14878r, ((e) obj).f14878r);
        }

        public final int hashCode() {
            return this.f14878r.hashCode();
        }
    }

    /* JADX INFO: renamed from: O4.N$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f<D extends Serializable> extends AbstractC4357N<D[]> {

        /* JADX INFO: renamed from: r */
        public final Class<D[]> f14879r;

        public f(Class<D> cls) {
            super(true);
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
            }
            try {
                this.f14879r = (Class<D[]>) Class.forName("[L" + cls.getName() + ';');
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: a */
        public final Object mo6680a(String key, Bundle bundle) {
            C19981l.m26525g(bundle, "bundle");
            C19981l.m26525g(key, "key");
            return (Serializable[]) bundle.get(key);
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: b */
        public final String mo6681b() {
            return this.f14879r.getName();
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: d */
        public final Object mo6688g(String value) {
            C19981l.m26525g(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Serializable, java.io.Serializable[], java.lang.Object] */
        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: e */
        public final void mo6684e(Bundle bundle, String key, Object obj) {
            ?? r10 = (Serializable[]) obj;
            C19981l.m26525g(key, "key");
            this.f14879r.cast(r10);
            bundle.putSerializable(key, r10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !f.class.equals(obj.getClass())) {
                return false;
            }
            return C19981l.m26521c(this.f14879r, ((f) obj).f14879r);
        }

        public final int hashCode() {
            return this.f14879r.hashCode();
        }
    }

    public AbstractC4357N(boolean z10) {
        this.f14875a = z10;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo6680a(String str, Bundle bundle);

    /* JADX INFO: renamed from: b */
    public String mo6681b() {
        return "nav_type";
    }

    /* JADX INFO: renamed from: c */
    public Object mo6682c(Object obj, String str) {
        return mo6688g(str);
    }

    /* JADX INFO: renamed from: d */
    public abstract T mo6688g(String str);

    /* JADX INFO: renamed from: e */
    public abstract void mo6684e(Bundle bundle, String str, T t9);

    /* JADX INFO: renamed from: f */
    public String mo6685f(T t9) {
        return String.valueOf(t9);
    }

    public final String toString() {
        return mo6681b();
    }

    /* JADX INFO: renamed from: O4.N$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g<D extends Serializable> extends AbstractC4357N<D> {

        /* JADX INFO: renamed from: r */
        public final Class<D> f14880r;

        public g(Class<D> cls) {
            super(true);
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
            }
            if (!cls.isEnum()) {
                this.f14880r = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " is an Enum. You should use EnumType instead.").toString());
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: a */
        public final Object mo6680a(String key, Bundle bundle) {
            C19981l.m26525g(bundle, "bundle");
            C19981l.m26525g(key, "key");
            return (Serializable) bundle.get(key);
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: b */
        public String mo6681b() {
            return this.f14880r.getName();
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: e */
        public final void mo6684e(Bundle bundle, String key, Object obj) {
            Serializable value = (Serializable) obj;
            C19981l.m26525g(key, "key");
            C19981l.m26525g(value, "value");
            this.f14880r.cast(value);
            bundle.putSerializable(key, value);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            return C19981l.m26521c(this.f14880r, ((g) obj).f14880r);
        }

        @Override // p298O4.AbstractC4357N
        /* JADX INFO: renamed from: g */
        public D mo6688g(String value) {
            C19981l.m26525g(value, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        public final int hashCode() {
            return this.f14880r.hashCode();
        }

        public g(int i10, Class cls) {
            super(false);
            if (Serializable.class.isAssignableFrom(cls)) {
                this.f14880r = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
    }
}
