package androidx.datastore.preferences.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8934j {

    /* JADX INFO: renamed from: a */
    public final AbstractC8932i f31166a;

    /* JADX INFO: renamed from: b */
    public int f31167b;

    /* JADX INFO: renamed from: c */
    public int f31168c;

    /* JADX INFO: renamed from: d */
    public int f31169d = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31170a;

        static {
            int[] iArr = new int[EnumC8949q0.values().length];
            f31170a = iArr;
            try {
                iArr[EnumC8949q0.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31170a[EnumC8949q0.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31170a[EnumC8949q0.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31170a[EnumC8949q0.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31170a[EnumC8949q0.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31170a[EnumC8949q0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f31170a[EnumC8949q0.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f31170a[EnumC8949q0.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f31170a[EnumC8949q0.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f31170a[EnumC8949q0.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f31170a[EnumC8949q0.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f31170a[EnumC8949q0.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f31170a[EnumC8949q0.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f31170a[EnumC8949q0.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f31170a[EnumC8949q0.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f31170a[EnumC8949q0.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f31170a[EnumC8949q0.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public C8934j(AbstractC8932i abstractC8932i) {
        C8959y.m12082a(abstractC8932i, "input");
        this.f31166a = abstractC8932i;
        abstractC8932i.f31131d = this;
    }

    /* JADX INFO: renamed from: y */
    public static void m11909y(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw new C8960z("Failed to parse the message.");
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m11910z(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw new C8960z("Failed to parse the message.");
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m11911a() throws IOException {
        int i10 = this.f31169d;
        if (i10 != 0) {
            this.f31167b = i10;
            this.f31169d = 0;
        } else {
            this.f31167b = this.f31166a.mo11876u();
        }
        int i11 = this.f31167b;
        return (i11 == 0 || i11 == this.f31168c) ? Log.LOG_LEVEL_OFF : i11 >>> 3;
    }

    /* JADX INFO: renamed from: b */
    public final <T> void m11912b(T t9, InterfaceC8927f0<T> interfaceC8927f0, C8944o c8944o) throws IOException {
        int i10 = this.f31168c;
        this.f31168c = ((this.f31167b >>> 3) << 3) | 4;
        try {
            interfaceC8927f0.mo11782f(t9, this, c8944o);
            if (this.f31167b != this.f31168c) {
                throw new C8960z("Failed to parse the message.");
            }
            this.f31168c = i10;
        } catch (Throwable th2) {
            this.f31168c = i10;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final <T> void m11913c(T t9, InterfaceC8927f0<T> interfaceC8927f0, C8944o c8944o) throws IOException {
        AbstractC8932i abstractC8932i = this.f31166a;
        int iMo11877v = abstractC8932i.mo11877v();
        if (abstractC8932i.f31128a >= abstractC8932i.f31129b) {
            throw new C8960z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iMo11860e = abstractC8932i.mo11860e(iMo11877v);
        abstractC8932i.f31128a++;
        interfaceC8927f0.mo11782f(t9, this, c8944o);
        abstractC8932i.mo11856a(0);
        abstractC8932i.f31128a--;
        abstractC8932i.mo11859d(iMo11860e);
    }

    /* JADX INFO: renamed from: d */
    public final void m11914d(List<Boolean> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8924e;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC8932i.mo11861f()));
                    if (abstractC8932i.mo11858c()) {
                        return;
                    } else {
                        iMo11876u = abstractC8932i.mo11876u();
                    }
                } while (iMo11876u == this.f31167b);
                this.f31169d = iMo11876u;
                return;
            }
            if (i10 != 2) {
                throw C8960z.m12086b();
            }
            int iMo11857b = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
            do {
                list.add(Boolean.valueOf(abstractC8932i.mo11861f()));
            } while (abstractC8932i.mo11857b() < iMo11857b);
            m11932v(iMo11857b);
            return;
        }
        C8924e c8924e = (C8924e) list;
        int i11 = this.f31167b & 7;
        if (i11 == 0) {
            do {
                c8924e.m11811e(abstractC8932i.mo11861f());
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u2 = abstractC8932i.mo11876u();
                }
            } while (iMo11876u2 == this.f31167b);
            this.f31169d = iMo11876u2;
            return;
        }
        if (i11 != 2) {
            throw C8960z.m12086b();
        }
        int iMo11857b2 = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
        do {
            c8924e.m11811e(abstractC8932i.mo11861f());
        } while (abstractC8932i.mo11857b() < iMo11857b2);
        m11932v(iMo11857b2);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC8930h m11915e() throws IOException {
        m11933w(2);
        return this.f31166a.mo11862g();
    }

    /* JADX INFO: renamed from: f */
    public final void m11916f(List<AbstractC8930h> list) throws IOException {
        int iMo11876u;
        if ((this.f31167b & 7) != 2) {
            throw C8960z.m12086b();
        }
        do {
            list.add(m11915e());
            AbstractC8932i abstractC8932i = this.f31166a;
            if (abstractC8932i.mo11858c()) {
                return;
            } else {
                iMo11876u = abstractC8932i.mo11876u();
            }
        } while (iMo11876u == this.f31167b);
        this.f31169d = iMo11876u;
    }

    /* JADX INFO: renamed from: g */
    public final void m11917g(List<Double> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8940m;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 1) {
                do {
                    list.add(Double.valueOf(abstractC8932i.mo11863h()));
                    if (abstractC8932i.mo11858c()) {
                        return;
                    } else {
                        iMo11876u = abstractC8932i.mo11876u();
                    }
                } while (iMo11876u == this.f31167b);
                this.f31169d = iMo11876u;
                return;
            }
            if (i10 != 2) {
                throw C8960z.m12086b();
            }
            int iMo11877v = abstractC8932i.mo11877v();
            m11910z(iMo11877v);
            int iMo11857b = abstractC8932i.mo11857b() + iMo11877v;
            do {
                list.add(Double.valueOf(abstractC8932i.mo11863h()));
            } while (abstractC8932i.mo11857b() < iMo11857b);
            return;
        }
        C8940m c8940m = (C8940m) list;
        int i11 = this.f31167b & 7;
        if (i11 == 1) {
            do {
                c8940m.m11997e(abstractC8932i.mo11863h());
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u2 = abstractC8932i.mo11876u();
                }
            } while (iMo11876u2 == this.f31167b);
            this.f31169d = iMo11876u2;
            return;
        }
        if (i11 != 2) {
            throw C8960z.m12086b();
        }
        int iMo11877v2 = abstractC8932i.mo11877v();
        m11910z(iMo11877v2);
        int iMo11857b2 = abstractC8932i.mo11857b() + iMo11877v2;
        do {
            c8940m.m11997e(abstractC8932i.mo11863h());
        } while (abstractC8932i.mo11857b() < iMo11857b2);
    }

    /* JADX INFO: renamed from: h */
    public final void m11918h(List<Integer> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8958x;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC8932i.mo11864i()));
                    if (abstractC8932i.mo11858c()) {
                        return;
                    } else {
                        iMo11876u = abstractC8932i.mo11876u();
                    }
                } while (iMo11876u == this.f31167b);
                this.f31169d = iMo11876u;
                return;
            }
            if (i10 != 2) {
                throw C8960z.m12086b();
            }
            int iMo11857b = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
            do {
                list.add(Integer.valueOf(abstractC8932i.mo11864i()));
            } while (abstractC8932i.mo11857b() < iMo11857b);
            m11932v(iMo11857b);
            return;
        }
        C8958x c8958x = (C8958x) list;
        int i11 = this.f31167b & 7;
        if (i11 == 0) {
            do {
                c8958x.m12079e(abstractC8932i.mo11864i());
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u2 = abstractC8932i.mo11876u();
                }
            } while (iMo11876u2 == this.f31167b);
            this.f31169d = iMo11876u2;
            return;
        }
        if (i11 != 2) {
            throw C8960z.m12086b();
        }
        int iMo11857b2 = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
        do {
            c8958x.m12079e(abstractC8932i.mo11864i());
        } while (abstractC8932i.mo11857b() < iMo11857b2);
        m11932v(iMo11857b2);
    }

    /* JADX INFO: renamed from: i */
    public final Object m11919i(EnumC8949q0 enumC8949q0, Class<?> cls, C8944o c8944o) throws IOException {
        int i10 = a.f31170a[enumC8949q0.ordinal()];
        AbstractC8932i abstractC8932i = this.f31166a;
        switch (i10) {
            case 1:
                m11933w(0);
                return Boolean.valueOf(abstractC8932i.mo11861f());
            case 2:
                return m11915e();
            case 3:
                m11933w(1);
                return Double.valueOf(abstractC8932i.mo11863h());
            case 4:
                m11933w(0);
                return Integer.valueOf(abstractC8932i.mo11864i());
            case 5:
                m11933w(5);
                return Integer.valueOf(abstractC8932i.mo11865j());
            case 6:
                m11933w(1);
                return Long.valueOf(abstractC8932i.mo11866k());
            case 7:
                m11933w(5);
                return Float.valueOf(abstractC8932i.mo11867l());
            case 8:
                m11933w(0);
                return Integer.valueOf(abstractC8932i.mo11868m());
            case 9:
                m11933w(0);
                return Long.valueOf(abstractC8932i.mo11869n());
            case 10:
                m11933w(2);
                InterfaceC8927f0 interfaceC8927f0M11808a = C8921c0.f31102c.m11808a(cls);
                Object objMo11780d = interfaceC8927f0M11808a.mo11780d();
                m11913c(objMo11780d, interfaceC8927f0M11808a, c8944o);
                interfaceC8927f0M11808a.mo11778b(objMo11780d);
                return objMo11780d;
            case 11:
                m11933w(5);
                return Integer.valueOf(abstractC8932i.mo11870o());
            case 12:
                m11933w(1);
                return Long.valueOf(abstractC8932i.mo11871p());
            case 13:
                m11933w(0);
                return Integer.valueOf(abstractC8932i.mo11872q());
            case 14:
                m11933w(0);
                return Long.valueOf(abstractC8932i.mo11873r());
            case 15:
                m11933w(2);
                return abstractC8932i.mo11875t();
            case 16:
                m11933w(0);
                return Integer.valueOf(abstractC8932i.mo11877v());
            case 17:
                m11933w(0);
                return Long.valueOf(abstractC8932i.mo11878w());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m11920j(List<Integer> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8958x;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 2) {
                int iMo11877v = abstractC8932i.mo11877v();
                m11909y(iMo11877v);
                int iMo11857b = abstractC8932i.mo11857b() + iMo11877v;
                do {
                    list.add(Integer.valueOf(abstractC8932i.mo11865j()));
                } while (abstractC8932i.mo11857b() < iMo11857b);
                return;
            }
            if (i10 != 5) {
                throw C8960z.m12086b();
            }
            do {
                list.add(Integer.valueOf(abstractC8932i.mo11865j()));
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u = abstractC8932i.mo11876u();
                }
            } while (iMo11876u == this.f31167b);
            this.f31169d = iMo11876u;
            return;
        }
        C8958x c8958x = (C8958x) list;
        int i11 = this.f31167b & 7;
        if (i11 == 2) {
            int iMo11877v2 = abstractC8932i.mo11877v();
            m11909y(iMo11877v2);
            int iMo11857b2 = abstractC8932i.mo11857b() + iMo11877v2;
            do {
                c8958x.m12079e(abstractC8932i.mo11865j());
            } while (abstractC8932i.mo11857b() < iMo11857b2);
            return;
        }
        if (i11 != 5) {
            throw C8960z.m12086b();
        }
        do {
            c8958x.m12079e(abstractC8932i.mo11865j());
            if (abstractC8932i.mo11858c()) {
                return;
            } else {
                iMo11876u2 = abstractC8932i.mo11876u();
            }
        } while (iMo11876u2 == this.f31167b);
        this.f31169d = iMo11876u2;
    }

    /* JADX INFO: renamed from: k */
    public final void m11921k(List<Long> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8898H;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC8932i.mo11866k()));
                    if (abstractC8932i.mo11858c()) {
                        return;
                    } else {
                        iMo11876u = abstractC8932i.mo11876u();
                    }
                } while (iMo11876u == this.f31167b);
                this.f31169d = iMo11876u;
                return;
            }
            if (i10 != 2) {
                throw C8960z.m12086b();
            }
            int iMo11877v = abstractC8932i.mo11877v();
            m11910z(iMo11877v);
            int iMo11857b = abstractC8932i.mo11857b() + iMo11877v;
            do {
                list.add(Long.valueOf(abstractC8932i.mo11866k()));
            } while (abstractC8932i.mo11857b() < iMo11857b);
            return;
        }
        C8898H c8898h = (C8898H) list;
        int i11 = this.f31167b & 7;
        if (i11 == 1) {
            do {
                c8898h.m11730e(abstractC8932i.mo11866k());
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u2 = abstractC8932i.mo11876u();
                }
            } while (iMo11876u2 == this.f31167b);
            this.f31169d = iMo11876u2;
            return;
        }
        if (i11 != 2) {
            throw C8960z.m12086b();
        }
        int iMo11877v2 = abstractC8932i.mo11877v();
        m11910z(iMo11877v2);
        int iMo11857b2 = abstractC8932i.mo11857b() + iMo11877v2;
        do {
            c8898h.m11730e(abstractC8932i.mo11866k());
        } while (abstractC8932i.mo11857b() < iMo11857b2);
    }

    /* JADX INFO: renamed from: l */
    public final void m11922l(List<Float> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8955u;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 2) {
                int iMo11877v = abstractC8932i.mo11877v();
                m11909y(iMo11877v);
                int iMo11857b = abstractC8932i.mo11857b() + iMo11877v;
                do {
                    list.add(Float.valueOf(abstractC8932i.mo11867l()));
                } while (abstractC8932i.mo11857b() < iMo11857b);
                return;
            }
            if (i10 != 5) {
                throw C8960z.m12086b();
            }
            do {
                list.add(Float.valueOf(abstractC8932i.mo11867l()));
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u = abstractC8932i.mo11876u();
                }
            } while (iMo11876u == this.f31167b);
            this.f31169d = iMo11876u;
            return;
        }
        C8955u c8955u = (C8955u) list;
        int i11 = this.f31167b & 7;
        if (i11 == 2) {
            int iMo11877v2 = abstractC8932i.mo11877v();
            m11909y(iMo11877v2);
            int iMo11857b2 = abstractC8932i.mo11857b() + iMo11877v2;
            do {
                c8955u.m12067e(abstractC8932i.mo11867l());
            } while (abstractC8932i.mo11857b() < iMo11857b2);
            return;
        }
        if (i11 != 5) {
            throw C8960z.m12086b();
        }
        do {
            c8955u.m12067e(abstractC8932i.mo11867l());
            if (abstractC8932i.mo11858c()) {
                return;
            } else {
                iMo11876u2 = abstractC8932i.mo11876u();
            }
        } while (iMo11876u2 == this.f31167b);
        this.f31169d = iMo11876u2;
    }

    /* JADX INFO: renamed from: m */
    public final void m11923m(List<Integer> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8958x;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC8932i.mo11868m()));
                    if (abstractC8932i.mo11858c()) {
                        return;
                    } else {
                        iMo11876u = abstractC8932i.mo11876u();
                    }
                } while (iMo11876u == this.f31167b);
                this.f31169d = iMo11876u;
                return;
            }
            if (i10 != 2) {
                throw C8960z.m12086b();
            }
            int iMo11857b = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
            do {
                list.add(Integer.valueOf(abstractC8932i.mo11868m()));
            } while (abstractC8932i.mo11857b() < iMo11857b);
            m11932v(iMo11857b);
            return;
        }
        C8958x c8958x = (C8958x) list;
        int i11 = this.f31167b & 7;
        if (i11 == 0) {
            do {
                c8958x.m12079e(abstractC8932i.mo11868m());
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u2 = abstractC8932i.mo11876u();
                }
            } while (iMo11876u2 == this.f31167b);
            this.f31169d = iMo11876u2;
            return;
        }
        if (i11 != 2) {
            throw C8960z.m12086b();
        }
        int iMo11857b2 = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
        do {
            c8958x.m12079e(abstractC8932i.mo11868m());
        } while (abstractC8932i.mo11857b() < iMo11857b2);
        m11932v(iMo11857b2);
    }

    /* JADX INFO: renamed from: n */
    public final void m11924n(List<Long> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8898H;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC8932i.mo11869n()));
                    if (abstractC8932i.mo11858c()) {
                        return;
                    } else {
                        iMo11876u = abstractC8932i.mo11876u();
                    }
                } while (iMo11876u == this.f31167b);
                this.f31169d = iMo11876u;
                return;
            }
            if (i10 != 2) {
                throw C8960z.m12086b();
            }
            int iMo11857b = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
            do {
                list.add(Long.valueOf(abstractC8932i.mo11869n()));
            } while (abstractC8932i.mo11857b() < iMo11857b);
            m11932v(iMo11857b);
            return;
        }
        C8898H c8898h = (C8898H) list;
        int i11 = this.f31167b & 7;
        if (i11 == 0) {
            do {
                c8898h.m11730e(abstractC8932i.mo11869n());
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u2 = abstractC8932i.mo11876u();
                }
            } while (iMo11876u2 == this.f31167b);
            this.f31169d = iMo11876u2;
            return;
        }
        if (i11 != 2) {
            throw C8960z.m12086b();
        }
        int iMo11857b2 = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
        do {
            c8898h.m11730e(abstractC8932i.mo11869n());
        } while (abstractC8932i.mo11857b() < iMo11857b2);
        m11932v(iMo11857b2);
    }

    /* JADX INFO: renamed from: o */
    public final void m11925o(List<Integer> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8958x;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 2) {
                int iMo11877v = abstractC8932i.mo11877v();
                m11909y(iMo11877v);
                int iMo11857b = abstractC8932i.mo11857b() + iMo11877v;
                do {
                    list.add(Integer.valueOf(abstractC8932i.mo11870o()));
                } while (abstractC8932i.mo11857b() < iMo11857b);
                return;
            }
            if (i10 != 5) {
                throw C8960z.m12086b();
            }
            do {
                list.add(Integer.valueOf(abstractC8932i.mo11870o()));
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u = abstractC8932i.mo11876u();
                }
            } while (iMo11876u == this.f31167b);
            this.f31169d = iMo11876u;
            return;
        }
        C8958x c8958x = (C8958x) list;
        int i11 = this.f31167b & 7;
        if (i11 == 2) {
            int iMo11877v2 = abstractC8932i.mo11877v();
            m11909y(iMo11877v2);
            int iMo11857b2 = abstractC8932i.mo11857b() + iMo11877v2;
            do {
                c8958x.m12079e(abstractC8932i.mo11870o());
            } while (abstractC8932i.mo11857b() < iMo11857b2);
            return;
        }
        if (i11 != 5) {
            throw C8960z.m12086b();
        }
        do {
            c8958x.m12079e(abstractC8932i.mo11870o());
            if (abstractC8932i.mo11858c()) {
                return;
            } else {
                iMo11876u2 = abstractC8932i.mo11876u();
            }
        } while (iMo11876u2 == this.f31167b);
        this.f31169d = iMo11876u2;
    }

    /* JADX INFO: renamed from: p */
    public final void m11926p(List<Long> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8898H;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC8932i.mo11871p()));
                    if (abstractC8932i.mo11858c()) {
                        return;
                    } else {
                        iMo11876u = abstractC8932i.mo11876u();
                    }
                } while (iMo11876u == this.f31167b);
                this.f31169d = iMo11876u;
                return;
            }
            if (i10 != 2) {
                throw C8960z.m12086b();
            }
            int iMo11877v = abstractC8932i.mo11877v();
            m11910z(iMo11877v);
            int iMo11857b = abstractC8932i.mo11857b() + iMo11877v;
            do {
                list.add(Long.valueOf(abstractC8932i.mo11871p()));
            } while (abstractC8932i.mo11857b() < iMo11857b);
            return;
        }
        C8898H c8898h = (C8898H) list;
        int i11 = this.f31167b & 7;
        if (i11 == 1) {
            do {
                c8898h.m11730e(abstractC8932i.mo11871p());
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u2 = abstractC8932i.mo11876u();
                }
            } while (iMo11876u2 == this.f31167b);
            this.f31169d = iMo11876u2;
            return;
        }
        if (i11 != 2) {
            throw C8960z.m12086b();
        }
        int iMo11877v2 = abstractC8932i.mo11877v();
        m11910z(iMo11877v2);
        int iMo11857b2 = abstractC8932i.mo11857b() + iMo11877v2;
        do {
            c8898h.m11730e(abstractC8932i.mo11871p());
        } while (abstractC8932i.mo11857b() < iMo11857b2);
    }

    /* JADX INFO: renamed from: q */
    public final void m11927q(List<Integer> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8958x;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC8932i.mo11872q()));
                    if (abstractC8932i.mo11858c()) {
                        return;
                    } else {
                        iMo11876u = abstractC8932i.mo11876u();
                    }
                } while (iMo11876u == this.f31167b);
                this.f31169d = iMo11876u;
                return;
            }
            if (i10 != 2) {
                throw C8960z.m12086b();
            }
            int iMo11857b = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
            do {
                list.add(Integer.valueOf(abstractC8932i.mo11872q()));
            } while (abstractC8932i.mo11857b() < iMo11857b);
            m11932v(iMo11857b);
            return;
        }
        C8958x c8958x = (C8958x) list;
        int i11 = this.f31167b & 7;
        if (i11 == 0) {
            do {
                c8958x.m12079e(abstractC8932i.mo11872q());
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u2 = abstractC8932i.mo11876u();
                }
            } while (iMo11876u2 == this.f31167b);
            this.f31169d = iMo11876u2;
            return;
        }
        if (i11 != 2) {
            throw C8960z.m12086b();
        }
        int iMo11857b2 = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
        do {
            c8958x.m12079e(abstractC8932i.mo11872q());
        } while (abstractC8932i.mo11857b() < iMo11857b2);
        m11932v(iMo11857b2);
    }

    /* JADX INFO: renamed from: r */
    public final void m11928r(List<Long> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8898H;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC8932i.mo11873r()));
                    if (abstractC8932i.mo11858c()) {
                        return;
                    } else {
                        iMo11876u = abstractC8932i.mo11876u();
                    }
                } while (iMo11876u == this.f31167b);
                this.f31169d = iMo11876u;
                return;
            }
            if (i10 != 2) {
                throw C8960z.m12086b();
            }
            int iMo11857b = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
            do {
                list.add(Long.valueOf(abstractC8932i.mo11873r()));
            } while (abstractC8932i.mo11857b() < iMo11857b);
            m11932v(iMo11857b);
            return;
        }
        C8898H c8898h = (C8898H) list;
        int i11 = this.f31167b & 7;
        if (i11 == 0) {
            do {
                c8898h.m11730e(abstractC8932i.mo11873r());
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u2 = abstractC8932i.mo11876u();
                }
            } while (iMo11876u2 == this.f31167b);
            this.f31169d = iMo11876u2;
            return;
        }
        if (i11 != 2) {
            throw C8960z.m12086b();
        }
        int iMo11857b2 = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
        do {
            c8898h.m11730e(abstractC8932i.mo11873r());
        } while (abstractC8932i.mo11857b() < iMo11857b2);
        m11932v(iMo11857b2);
    }

    /* JADX INFO: renamed from: s */
    public final void m11929s(List<String> list, boolean z10) throws IOException {
        String strMo11874s;
        int iMo11876u;
        int iMo11876u2;
        if ((this.f31167b & 7) != 2) {
            throw C8960z.m12086b();
        }
        boolean z11 = list instanceof InterfaceC8894D;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (z11 && !z10) {
            InterfaceC8894D interfaceC8894D = (InterfaceC8894D) list;
            do {
                m11915e();
                interfaceC8894D.m11726z();
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u2 = abstractC8932i.mo11876u();
                }
            } while (iMo11876u2 == this.f31167b);
            this.f31169d = iMo11876u2;
            return;
        }
        do {
            if (z10) {
                m11933w(2);
                strMo11874s = abstractC8932i.mo11875t();
            } else {
                m11933w(2);
                strMo11874s = abstractC8932i.mo11874s();
            }
            list.add(strMo11874s);
            if (abstractC8932i.mo11858c()) {
                return;
            } else {
                iMo11876u = abstractC8932i.mo11876u();
            }
        } while (iMo11876u == this.f31167b);
        this.f31169d = iMo11876u;
    }

    /* JADX INFO: renamed from: t */
    public final void m11930t(List<Integer> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8958x;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC8932i.mo11877v()));
                    if (abstractC8932i.mo11858c()) {
                        return;
                    } else {
                        iMo11876u = abstractC8932i.mo11876u();
                    }
                } while (iMo11876u == this.f31167b);
                this.f31169d = iMo11876u;
                return;
            }
            if (i10 != 2) {
                throw C8960z.m12086b();
            }
            int iMo11857b = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
            do {
                list.add(Integer.valueOf(abstractC8932i.mo11877v()));
            } while (abstractC8932i.mo11857b() < iMo11857b);
            m11932v(iMo11857b);
            return;
        }
        C8958x c8958x = (C8958x) list;
        int i11 = this.f31167b & 7;
        if (i11 == 0) {
            do {
                c8958x.m12079e(abstractC8932i.mo11877v());
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u2 = abstractC8932i.mo11876u();
                }
            } while (iMo11876u2 == this.f31167b);
            this.f31169d = iMo11876u2;
            return;
        }
        if (i11 != 2) {
            throw C8960z.m12086b();
        }
        int iMo11857b2 = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
        do {
            c8958x.m12079e(abstractC8932i.mo11877v());
        } while (abstractC8932i.mo11857b() < iMo11857b2);
        m11932v(iMo11857b2);
    }

    /* JADX INFO: renamed from: u */
    public final void m11931u(List<Long> list) throws IOException {
        int iMo11876u;
        int iMo11876u2;
        boolean z10 = list instanceof C8898H;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (!z10) {
            int i10 = this.f31167b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC8932i.mo11878w()));
                    if (abstractC8932i.mo11858c()) {
                        return;
                    } else {
                        iMo11876u = abstractC8932i.mo11876u();
                    }
                } while (iMo11876u == this.f31167b);
                this.f31169d = iMo11876u;
                return;
            }
            if (i10 != 2) {
                throw C8960z.m12086b();
            }
            int iMo11857b = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
            do {
                list.add(Long.valueOf(abstractC8932i.mo11878w()));
            } while (abstractC8932i.mo11857b() < iMo11857b);
            m11932v(iMo11857b);
            return;
        }
        C8898H c8898h = (C8898H) list;
        int i11 = this.f31167b & 7;
        if (i11 == 0) {
            do {
                c8898h.m11730e(abstractC8932i.mo11878w());
                if (abstractC8932i.mo11858c()) {
                    return;
                } else {
                    iMo11876u2 = abstractC8932i.mo11876u();
                }
            } while (iMo11876u2 == this.f31167b);
            this.f31169d = iMo11876u2;
            return;
        }
        if (i11 != 2) {
            throw C8960z.m12086b();
        }
        int iMo11857b2 = abstractC8932i.mo11857b() + abstractC8932i.mo11877v();
        do {
            c8898h.m11730e(abstractC8932i.mo11878w());
        } while (abstractC8932i.mo11857b() < iMo11857b2);
        m11932v(iMo11857b2);
    }

    /* JADX INFO: renamed from: v */
    public final void m11932v(int i10) throws IOException {
        if (this.f31166a.mo11857b() != i10) {
            throw C8960z.m12089e();
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m11933w(int i10) throws IOException {
        if ((this.f31167b & 7) != i10) {
            throw C8960z.m12086b();
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m11934x() throws IOException {
        int i10;
        AbstractC8932i abstractC8932i = this.f31166a;
        if (abstractC8932i.mo11858c() || (i10 = this.f31167b) == this.f31168c) {
            return false;
        }
        return abstractC8932i.mo11879x(i10);
    }
}
