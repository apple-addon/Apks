package androidx.datastore.preferences.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2837j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2836i f30710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30713d = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30714a;

        static {
            int[] iArr = new int[q0.values().length];
            f30714a = iArr;
            try {
                iArr[q0.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30714a[q0.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30714a[q0.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30714a[q0.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30714a[q0.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30714a[q0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f30714a[q0.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f30714a[q0.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f30714a[q0.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f30714a[q0.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f30714a[q0.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f30714a[q0.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f30714a[q0.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f30714a[q0.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f30714a[q0.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f30714a[q0.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f30714a[q0.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public C2837j(AbstractC2836i abstractC2836i) {
        C2851y.a(abstractC2836i, "input");
        this.f30710a = abstractC2836i;
        abstractC2836i.f30676d = this;
    }

    public static void y(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw new C2852z("Failed to parse the message.");
        }
    }

    public static void z(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw new C2852z("Failed to parse the message.");
        }
    }

    public final int a() throws IOException {
        int i10 = this.f30713d;
        if (i10 != 0) {
            this.f30711b = i10;
            this.f30713d = 0;
        } else {
            this.f30711b = this.f30710a.u();
        }
        int i11 = this.f30711b;
        return (i11 == 0 || i11 == this.f30712c) ? Log.LOG_LEVEL_OFF : i11 >>> 3;
    }

    public final <T> void b(T t9, f0<T> f0Var, C2842o c2842o) throws IOException {
        int i10 = this.f30712c;
        this.f30712c = ((this.f30711b >>> 3) << 3) | 4;
        try {
            f0Var.f(t9, this, c2842o);
            if (this.f30711b != this.f30712c) {
                throw new C2852z("Failed to parse the message.");
            }
            this.f30712c = i10;
        } catch (Throwable th2) {
            this.f30712c = i10;
            throw th2;
        }
    }

    public final <T> void c(T t9, f0<T> f0Var, C2842o c2842o) throws IOException {
        AbstractC2836i abstractC2836i = this.f30710a;
        int iV = abstractC2836i.v();
        if (abstractC2836i.f30673a >= abstractC2836i.f30674b) {
            throw new C2852z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iE = abstractC2836i.e(iV);
        abstractC2836i.f30673a++;
        f0Var.f(t9, this, c2842o);
        abstractC2836i.a(0);
        abstractC2836i.f30673a--;
        abstractC2836i.d(iE);
    }

    public final void d(List<Boolean> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof C2832e;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC2836i.f()));
                    if (abstractC2836i.c()) {
                        return;
                    } else {
                        iU = abstractC2836i.u();
                    }
                } while (iU == this.f30711b);
                this.f30713d = iU;
                return;
            }
            if (i10 != 2) {
                throw C2852z.b();
            }
            int iB = abstractC2836i.b() + abstractC2836i.v();
            do {
                list.add(Boolean.valueOf(abstractC2836i.f()));
            } while (abstractC2836i.b() < iB);
            v(iB);
            return;
        }
        C2832e c2832e = (C2832e) list;
        int i11 = this.f30711b & 7;
        if (i11 == 0) {
            do {
                c2832e.e(abstractC2836i.f());
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU2 = abstractC2836i.u();
                }
            } while (iU2 == this.f30711b);
            this.f30713d = iU2;
            return;
        }
        if (i11 != 2) {
            throw C2852z.b();
        }
        int iB2 = abstractC2836i.b() + abstractC2836i.v();
        do {
            c2832e.e(abstractC2836i.f());
        } while (abstractC2836i.b() < iB2);
        v(iB2);
    }

    public final AbstractC2835h e() throws IOException {
        w(2);
        return this.f30710a.g();
    }

    public final void f(List<AbstractC2835h> list) throws IOException {
        int iU;
        if ((this.f30711b & 7) != 2) {
            throw C2852z.b();
        }
        do {
            list.add(e());
            AbstractC2836i abstractC2836i = this.f30710a;
            if (abstractC2836i.c()) {
                return;
            } else {
                iU = abstractC2836i.u();
            }
        } while (iU == this.f30711b);
        this.f30713d = iU;
    }

    public final void g(List<Double> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof C2840m;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 1) {
                do {
                    list.add(Double.valueOf(abstractC2836i.h()));
                    if (abstractC2836i.c()) {
                        return;
                    } else {
                        iU = abstractC2836i.u();
                    }
                } while (iU == this.f30711b);
                this.f30713d = iU;
                return;
            }
            if (i10 != 2) {
                throw C2852z.b();
            }
            int iV = abstractC2836i.v();
            z(iV);
            int iB = abstractC2836i.b() + iV;
            do {
                list.add(Double.valueOf(abstractC2836i.h()));
            } while (abstractC2836i.b() < iB);
            return;
        }
        C2840m c2840m = (C2840m) list;
        int i11 = this.f30711b & 7;
        if (i11 == 1) {
            do {
                c2840m.e(abstractC2836i.h());
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU2 = abstractC2836i.u();
                }
            } while (iU2 == this.f30711b);
            this.f30713d = iU2;
            return;
        }
        if (i11 != 2) {
            throw C2852z.b();
        }
        int iV2 = abstractC2836i.v();
        z(iV2);
        int iB2 = abstractC2836i.b() + iV2;
        do {
            c2840m.e(abstractC2836i.h());
        } while (abstractC2836i.b() < iB2);
    }

    public final void h(List<Integer> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof C2850x;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2836i.i()));
                    if (abstractC2836i.c()) {
                        return;
                    } else {
                        iU = abstractC2836i.u();
                    }
                } while (iU == this.f30711b);
                this.f30713d = iU;
                return;
            }
            if (i10 != 2) {
                throw C2852z.b();
            }
            int iB = abstractC2836i.b() + abstractC2836i.v();
            do {
                list.add(Integer.valueOf(abstractC2836i.i()));
            } while (abstractC2836i.b() < iB);
            v(iB);
            return;
        }
        C2850x c2850x = (C2850x) list;
        int i11 = this.f30711b & 7;
        if (i11 == 0) {
            do {
                c2850x.e(abstractC2836i.i());
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU2 = abstractC2836i.u();
                }
            } while (iU2 == this.f30711b);
            this.f30713d = iU2;
            return;
        }
        if (i11 != 2) {
            throw C2852z.b();
        }
        int iB2 = abstractC2836i.b() + abstractC2836i.v();
        do {
            c2850x.e(abstractC2836i.i());
        } while (abstractC2836i.b() < iB2);
        v(iB2);
    }

    public final Object i(q0 q0Var, Class<?> cls, C2842o c2842o) throws IOException {
        int i10 = a.f30714a[q0Var.ordinal()];
        AbstractC2836i abstractC2836i = this.f30710a;
        switch (i10) {
            case 1:
                w(0);
                return Boolean.valueOf(abstractC2836i.f());
            case 2:
                return e();
            case 3:
                w(1);
                return Double.valueOf(abstractC2836i.h());
            case 4:
                w(0);
                return Integer.valueOf(abstractC2836i.i());
            case 5:
                w(5);
                return Integer.valueOf(abstractC2836i.j());
            case 6:
                w(1);
                return Long.valueOf(abstractC2836i.k());
            case 7:
                w(5);
                return Float.valueOf(abstractC2836i.l());
            case 8:
                w(0);
                return Integer.valueOf(abstractC2836i.m());
            case 9:
                w(0);
                return Long.valueOf(abstractC2836i.n());
            case 10:
                w(2);
                f0 f0VarA = c0.f30647c.a(cls);
                Object objD = f0VarA.d();
                c(objD, f0VarA, c2842o);
                f0VarA.b(objD);
                return objD;
            case 11:
                w(5);
                return Integer.valueOf(abstractC2836i.o());
            case 12:
                w(1);
                return Long.valueOf(abstractC2836i.p());
            case 13:
                w(0);
                return Integer.valueOf(abstractC2836i.q());
            case 14:
                w(0);
                return Long.valueOf(abstractC2836i.r());
            case 15:
                w(2);
                return abstractC2836i.t();
            case 16:
                w(0);
                return Integer.valueOf(abstractC2836i.v());
            case 17:
                w(0);
                return Long.valueOf(abstractC2836i.w());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    public final void j(List<Integer> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof C2850x;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 2) {
                int iV = abstractC2836i.v();
                y(iV);
                int iB = abstractC2836i.b() + iV;
                do {
                    list.add(Integer.valueOf(abstractC2836i.j()));
                } while (abstractC2836i.b() < iB);
                return;
            }
            if (i10 != 5) {
                throw C2852z.b();
            }
            do {
                list.add(Integer.valueOf(abstractC2836i.j()));
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU = abstractC2836i.u();
                }
            } while (iU == this.f30711b);
            this.f30713d = iU;
            return;
        }
        C2850x c2850x = (C2850x) list;
        int i11 = this.f30711b & 7;
        if (i11 == 2) {
            int iV2 = abstractC2836i.v();
            y(iV2);
            int iB2 = abstractC2836i.b() + iV2;
            do {
                c2850x.e(abstractC2836i.j());
            } while (abstractC2836i.b() < iB2);
            return;
        }
        if (i11 != 5) {
            throw C2852z.b();
        }
        do {
            c2850x.e(abstractC2836i.j());
            if (abstractC2836i.c()) {
                return;
            } else {
                iU2 = abstractC2836i.u();
            }
        } while (iU2 == this.f30711b);
        this.f30713d = iU2;
    }

    public final void k(List<Long> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof H;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC2836i.k()));
                    if (abstractC2836i.c()) {
                        return;
                    } else {
                        iU = abstractC2836i.u();
                    }
                } while (iU == this.f30711b);
                this.f30713d = iU;
                return;
            }
            if (i10 != 2) {
                throw C2852z.b();
            }
            int iV = abstractC2836i.v();
            z(iV);
            int iB = abstractC2836i.b() + iV;
            do {
                list.add(Long.valueOf(abstractC2836i.k()));
            } while (abstractC2836i.b() < iB);
            return;
        }
        H h3 = (H) list;
        int i11 = this.f30711b & 7;
        if (i11 == 1) {
            do {
                h3.e(abstractC2836i.k());
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU2 = abstractC2836i.u();
                }
            } while (iU2 == this.f30711b);
            this.f30713d = iU2;
            return;
        }
        if (i11 != 2) {
            throw C2852z.b();
        }
        int iV2 = abstractC2836i.v();
        z(iV2);
        int iB2 = abstractC2836i.b() + iV2;
        do {
            h3.e(abstractC2836i.k());
        } while (abstractC2836i.b() < iB2);
    }

    public final void l(List<Float> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof C2847u;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 2) {
                int iV = abstractC2836i.v();
                y(iV);
                int iB = abstractC2836i.b() + iV;
                do {
                    list.add(Float.valueOf(abstractC2836i.l()));
                } while (abstractC2836i.b() < iB);
                return;
            }
            if (i10 != 5) {
                throw C2852z.b();
            }
            do {
                list.add(Float.valueOf(abstractC2836i.l()));
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU = abstractC2836i.u();
                }
            } while (iU == this.f30711b);
            this.f30713d = iU;
            return;
        }
        C2847u c2847u = (C2847u) list;
        int i11 = this.f30711b & 7;
        if (i11 == 2) {
            int iV2 = abstractC2836i.v();
            y(iV2);
            int iB2 = abstractC2836i.b() + iV2;
            do {
                c2847u.e(abstractC2836i.l());
            } while (abstractC2836i.b() < iB2);
            return;
        }
        if (i11 != 5) {
            throw C2852z.b();
        }
        do {
            c2847u.e(abstractC2836i.l());
            if (abstractC2836i.c()) {
                return;
            } else {
                iU2 = abstractC2836i.u();
            }
        } while (iU2 == this.f30711b);
        this.f30713d = iU2;
    }

    public final void m(List<Integer> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof C2850x;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2836i.m()));
                    if (abstractC2836i.c()) {
                        return;
                    } else {
                        iU = abstractC2836i.u();
                    }
                } while (iU == this.f30711b);
                this.f30713d = iU;
                return;
            }
            if (i10 != 2) {
                throw C2852z.b();
            }
            int iB = abstractC2836i.b() + abstractC2836i.v();
            do {
                list.add(Integer.valueOf(abstractC2836i.m()));
            } while (abstractC2836i.b() < iB);
            v(iB);
            return;
        }
        C2850x c2850x = (C2850x) list;
        int i11 = this.f30711b & 7;
        if (i11 == 0) {
            do {
                c2850x.e(abstractC2836i.m());
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU2 = abstractC2836i.u();
                }
            } while (iU2 == this.f30711b);
            this.f30713d = iU2;
            return;
        }
        if (i11 != 2) {
            throw C2852z.b();
        }
        int iB2 = abstractC2836i.b() + abstractC2836i.v();
        do {
            c2850x.e(abstractC2836i.m());
        } while (abstractC2836i.b() < iB2);
        v(iB2);
    }

    public final void n(List<Long> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof H;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC2836i.n()));
                    if (abstractC2836i.c()) {
                        return;
                    } else {
                        iU = abstractC2836i.u();
                    }
                } while (iU == this.f30711b);
                this.f30713d = iU;
                return;
            }
            if (i10 != 2) {
                throw C2852z.b();
            }
            int iB = abstractC2836i.b() + abstractC2836i.v();
            do {
                list.add(Long.valueOf(abstractC2836i.n()));
            } while (abstractC2836i.b() < iB);
            v(iB);
            return;
        }
        H h3 = (H) list;
        int i11 = this.f30711b & 7;
        if (i11 == 0) {
            do {
                h3.e(abstractC2836i.n());
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU2 = abstractC2836i.u();
                }
            } while (iU2 == this.f30711b);
            this.f30713d = iU2;
            return;
        }
        if (i11 != 2) {
            throw C2852z.b();
        }
        int iB2 = abstractC2836i.b() + abstractC2836i.v();
        do {
            h3.e(abstractC2836i.n());
        } while (abstractC2836i.b() < iB2);
        v(iB2);
    }

    public final void o(List<Integer> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof C2850x;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 2) {
                int iV = abstractC2836i.v();
                y(iV);
                int iB = abstractC2836i.b() + iV;
                do {
                    list.add(Integer.valueOf(abstractC2836i.o()));
                } while (abstractC2836i.b() < iB);
                return;
            }
            if (i10 != 5) {
                throw C2852z.b();
            }
            do {
                list.add(Integer.valueOf(abstractC2836i.o()));
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU = abstractC2836i.u();
                }
            } while (iU == this.f30711b);
            this.f30713d = iU;
            return;
        }
        C2850x c2850x = (C2850x) list;
        int i11 = this.f30711b & 7;
        if (i11 == 2) {
            int iV2 = abstractC2836i.v();
            y(iV2);
            int iB2 = abstractC2836i.b() + iV2;
            do {
                c2850x.e(abstractC2836i.o());
            } while (abstractC2836i.b() < iB2);
            return;
        }
        if (i11 != 5) {
            throw C2852z.b();
        }
        do {
            c2850x.e(abstractC2836i.o());
            if (abstractC2836i.c()) {
                return;
            } else {
                iU2 = abstractC2836i.u();
            }
        } while (iU2 == this.f30711b);
        this.f30713d = iU2;
    }

    public final void p(List<Long> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof H;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC2836i.p()));
                    if (abstractC2836i.c()) {
                        return;
                    } else {
                        iU = abstractC2836i.u();
                    }
                } while (iU == this.f30711b);
                this.f30713d = iU;
                return;
            }
            if (i10 != 2) {
                throw C2852z.b();
            }
            int iV = abstractC2836i.v();
            z(iV);
            int iB = abstractC2836i.b() + iV;
            do {
                list.add(Long.valueOf(abstractC2836i.p()));
            } while (abstractC2836i.b() < iB);
            return;
        }
        H h3 = (H) list;
        int i11 = this.f30711b & 7;
        if (i11 == 1) {
            do {
                h3.e(abstractC2836i.p());
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU2 = abstractC2836i.u();
                }
            } while (iU2 == this.f30711b);
            this.f30713d = iU2;
            return;
        }
        if (i11 != 2) {
            throw C2852z.b();
        }
        int iV2 = abstractC2836i.v();
        z(iV2);
        int iB2 = abstractC2836i.b() + iV2;
        do {
            h3.e(abstractC2836i.p());
        } while (abstractC2836i.b() < iB2);
    }

    public final void q(List<Integer> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof C2850x;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2836i.q()));
                    if (abstractC2836i.c()) {
                        return;
                    } else {
                        iU = abstractC2836i.u();
                    }
                } while (iU == this.f30711b);
                this.f30713d = iU;
                return;
            }
            if (i10 != 2) {
                throw C2852z.b();
            }
            int iB = abstractC2836i.b() + abstractC2836i.v();
            do {
                list.add(Integer.valueOf(abstractC2836i.q()));
            } while (abstractC2836i.b() < iB);
            v(iB);
            return;
        }
        C2850x c2850x = (C2850x) list;
        int i11 = this.f30711b & 7;
        if (i11 == 0) {
            do {
                c2850x.e(abstractC2836i.q());
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU2 = abstractC2836i.u();
                }
            } while (iU2 == this.f30711b);
            this.f30713d = iU2;
            return;
        }
        if (i11 != 2) {
            throw C2852z.b();
        }
        int iB2 = abstractC2836i.b() + abstractC2836i.v();
        do {
            c2850x.e(abstractC2836i.q());
        } while (abstractC2836i.b() < iB2);
        v(iB2);
    }

    public final void r(List<Long> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof H;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC2836i.r()));
                    if (abstractC2836i.c()) {
                        return;
                    } else {
                        iU = abstractC2836i.u();
                    }
                } while (iU == this.f30711b);
                this.f30713d = iU;
                return;
            }
            if (i10 != 2) {
                throw C2852z.b();
            }
            int iB = abstractC2836i.b() + abstractC2836i.v();
            do {
                list.add(Long.valueOf(abstractC2836i.r()));
            } while (abstractC2836i.b() < iB);
            v(iB);
            return;
        }
        H h3 = (H) list;
        int i11 = this.f30711b & 7;
        if (i11 == 0) {
            do {
                h3.e(abstractC2836i.r());
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU2 = abstractC2836i.u();
                }
            } while (iU2 == this.f30711b);
            this.f30713d = iU2;
            return;
        }
        if (i11 != 2) {
            throw C2852z.b();
        }
        int iB2 = abstractC2836i.b() + abstractC2836i.v();
        do {
            h3.e(abstractC2836i.r());
        } while (abstractC2836i.b() < iB2);
        v(iB2);
    }

    public final void s(List<String> list, boolean z10) throws IOException {
        String strS;
        int iU;
        int iU2;
        if ((this.f30711b & 7) != 2) {
            throw C2852z.b();
        }
        boolean z11 = list instanceof D;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (z11 && !z10) {
            D d10 = (D) list;
            do {
                e();
                d10.z();
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU2 = abstractC2836i.u();
                }
            } while (iU2 == this.f30711b);
            this.f30713d = iU2;
            return;
        }
        do {
            if (z10) {
                w(2);
                strS = abstractC2836i.t();
            } else {
                w(2);
                strS = abstractC2836i.s();
            }
            list.add(strS);
            if (abstractC2836i.c()) {
                return;
            } else {
                iU = abstractC2836i.u();
            }
        } while (iU == this.f30711b);
        this.f30713d = iU;
    }

    public final void t(List<Integer> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof C2850x;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2836i.v()));
                    if (abstractC2836i.c()) {
                        return;
                    } else {
                        iU = abstractC2836i.u();
                    }
                } while (iU == this.f30711b);
                this.f30713d = iU;
                return;
            }
            if (i10 != 2) {
                throw C2852z.b();
            }
            int iB = abstractC2836i.b() + abstractC2836i.v();
            do {
                list.add(Integer.valueOf(abstractC2836i.v()));
            } while (abstractC2836i.b() < iB);
            v(iB);
            return;
        }
        C2850x c2850x = (C2850x) list;
        int i11 = this.f30711b & 7;
        if (i11 == 0) {
            do {
                c2850x.e(abstractC2836i.v());
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU2 = abstractC2836i.u();
                }
            } while (iU2 == this.f30711b);
            this.f30713d = iU2;
            return;
        }
        if (i11 != 2) {
            throw C2852z.b();
        }
        int iB2 = abstractC2836i.b() + abstractC2836i.v();
        do {
            c2850x.e(abstractC2836i.v());
        } while (abstractC2836i.b() < iB2);
        v(iB2);
    }

    public final void u(List<Long> list) throws IOException {
        int iU;
        int iU2;
        boolean z10 = list instanceof H;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (!z10) {
            int i10 = this.f30711b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC2836i.w()));
                    if (abstractC2836i.c()) {
                        return;
                    } else {
                        iU = abstractC2836i.u();
                    }
                } while (iU == this.f30711b);
                this.f30713d = iU;
                return;
            }
            if (i10 != 2) {
                throw C2852z.b();
            }
            int iB = abstractC2836i.b() + abstractC2836i.v();
            do {
                list.add(Long.valueOf(abstractC2836i.w()));
            } while (abstractC2836i.b() < iB);
            v(iB);
            return;
        }
        H h3 = (H) list;
        int i11 = this.f30711b & 7;
        if (i11 == 0) {
            do {
                h3.e(abstractC2836i.w());
                if (abstractC2836i.c()) {
                    return;
                } else {
                    iU2 = abstractC2836i.u();
                }
            } while (iU2 == this.f30711b);
            this.f30713d = iU2;
            return;
        }
        if (i11 != 2) {
            throw C2852z.b();
        }
        int iB2 = abstractC2836i.b() + abstractC2836i.v();
        do {
            h3.e(abstractC2836i.w());
        } while (abstractC2836i.b() < iB2);
        v(iB2);
    }

    public final void v(int i10) throws IOException {
        if (this.f30710a.b() != i10) {
            throw C2852z.e();
        }
    }

    public final void w(int i10) throws IOException {
        if ((this.f30711b & 7) != i10) {
            throw C2852z.b();
        }
    }

    public final boolean x() throws IOException {
        int i10;
        AbstractC2836i abstractC2836i = this.f30710a;
        if (abstractC2836i.c() || (i10 = this.f30711b) == this.f30712c) {
            return false;
        }
        return abstractC2836i.x(i10);
    }
}
