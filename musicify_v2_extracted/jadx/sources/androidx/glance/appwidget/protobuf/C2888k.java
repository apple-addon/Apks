package androidx.glance.appwidget.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2888k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2887j f31331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31334d = 0;

    public C2888k(AbstractC2887j abstractC2887j) {
        C2902z.a(abstractC2887j, "input");
        this.f31331a = abstractC2887j;
        abstractC2887j.f31297d = this;
    }

    public static void x(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw A.f();
        }
    }

    public static void y(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw A.f();
        }
    }

    public final int a() throws IOException {
        int i10 = this.f31334d;
        if (i10 != 0) {
            this.f31332b = i10;
            this.f31334d = 0;
        } else {
            this.f31332b = this.f31331a.w();
        }
        int i11 = this.f31332b;
        return (i11 == 0 || i11 == this.f31333c) ? Log.LOG_LEVEL_OFF : i11 >>> 3;
    }

    public final <T> void b(T t9, g0<T> g0Var, C2893p c2893p) throws IOException {
        int i10 = this.f31333c;
        this.f31333c = ((this.f31332b >>> 3) << 3) | 4;
        try {
            g0Var.e(t9, this, c2893p);
            if (this.f31332b != this.f31333c) {
                throw A.f();
            }
            this.f31333c = i10;
        } catch (Throwable th2) {
            this.f31333c = i10;
            throw th2;
        }
    }

    public final <T> void c(T t9, g0<T> g0Var, C2893p c2893p) throws IOException {
        AbstractC2887j abstractC2887j = this.f31331a;
        int iX = abstractC2887j.x();
        if (abstractC2887j.f31294a >= abstractC2887j.f31295b) {
            throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iG = abstractC2887j.g(iX);
        abstractC2887j.f31294a++;
        g0Var.e(t9, this, c2893p);
        abstractC2887j.a(0);
        abstractC2887j.f31294a--;
        abstractC2887j.f(iG);
    }

    public final void d(List<Boolean> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C2883f;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC2887j.h()));
                    if (abstractC2887j.e()) {
                        return;
                    } else {
                        iW = abstractC2887j.w();
                    }
                } while (iW == this.f31332b);
                this.f31334d = iW;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2887j.d() + abstractC2887j.x();
            do {
                list.add(Boolean.valueOf(abstractC2887j.h()));
            } while (abstractC2887j.d() < iD);
            u(iD);
            return;
        }
        C2883f c2883f = (C2883f) list;
        int i11 = this.f31332b & 7;
        if (i11 == 0) {
            do {
                c2883f.e(abstractC2887j.h());
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW2 = abstractC2887j.w();
                }
            } while (iW2 == this.f31332b);
            this.f31334d = iW2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2887j.d() + abstractC2887j.x();
        do {
            c2883f.e(abstractC2887j.h());
        } while (abstractC2887j.d() < iD2);
        u(iD2);
    }

    public final AbstractC2886i e() throws IOException {
        v(2);
        return this.f31331a.i();
    }

    public final void f(List<AbstractC2886i> list) throws IOException {
        int iW;
        if ((this.f31332b & 7) != 2) {
            throw A.c();
        }
        do {
            list.add(e());
            AbstractC2887j abstractC2887j = this.f31331a;
            if (abstractC2887j.e()) {
                return;
            } else {
                iW = abstractC2887j.w();
            }
        } while (iW == this.f31332b);
        this.f31334d = iW;
    }

    public final void g(List<Double> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C2891n;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 1) {
                do {
                    list.add(Double.valueOf(abstractC2887j.j()));
                    if (abstractC2887j.e()) {
                        return;
                    } else {
                        iW = abstractC2887j.w();
                    }
                } while (iW == this.f31332b);
                this.f31334d = iW;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iX = abstractC2887j.x();
            y(iX);
            int iD = abstractC2887j.d() + iX;
            do {
                list.add(Double.valueOf(abstractC2887j.j()));
            } while (abstractC2887j.d() < iD);
            return;
        }
        C2891n c2891n = (C2891n) list;
        int i11 = this.f31332b & 7;
        if (i11 == 1) {
            do {
                c2891n.e(abstractC2887j.j());
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW2 = abstractC2887j.w();
                }
            } while (iW2 == this.f31332b);
            this.f31334d = iW2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iX2 = abstractC2887j.x();
        y(iX2);
        int iD2 = abstractC2887j.d() + iX2;
        do {
            c2891n.e(abstractC2887j.j());
        } while (abstractC2887j.d() < iD2);
    }

    public final void h(List<Integer> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C2901y;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2887j.k()));
                    if (abstractC2887j.e()) {
                        return;
                    } else {
                        iW = abstractC2887j.w();
                    }
                } while (iW == this.f31332b);
                this.f31334d = iW;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2887j.d() + abstractC2887j.x();
            do {
                list.add(Integer.valueOf(abstractC2887j.k()));
            } while (abstractC2887j.d() < iD);
            u(iD);
            return;
        }
        C2901y c2901y = (C2901y) list;
        int i11 = this.f31332b & 7;
        if (i11 == 0) {
            do {
                c2901y.e(abstractC2887j.k());
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW2 = abstractC2887j.w();
                }
            } while (iW2 == this.f31332b);
            this.f31334d = iW2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2887j.d() + abstractC2887j.x();
        do {
            c2901y.e(abstractC2887j.k());
        } while (abstractC2887j.d() < iD2);
        u(iD2);
    }

    public final void i(List<Integer> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C2901y;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 2) {
                int iX = abstractC2887j.x();
                x(iX);
                int iD = abstractC2887j.d() + iX;
                do {
                    list.add(Integer.valueOf(abstractC2887j.l()));
                } while (abstractC2887j.d() < iD);
                return;
            }
            if (i10 != 5) {
                throw A.c();
            }
            do {
                list.add(Integer.valueOf(abstractC2887j.l()));
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW = abstractC2887j.w();
                }
            } while (iW == this.f31332b);
            this.f31334d = iW;
            return;
        }
        C2901y c2901y = (C2901y) list;
        int i11 = this.f31332b & 7;
        if (i11 == 2) {
            int iX2 = abstractC2887j.x();
            x(iX2);
            int iD2 = abstractC2887j.d() + iX2;
            do {
                c2901y.e(abstractC2887j.l());
            } while (abstractC2887j.d() < iD2);
            return;
        }
        if (i11 != 5) {
            throw A.c();
        }
        do {
            c2901y.e(abstractC2887j.l());
            if (abstractC2887j.e()) {
                return;
            } else {
                iW2 = abstractC2887j.w();
            }
        } while (iW2 == this.f31332b);
        this.f31334d = iW2;
    }

    public final void j(List<Long> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof I;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC2887j.m()));
                    if (abstractC2887j.e()) {
                        return;
                    } else {
                        iW = abstractC2887j.w();
                    }
                } while (iW == this.f31332b);
                this.f31334d = iW;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iX = abstractC2887j.x();
            y(iX);
            int iD = abstractC2887j.d() + iX;
            do {
                list.add(Long.valueOf(abstractC2887j.m()));
            } while (abstractC2887j.d() < iD);
            return;
        }
        I i11 = (I) list;
        int i12 = this.f31332b & 7;
        if (i12 == 1) {
            do {
                i11.e(abstractC2887j.m());
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW2 = abstractC2887j.w();
                }
            } while (iW2 == this.f31332b);
            this.f31334d = iW2;
            return;
        }
        if (i12 != 2) {
            throw A.c();
        }
        int iX2 = abstractC2887j.x();
        y(iX2);
        int iD2 = abstractC2887j.d() + iX2;
        do {
            i11.e(abstractC2887j.m());
        } while (abstractC2887j.d() < iD2);
    }

    public final void k(List<Float> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C2898v;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 2) {
                int iX = abstractC2887j.x();
                x(iX);
                int iD = abstractC2887j.d() + iX;
                do {
                    list.add(Float.valueOf(abstractC2887j.n()));
                } while (abstractC2887j.d() < iD);
                return;
            }
            if (i10 != 5) {
                throw A.c();
            }
            do {
                list.add(Float.valueOf(abstractC2887j.n()));
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW = abstractC2887j.w();
                }
            } while (iW == this.f31332b);
            this.f31334d = iW;
            return;
        }
        C2898v c2898v = (C2898v) list;
        int i11 = this.f31332b & 7;
        if (i11 == 2) {
            int iX2 = abstractC2887j.x();
            x(iX2);
            int iD2 = abstractC2887j.d() + iX2;
            do {
                c2898v.e(abstractC2887j.n());
            } while (abstractC2887j.d() < iD2);
            return;
        }
        if (i11 != 5) {
            throw A.c();
        }
        do {
            c2898v.e(abstractC2887j.n());
            if (abstractC2887j.e()) {
                return;
            } else {
                iW2 = abstractC2887j.w();
            }
        } while (iW2 == this.f31332b);
        this.f31334d = iW2;
    }

    public final void l(List<Integer> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C2901y;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2887j.o()));
                    if (abstractC2887j.e()) {
                        return;
                    } else {
                        iW = abstractC2887j.w();
                    }
                } while (iW == this.f31332b);
                this.f31334d = iW;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2887j.d() + abstractC2887j.x();
            do {
                list.add(Integer.valueOf(abstractC2887j.o()));
            } while (abstractC2887j.d() < iD);
            u(iD);
            return;
        }
        C2901y c2901y = (C2901y) list;
        int i11 = this.f31332b & 7;
        if (i11 == 0) {
            do {
                c2901y.e(abstractC2887j.o());
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW2 = abstractC2887j.w();
                }
            } while (iW2 == this.f31332b);
            this.f31334d = iW2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2887j.d() + abstractC2887j.x();
        do {
            c2901y.e(abstractC2887j.o());
        } while (abstractC2887j.d() < iD2);
        u(iD2);
    }

    public final void m(List<Long> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof I;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC2887j.p()));
                    if (abstractC2887j.e()) {
                        return;
                    } else {
                        iW = abstractC2887j.w();
                    }
                } while (iW == this.f31332b);
                this.f31334d = iW;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2887j.d() + abstractC2887j.x();
            do {
                list.add(Long.valueOf(abstractC2887j.p()));
            } while (abstractC2887j.d() < iD);
            u(iD);
            return;
        }
        I i11 = (I) list;
        int i12 = this.f31332b & 7;
        if (i12 == 0) {
            do {
                i11.e(abstractC2887j.p());
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW2 = abstractC2887j.w();
                }
            } while (iW2 == this.f31332b);
            this.f31334d = iW2;
            return;
        }
        if (i12 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2887j.d() + abstractC2887j.x();
        do {
            i11.e(abstractC2887j.p());
        } while (abstractC2887j.d() < iD2);
        u(iD2);
    }

    public final void n(List<Integer> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C2901y;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 2) {
                int iX = abstractC2887j.x();
                x(iX);
                int iD = abstractC2887j.d() + iX;
                do {
                    list.add(Integer.valueOf(abstractC2887j.q()));
                } while (abstractC2887j.d() < iD);
                return;
            }
            if (i10 != 5) {
                throw A.c();
            }
            do {
                list.add(Integer.valueOf(abstractC2887j.q()));
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW = abstractC2887j.w();
                }
            } while (iW == this.f31332b);
            this.f31334d = iW;
            return;
        }
        C2901y c2901y = (C2901y) list;
        int i11 = this.f31332b & 7;
        if (i11 == 2) {
            int iX2 = abstractC2887j.x();
            x(iX2);
            int iD2 = abstractC2887j.d() + iX2;
            do {
                c2901y.e(abstractC2887j.q());
            } while (abstractC2887j.d() < iD2);
            return;
        }
        if (i11 != 5) {
            throw A.c();
        }
        do {
            c2901y.e(abstractC2887j.q());
            if (abstractC2887j.e()) {
                return;
            } else {
                iW2 = abstractC2887j.w();
            }
        } while (iW2 == this.f31332b);
        this.f31334d = iW2;
    }

    public final void o(List<Long> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof I;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC2887j.r()));
                    if (abstractC2887j.e()) {
                        return;
                    } else {
                        iW = abstractC2887j.w();
                    }
                } while (iW == this.f31332b);
                this.f31334d = iW;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iX = abstractC2887j.x();
            y(iX);
            int iD = abstractC2887j.d() + iX;
            do {
                list.add(Long.valueOf(abstractC2887j.r()));
            } while (abstractC2887j.d() < iD);
            return;
        }
        I i11 = (I) list;
        int i12 = this.f31332b & 7;
        if (i12 == 1) {
            do {
                i11.e(abstractC2887j.r());
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW2 = abstractC2887j.w();
                }
            } while (iW2 == this.f31332b);
            this.f31334d = iW2;
            return;
        }
        if (i12 != 2) {
            throw A.c();
        }
        int iX2 = abstractC2887j.x();
        y(iX2);
        int iD2 = abstractC2887j.d() + iX2;
        do {
            i11.e(abstractC2887j.r());
        } while (abstractC2887j.d() < iD2);
    }

    public final void p(List<Integer> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C2901y;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2887j.s()));
                    if (abstractC2887j.e()) {
                        return;
                    } else {
                        iW = abstractC2887j.w();
                    }
                } while (iW == this.f31332b);
                this.f31334d = iW;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2887j.d() + abstractC2887j.x();
            do {
                list.add(Integer.valueOf(abstractC2887j.s()));
            } while (abstractC2887j.d() < iD);
            u(iD);
            return;
        }
        C2901y c2901y = (C2901y) list;
        int i11 = this.f31332b & 7;
        if (i11 == 0) {
            do {
                c2901y.e(abstractC2887j.s());
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW2 = abstractC2887j.w();
                }
            } while (iW2 == this.f31332b);
            this.f31334d = iW2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2887j.d() + abstractC2887j.x();
        do {
            c2901y.e(abstractC2887j.s());
        } while (abstractC2887j.d() < iD2);
        u(iD2);
    }

    public final void q(List<Long> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof I;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC2887j.t()));
                    if (abstractC2887j.e()) {
                        return;
                    } else {
                        iW = abstractC2887j.w();
                    }
                } while (iW == this.f31332b);
                this.f31334d = iW;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2887j.d() + abstractC2887j.x();
            do {
                list.add(Long.valueOf(abstractC2887j.t()));
            } while (abstractC2887j.d() < iD);
            u(iD);
            return;
        }
        I i11 = (I) list;
        int i12 = this.f31332b & 7;
        if (i12 == 0) {
            do {
                i11.e(abstractC2887j.t());
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW2 = abstractC2887j.w();
                }
            } while (iW2 == this.f31332b);
            this.f31334d = iW2;
            return;
        }
        if (i12 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2887j.d() + abstractC2887j.x();
        do {
            i11.e(abstractC2887j.t());
        } while (abstractC2887j.d() < iD2);
        u(iD2);
    }

    public final void r(List<String> list, boolean z10) throws IOException {
        String strU;
        int iW;
        int iW2;
        if ((this.f31332b & 7) != 2) {
            throw A.c();
        }
        boolean z11 = list instanceof E;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (z11 && !z10) {
            E e10 = (E) list;
            do {
                e();
                e10.z();
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW2 = abstractC2887j.w();
                }
            } while (iW2 == this.f31332b);
            this.f31334d = iW2;
            return;
        }
        do {
            if (z10) {
                v(2);
                strU = abstractC2887j.v();
            } else {
                v(2);
                strU = abstractC2887j.u();
            }
            list.add(strU);
            if (abstractC2887j.e()) {
                return;
            } else {
                iW = abstractC2887j.w();
            }
        } while (iW == this.f31332b);
        this.f31334d = iW;
    }

    public final void s(List<Integer> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C2901y;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC2887j.x()));
                    if (abstractC2887j.e()) {
                        return;
                    } else {
                        iW = abstractC2887j.w();
                    }
                } while (iW == this.f31332b);
                this.f31334d = iW;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2887j.d() + abstractC2887j.x();
            do {
                list.add(Integer.valueOf(abstractC2887j.x()));
            } while (abstractC2887j.d() < iD);
            u(iD);
            return;
        }
        C2901y c2901y = (C2901y) list;
        int i11 = this.f31332b & 7;
        if (i11 == 0) {
            do {
                c2901y.e(abstractC2887j.x());
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW2 = abstractC2887j.w();
                }
            } while (iW2 == this.f31332b);
            this.f31334d = iW2;
            return;
        }
        if (i11 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2887j.d() + abstractC2887j.x();
        do {
            c2901y.e(abstractC2887j.x());
        } while (abstractC2887j.d() < iD2);
        u(iD2);
    }

    public final void t(List<Long> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof I;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (!z10) {
            int i10 = this.f31332b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC2887j.y()));
                    if (abstractC2887j.e()) {
                        return;
                    } else {
                        iW = abstractC2887j.w();
                    }
                } while (iW == this.f31332b);
                this.f31334d = iW;
                return;
            }
            if (i10 != 2) {
                throw A.c();
            }
            int iD = abstractC2887j.d() + abstractC2887j.x();
            do {
                list.add(Long.valueOf(abstractC2887j.y()));
            } while (abstractC2887j.d() < iD);
            u(iD);
            return;
        }
        I i11 = (I) list;
        int i12 = this.f31332b & 7;
        if (i12 == 0) {
            do {
                i11.e(abstractC2887j.y());
                if (abstractC2887j.e()) {
                    return;
                } else {
                    iW2 = abstractC2887j.w();
                }
            } while (iW2 == this.f31332b);
            this.f31334d = iW2;
            return;
        }
        if (i12 != 2) {
            throw A.c();
        }
        int iD2 = abstractC2887j.d() + abstractC2887j.x();
        do {
            i11.e(abstractC2887j.y());
        } while (abstractC2887j.d() < iD2);
        u(iD2);
    }

    public final void u(int i10) throws IOException {
        if (this.f31331a.d() != i10) {
            throw A.g();
        }
    }

    public final void v(int i10) throws IOException {
        if ((this.f31332b & 7) != i10) {
            throw A.c();
        }
    }

    public final boolean w() throws IOException {
        int i10;
        AbstractC2887j abstractC2887j = this.f31331a;
        if (abstractC2887j.e() || (i10 = this.f31332b) == this.f31333c) {
            return false;
        }
        return abstractC2887j.z(i10);
    }
}
