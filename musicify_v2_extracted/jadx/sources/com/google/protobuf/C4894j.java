package com.google.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4894j implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4892i f55889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f55890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f55892d = 0;

    public C4894j(AbstractC4892i abstractC4892i) {
        K.a(abstractC4892i, "input");
        this.f55889a = abstractC4892i;
        abstractC4892i.f55866d = this;
    }

    public static void T(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw L.g();
        }
    }

    public static void U(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw L.g();
        }
    }

    @Override // com.google.protobuf.y0
    public final int A() throws IOException {
        int i10 = this.f55892d;
        if (i10 != 0) {
            this.f55890b = i10;
            this.f55892d = 0;
        } else {
            this.f55890b = this.f55889a.F();
        }
        int i11 = this.f55890b;
        return (i11 == 0 || i11 == this.f55891c) ? Log.LOG_LEVEL_OFF : i11 >>> 3;
    }

    @Override // com.google.protobuf.y0
    public final void B(List<String> list) throws IOException {
        Q(list, false);
    }

    @Override // com.google.protobuf.y0
    public final void C(List<Float> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof F;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 2) {
                int iG = abstractC4892i.G();
                T(iG);
                int iF3 = abstractC4892i.f() + iG;
                do {
                    list.add(Float.valueOf(abstractC4892i.r()));
                } while (abstractC4892i.f() < iF3);
                return;
            }
            if (i10 != 5) {
                throw L.d();
            }
            do {
                list.add(Float.valueOf(abstractC4892i.r()));
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF = abstractC4892i.F();
                }
            } while (iF == this.f55890b);
            this.f55892d = iF;
            return;
        }
        F f10 = (F) list;
        int i11 = this.f55890b & 7;
        if (i11 == 2) {
            int iG2 = abstractC4892i.G();
            T(iG2);
            int iF4 = abstractC4892i.f() + iG2;
            do {
                f10.e(abstractC4892i.r());
            } while (abstractC4892i.f() < iF4);
            return;
        }
        if (i11 != 5) {
            throw L.d();
        }
        do {
            f10.e(abstractC4892i.r());
            if (abstractC4892i.g()) {
                return;
            } else {
                iF2 = abstractC4892i.F();
            }
        } while (iF2 == this.f55890b);
        this.f55892d = iF2;
    }

    @Override // com.google.protobuf.y0
    public final boolean D() throws IOException {
        int i10;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (abstractC4892i.g() || (i10 = this.f55890b) == this.f55891c) {
            return false;
        }
        return abstractC4892i.I(i10);
    }

    @Override // com.google.protobuf.y0
    public final int E() throws IOException {
        S(5);
        return this.f55889a.z();
    }

    @Override // com.google.protobuf.y0
    public final void F(List<AbstractC4890h> list) throws IOException {
        int iF;
        if ((this.f55890b & 7) != 2) {
            throw L.d();
        }
        do {
            list.add(o());
            AbstractC4892i abstractC4892i = this.f55889a;
            if (abstractC4892i.g()) {
                return;
            } else {
                iF = abstractC4892i.F();
            }
        } while (iF == this.f55890b);
        this.f55892d = iF;
    }

    @Override // com.google.protobuf.y0
    public final void G(List<Double> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof r;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 1) {
                do {
                    list.add(Double.valueOf(abstractC4892i.n()));
                    if (abstractC4892i.g()) {
                        return;
                    } else {
                        iF = abstractC4892i.F();
                    }
                } while (iF == this.f55890b);
                this.f55892d = iF;
                return;
            }
            if (i10 != 2) {
                throw L.d();
            }
            int iG = abstractC4892i.G();
            U(iG);
            int iF3 = abstractC4892i.f() + iG;
            do {
                list.add(Double.valueOf(abstractC4892i.n()));
            } while (abstractC4892i.f() < iF3);
            return;
        }
        r rVar = (r) list;
        int i11 = this.f55890b & 7;
        if (i11 == 1) {
            do {
                rVar.e(abstractC4892i.n());
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF2 = abstractC4892i.F();
                }
            } while (iF2 == this.f55890b);
            this.f55892d = iF2;
            return;
        }
        if (i11 != 2) {
            throw L.d();
        }
        int iG2 = abstractC4892i.G();
        U(iG2);
        int iF4 = abstractC4892i.f() + iG2;
        do {
            rVar.e(abstractC4892i.n());
        } while (abstractC4892i.f() < iF4);
    }

    @Override // com.google.protobuf.y0
    public final long H() throws IOException {
        S(0);
        return this.f55889a.u();
    }

    @Override // com.google.protobuf.y0
    public final String I() throws IOException {
        S(2);
        return this.f55889a.E();
    }

    @Override // com.google.protobuf.y0
    @Deprecated
    public final <T> void J(List<T> list, A0<T> a10, C4919x c4919x) throws IOException {
        int iF;
        int i10 = this.f55890b;
        if ((i10 & 7) != 3) {
            throw L.d();
        }
        do {
            T tD = a10.d();
            O(tD, a10, c4919x);
            a10.b(tD);
            list.add(tD);
            AbstractC4892i abstractC4892i = this.f55889a;
            if (abstractC4892i.g() || this.f55892d != 0) {
                return;
            } else {
                iF = abstractC4892i.F();
            }
        } while (iF == i10);
        this.f55892d = iF;
    }

    @Override // com.google.protobuf.y0
    public final <T> void K(List<T> list, A0<T> a10, C4919x c4919x) throws IOException {
        int iF;
        int i10 = this.f55890b;
        if ((i10 & 7) != 2) {
            throw L.d();
        }
        do {
            T tD = a10.d();
            P(tD, a10, c4919x);
            a10.b(tD);
            list.add(tD);
            AbstractC4892i abstractC4892i = this.f55889a;
            if (abstractC4892i.g() || this.f55892d != 0) {
                return;
            } else {
                iF = abstractC4892i.F();
            }
        } while (iF == i10);
        this.f55892d = iF;
    }

    @Override // com.google.protobuf.y0
    public final <T> void L(T t9, A0<T> a10, C4919x c4919x) throws IOException {
        S(3);
        O(t9, a10, c4919x);
    }

    @Override // com.google.protobuf.y0
    public final <T> void M(T t9, A0<T> a10, C4919x c4919x) throws IOException {
        S(2);
        P(t9, a10, c4919x);
    }

    @Override // com.google.protobuf.y0
    public final void N() {
        this.f55889a.getClass();
    }

    public final <T> void O(T t9, A0<T> a10, C4919x c4919x) throws IOException {
        int i10 = this.f55891c;
        this.f55891c = ((this.f55890b >>> 3) << 3) | 4;
        try {
            a10.g(t9, this, c4919x);
            if (this.f55890b != this.f55891c) {
                throw L.g();
            }
            this.f55891c = i10;
        } catch (Throwable th2) {
            this.f55891c = i10;
            throw th2;
        }
    }

    public final <T> void P(T t9, A0<T> a10, C4919x c4919x) throws IOException {
        AbstractC4892i abstractC4892i = this.f55889a;
        int iG = abstractC4892i.G();
        if (abstractC4892i.f55863a >= abstractC4892i.f55864b) {
            throw new L("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iK = abstractC4892i.k(iG);
        abstractC4892i.f55863a++;
        a10.g(t9, this, c4919x);
        abstractC4892i.a(0);
        abstractC4892i.f55863a--;
        abstractC4892i.j(iK);
    }

    public final void Q(List<String> list, boolean z10) throws IOException {
        int iF;
        int iF2;
        if ((this.f55890b & 7) != 2) {
            throw L.d();
        }
        boolean z11 = list instanceof Q;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z11 || z10) {
            do {
                list.add(z10 ? I() : z());
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF = abstractC4892i.F();
                }
            } while (iF == this.f55890b);
            this.f55892d = iF;
            return;
        }
        Q q2 = (Q) list;
        do {
            q2.G(o());
            if (abstractC4892i.g()) {
                return;
            } else {
                iF2 = abstractC4892i.F();
            }
        } while (iF2 == this.f55890b);
        this.f55892d = iF2;
    }

    public final void R(int i10) throws IOException {
        if (this.f55889a.f() != i10) {
            throw L.h();
        }
    }

    public final void S(int i10) throws IOException {
        if ((this.f55890b & 7) != i10) {
            throw L.d();
        }
    }

    @Override // com.google.protobuf.y0
    public final long a() throws IOException {
        S(1);
        return this.f55889a.q();
    }

    @Override // com.google.protobuf.y0
    public final void b(List<Integer> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof J;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 2) {
                int iG = abstractC4892i.G();
                T(iG);
                int iF3 = abstractC4892i.f() + iG;
                do {
                    list.add(Integer.valueOf(abstractC4892i.z()));
                } while (abstractC4892i.f() < iF3);
                return;
            }
            if (i10 != 5) {
                throw L.d();
            }
            do {
                list.add(Integer.valueOf(abstractC4892i.z()));
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF = abstractC4892i.F();
                }
            } while (iF == this.f55890b);
            this.f55892d = iF;
            return;
        }
        J j10 = (J) list;
        int i11 = this.f55890b & 7;
        if (i11 == 2) {
            int iG2 = abstractC4892i.G();
            T(iG2);
            int iF4 = abstractC4892i.f() + iG2;
            do {
                j10.e(abstractC4892i.z());
            } while (abstractC4892i.f() < iF4);
            return;
        }
        if (i11 != 5) {
            throw L.d();
        }
        do {
            j10.e(abstractC4892i.z());
            if (abstractC4892i.g()) {
                return;
            } else {
                iF2 = abstractC4892i.F();
            }
        } while (iF2 == this.f55890b);
        this.f55892d = iF2;
    }

    @Override // com.google.protobuf.y0
    public final void c(List<Long> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof T;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC4892i.C()));
                    if (abstractC4892i.g()) {
                        return;
                    } else {
                        iF = abstractC4892i.F();
                    }
                } while (iF == this.f55890b);
                this.f55892d = iF;
                return;
            }
            if (i10 != 2) {
                throw L.d();
            }
            int iF3 = abstractC4892i.f() + abstractC4892i.G();
            do {
                list.add(Long.valueOf(abstractC4892i.C()));
            } while (abstractC4892i.f() < iF3);
            R(iF3);
            return;
        }
        T t9 = (T) list;
        int i11 = this.f55890b & 7;
        if (i11 == 0) {
            do {
                t9.e(abstractC4892i.C());
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF2 = abstractC4892i.F();
                }
            } while (iF2 == this.f55890b);
            this.f55892d = iF2;
            return;
        }
        if (i11 != 2) {
            throw L.d();
        }
        int iF4 = abstractC4892i.f() + abstractC4892i.G();
        do {
            t9.e(abstractC4892i.C());
        } while (abstractC4892i.f() < iF4);
        R(iF4);
    }

    @Override // com.google.protobuf.y0
    public final boolean d() throws IOException {
        S(0);
        return this.f55889a.l();
    }

    @Override // com.google.protobuf.y0
    public final long e() throws IOException {
        S(1);
        return this.f55889a.A();
    }

    @Override // com.google.protobuf.y0
    public final void f(List<Long> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof T;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC4892i.H()));
                    if (abstractC4892i.g()) {
                        return;
                    } else {
                        iF = abstractC4892i.F();
                    }
                } while (iF == this.f55890b);
                this.f55892d = iF;
                return;
            }
            if (i10 != 2) {
                throw L.d();
            }
            int iF3 = abstractC4892i.f() + abstractC4892i.G();
            do {
                list.add(Long.valueOf(abstractC4892i.H()));
            } while (abstractC4892i.f() < iF3);
            R(iF3);
            return;
        }
        T t9 = (T) list;
        int i11 = this.f55890b & 7;
        if (i11 == 0) {
            do {
                t9.e(abstractC4892i.H());
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF2 = abstractC4892i.F();
                }
            } while (iF2 == this.f55890b);
            this.f55892d = iF2;
            return;
        }
        if (i11 != 2) {
            throw L.d();
        }
        int iF4 = abstractC4892i.f() + abstractC4892i.G();
        do {
            t9.e(abstractC4892i.H());
        } while (abstractC4892i.f() < iF4);
        R(iF4);
    }

    @Override // com.google.protobuf.y0
    public final int g() throws IOException {
        S(0);
        return this.f55889a.G();
    }

    @Override // com.google.protobuf.y0
    public final int getTag() {
        return this.f55890b;
    }

    @Override // com.google.protobuf.y0
    public final void h() throws IOException {
        S(2);
        AbstractC4892i abstractC4892i = this.f55889a;
        abstractC4892i.k(abstractC4892i.G());
        throw null;
    }

    @Override // com.google.protobuf.y0
    public final void i(List<Long> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof T;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC4892i.u()));
                    if (abstractC4892i.g()) {
                        return;
                    } else {
                        iF = abstractC4892i.F();
                    }
                } while (iF == this.f55890b);
                this.f55892d = iF;
                return;
            }
            if (i10 != 2) {
                throw L.d();
            }
            int iF3 = abstractC4892i.f() + abstractC4892i.G();
            do {
                list.add(Long.valueOf(abstractC4892i.u()));
            } while (abstractC4892i.f() < iF3);
            R(iF3);
            return;
        }
        T t9 = (T) list;
        int i11 = this.f55890b & 7;
        if (i11 == 0) {
            do {
                t9.e(abstractC4892i.u());
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF2 = abstractC4892i.F();
                }
            } while (iF2 == this.f55890b);
            this.f55892d = iF2;
            return;
        }
        if (i11 != 2) {
            throw L.d();
        }
        int iF4 = abstractC4892i.f() + abstractC4892i.G();
        do {
            t9.e(abstractC4892i.u());
        } while (abstractC4892i.f() < iF4);
        R(iF4);
    }

    @Override // com.google.protobuf.y0
    public final void j(List<Integer> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof J;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC4892i.o()));
                    if (abstractC4892i.g()) {
                        return;
                    } else {
                        iF = abstractC4892i.F();
                    }
                } while (iF == this.f55890b);
                this.f55892d = iF;
                return;
            }
            if (i10 != 2) {
                throw L.d();
            }
            int iF3 = abstractC4892i.f() + abstractC4892i.G();
            do {
                list.add(Integer.valueOf(abstractC4892i.o()));
            } while (abstractC4892i.f() < iF3);
            R(iF3);
            return;
        }
        J j10 = (J) list;
        int i11 = this.f55890b & 7;
        if (i11 == 0) {
            do {
                j10.e(abstractC4892i.o());
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF2 = abstractC4892i.F();
                }
            } while (iF2 == this.f55890b);
            this.f55892d = iF2;
            return;
        }
        if (i11 != 2) {
            throw L.d();
        }
        int iF4 = abstractC4892i.f() + abstractC4892i.G();
        do {
            j10.e(abstractC4892i.o());
        } while (abstractC4892i.f() < iF4);
        R(iF4);
    }

    @Override // com.google.protobuf.y0
    public final int k() throws IOException {
        S(0);
        return this.f55889a.o();
    }

    @Override // com.google.protobuf.y0
    public final int l() throws IOException {
        S(0);
        return this.f55889a.B();
    }

    @Override // com.google.protobuf.y0
    public final void m(List<Boolean> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof C4886f;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC4892i.l()));
                    if (abstractC4892i.g()) {
                        return;
                    } else {
                        iF = abstractC4892i.F();
                    }
                } while (iF == this.f55890b);
                this.f55892d = iF;
                return;
            }
            if (i10 != 2) {
                throw L.d();
            }
            int iF3 = abstractC4892i.f() + abstractC4892i.G();
            do {
                list.add(Boolean.valueOf(abstractC4892i.l()));
            } while (abstractC4892i.f() < iF3);
            R(iF3);
            return;
        }
        C4886f c4886f = (C4886f) list;
        int i11 = this.f55890b & 7;
        if (i11 == 0) {
            do {
                c4886f.e(abstractC4892i.l());
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF2 = abstractC4892i.F();
                }
            } while (iF2 == this.f55890b);
            this.f55892d = iF2;
            return;
        }
        if (i11 != 2) {
            throw L.d();
        }
        int iF4 = abstractC4892i.f() + abstractC4892i.G();
        do {
            c4886f.e(abstractC4892i.l());
        } while (abstractC4892i.f() < iF4);
        R(iF4);
    }

    @Override // com.google.protobuf.y0
    public final void n(List<String> list) throws IOException {
        Q(list, true);
    }

    @Override // com.google.protobuf.y0
    public final AbstractC4890h o() throws IOException {
        S(2);
        return this.f55889a.m();
    }

    @Override // com.google.protobuf.y0
    public final int p() throws IOException {
        S(0);
        return this.f55889a.t();
    }

    @Override // com.google.protobuf.y0
    public final void q(List<Long> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof T;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC4892i.q()));
                    if (abstractC4892i.g()) {
                        return;
                    } else {
                        iF = abstractC4892i.F();
                    }
                } while (iF == this.f55890b);
                this.f55892d = iF;
                return;
            }
            if (i10 != 2) {
                throw L.d();
            }
            int iG = abstractC4892i.G();
            U(iG);
            int iF3 = abstractC4892i.f() + iG;
            do {
                list.add(Long.valueOf(abstractC4892i.q()));
            } while (abstractC4892i.f() < iF3);
            return;
        }
        T t9 = (T) list;
        int i11 = this.f55890b & 7;
        if (i11 == 1) {
            do {
                t9.e(abstractC4892i.q());
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF2 = abstractC4892i.F();
                }
            } while (iF2 == this.f55890b);
            this.f55892d = iF2;
            return;
        }
        if (i11 != 2) {
            throw L.d();
        }
        int iG2 = abstractC4892i.G();
        U(iG2);
        int iF4 = abstractC4892i.f() + iG2;
        do {
            t9.e(abstractC4892i.q());
        } while (abstractC4892i.f() < iF4);
    }

    @Override // com.google.protobuf.y0
    public final void r(List<Integer> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof J;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC4892i.B()));
                    if (abstractC4892i.g()) {
                        return;
                    } else {
                        iF = abstractC4892i.F();
                    }
                } while (iF == this.f55890b);
                this.f55892d = iF;
                return;
            }
            if (i10 != 2) {
                throw L.d();
            }
            int iF3 = abstractC4892i.f() + abstractC4892i.G();
            do {
                list.add(Integer.valueOf(abstractC4892i.B()));
            } while (abstractC4892i.f() < iF3);
            R(iF3);
            return;
        }
        J j10 = (J) list;
        int i11 = this.f55890b & 7;
        if (i11 == 0) {
            do {
                j10.e(abstractC4892i.B());
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF2 = abstractC4892i.F();
                }
            } while (iF2 == this.f55890b);
            this.f55892d = iF2;
            return;
        }
        if (i11 != 2) {
            throw L.d();
        }
        int iF4 = abstractC4892i.f() + abstractC4892i.G();
        do {
            j10.e(abstractC4892i.B());
        } while (abstractC4892i.f() < iF4);
        R(iF4);
    }

    @Override // com.google.protobuf.y0
    public final double readDouble() throws IOException {
        S(1);
        return this.f55889a.n();
    }

    @Override // com.google.protobuf.y0
    public final float readFloat() throws IOException {
        S(5);
        return this.f55889a.r();
    }

    @Override // com.google.protobuf.y0
    public final long s() throws IOException {
        S(0);
        return this.f55889a.H();
    }

    @Override // com.google.protobuf.y0
    public final void t(List<Integer> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof J;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC4892i.G()));
                    if (abstractC4892i.g()) {
                        return;
                    } else {
                        iF = abstractC4892i.F();
                    }
                } while (iF == this.f55890b);
                this.f55892d = iF;
                return;
            }
            if (i10 != 2) {
                throw L.d();
            }
            int iF3 = abstractC4892i.f() + abstractC4892i.G();
            do {
                list.add(Integer.valueOf(abstractC4892i.G()));
            } while (abstractC4892i.f() < iF3);
            R(iF3);
            return;
        }
        J j10 = (J) list;
        int i11 = this.f55890b & 7;
        if (i11 == 0) {
            do {
                j10.e(abstractC4892i.G());
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF2 = abstractC4892i.F();
                }
            } while (iF2 == this.f55890b);
            this.f55892d = iF2;
            return;
        }
        if (i11 != 2) {
            throw L.d();
        }
        int iF4 = abstractC4892i.f() + abstractC4892i.G();
        do {
            j10.e(abstractC4892i.G());
        } while (abstractC4892i.f() < iF4);
        R(iF4);
    }

    @Override // com.google.protobuf.y0
    public final int u() throws IOException {
        S(5);
        return this.f55889a.p();
    }

    @Override // com.google.protobuf.y0
    public final void v(List<Long> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof T;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC4892i.A()));
                    if (abstractC4892i.g()) {
                        return;
                    } else {
                        iF = abstractC4892i.F();
                    }
                } while (iF == this.f55890b);
                this.f55892d = iF;
                return;
            }
            if (i10 != 2) {
                throw L.d();
            }
            int iG = abstractC4892i.G();
            U(iG);
            int iF3 = abstractC4892i.f() + iG;
            do {
                list.add(Long.valueOf(abstractC4892i.A()));
            } while (abstractC4892i.f() < iF3);
            return;
        }
        T t9 = (T) list;
        int i11 = this.f55890b & 7;
        if (i11 == 1) {
            do {
                t9.e(abstractC4892i.A());
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF2 = abstractC4892i.F();
                }
            } while (iF2 == this.f55890b);
            this.f55892d = iF2;
            return;
        }
        if (i11 != 2) {
            throw L.d();
        }
        int iG2 = abstractC4892i.G();
        U(iG2);
        int iF4 = abstractC4892i.f() + iG2;
        do {
            t9.e(abstractC4892i.A());
        } while (abstractC4892i.f() < iF4);
    }

    @Override // com.google.protobuf.y0
    public final void w(List<Integer> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof J;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC4892i.t()));
                    if (abstractC4892i.g()) {
                        return;
                    } else {
                        iF = abstractC4892i.F();
                    }
                } while (iF == this.f55890b);
                this.f55892d = iF;
                return;
            }
            if (i10 != 2) {
                throw L.d();
            }
            int iF3 = abstractC4892i.f() + abstractC4892i.G();
            do {
                list.add(Integer.valueOf(abstractC4892i.t()));
            } while (abstractC4892i.f() < iF3);
            R(iF3);
            return;
        }
        J j10 = (J) list;
        int i11 = this.f55890b & 7;
        if (i11 == 0) {
            do {
                j10.e(abstractC4892i.t());
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF2 = abstractC4892i.F();
                }
            } while (iF2 == this.f55890b);
            this.f55892d = iF2;
            return;
        }
        if (i11 != 2) {
            throw L.d();
        }
        int iF4 = abstractC4892i.f() + abstractC4892i.G();
        do {
            j10.e(abstractC4892i.t());
        } while (abstractC4892i.f() < iF4);
        R(iF4);
    }

    @Override // com.google.protobuf.y0
    public final void x(List<Integer> list) throws IOException {
        int iF;
        int iF2;
        boolean z10 = list instanceof J;
        AbstractC4892i abstractC4892i = this.f55889a;
        if (!z10) {
            int i10 = this.f55890b & 7;
            if (i10 == 2) {
                int iG = abstractC4892i.G();
                T(iG);
                int iF3 = abstractC4892i.f() + iG;
                do {
                    list.add(Integer.valueOf(abstractC4892i.p()));
                } while (abstractC4892i.f() < iF3);
                return;
            }
            if (i10 != 5) {
                throw L.d();
            }
            do {
                list.add(Integer.valueOf(abstractC4892i.p()));
                if (abstractC4892i.g()) {
                    return;
                } else {
                    iF = abstractC4892i.F();
                }
            } while (iF == this.f55890b);
            this.f55892d = iF;
            return;
        }
        J j10 = (J) list;
        int i11 = this.f55890b & 7;
        if (i11 == 2) {
            int iG2 = abstractC4892i.G();
            T(iG2);
            int iF4 = abstractC4892i.f() + iG2;
            do {
                j10.e(abstractC4892i.p());
            } while (abstractC4892i.f() < iF4);
            return;
        }
        if (i11 != 5) {
            throw L.d();
        }
        do {
            j10.e(abstractC4892i.p());
            if (abstractC4892i.g()) {
                return;
            } else {
                iF2 = abstractC4892i.F();
            }
        } while (iF2 == this.f55890b);
        this.f55892d = iF2;
    }

    @Override // com.google.protobuf.y0
    public final long y() throws IOException {
        S(0);
        return this.f55889a.C();
    }

    @Override // com.google.protobuf.y0
    public final String z() throws IOException {
        S(2);
        return this.f55889a.D();
    }
}
