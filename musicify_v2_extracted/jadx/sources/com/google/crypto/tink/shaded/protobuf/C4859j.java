package com.google.crypto.tink.shaded.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4859j implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4858i f55480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f55481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f55482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f55483d = 0;

    public C4859j(AbstractC4858i abstractC4858i) {
        C4873y.a(abstractC4858i, "input");
        this.f55480a = abstractC4858i;
        abstractC4858i.f55450c = this;
    }

    public static void S(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw C4874z.e();
        }
    }

    public static void T(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw C4874z.e();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int A() throws IOException {
        int i10 = this.f55483d;
        if (i10 != 0) {
            this.f55481b = i10;
            this.f55483d = 0;
        } else {
            this.f55481b = this.f55480a.w();
        }
        int i11 = this.f55481b;
        return (i11 == 0 || i11 == this.f55482c) ? Log.LOG_LEVEL_OFF : i11 >>> 3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void B(List<String> list) throws IOException {
        P(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void C(List<Float> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C4869u;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 2) {
                int iX = abstractC4858i.x();
                S(iX);
                int iD = abstractC4858i.d() + iX;
                do {
                    list.add(Float.valueOf(abstractC4858i.n()));
                } while (abstractC4858i.d() < iD);
                return;
            }
            if (i10 != 5) {
                throw C4874z.b();
            }
            do {
                list.add(Float.valueOf(abstractC4858i.n()));
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW = abstractC4858i.w();
                }
            } while (iW == this.f55481b);
            this.f55483d = iW;
            return;
        }
        C4869u c4869u = (C4869u) list;
        int i11 = this.f55481b & 7;
        if (i11 == 2) {
            int iX2 = abstractC4858i.x();
            S(iX2);
            int iD2 = abstractC4858i.d() + iX2;
            do {
                c4869u.e(abstractC4858i.n());
            } while (abstractC4858i.d() < iD2);
            return;
        }
        if (i11 != 5) {
            throw C4874z.b();
        }
        do {
            c4869u.e(abstractC4858i.n());
            if (abstractC4858i.e()) {
                return;
            } else {
                iW2 = abstractC4858i.w();
            }
        } while (iW2 == this.f55481b);
        this.f55483d = iW2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final boolean D() throws IOException {
        int i10;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (abstractC4858i.e() || (i10 = this.f55481b) == this.f55482c) {
            return false;
        }
        return abstractC4858i.z(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int E() throws IOException {
        R(5);
        return this.f55480a.q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void F(List<AbstractC4857h> list) throws IOException {
        int iW;
        if ((this.f55481b & 7) != 2) {
            throw C4874z.b();
        }
        do {
            list.add(o());
            AbstractC4858i abstractC4858i = this.f55480a;
            if (abstractC4858i.e()) {
                return;
            } else {
                iW = abstractC4858i.w();
            }
        } while (iW == this.f55481b);
        this.f55483d = iW;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void G(List<Double> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C4862m;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 1) {
                do {
                    list.add(Double.valueOf(abstractC4858i.j()));
                    if (abstractC4858i.e()) {
                        return;
                    } else {
                        iW = abstractC4858i.w();
                    }
                } while (iW == this.f55481b);
                this.f55483d = iW;
                return;
            }
            if (i10 != 2) {
                throw C4874z.b();
            }
            int iX = abstractC4858i.x();
            T(iX);
            int iD = abstractC4858i.d() + iX;
            do {
                list.add(Double.valueOf(abstractC4858i.j()));
            } while (abstractC4858i.d() < iD);
            return;
        }
        C4862m c4862m = (C4862m) list;
        int i11 = this.f55481b & 7;
        if (i11 == 1) {
            do {
                c4862m.e(abstractC4858i.j());
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW2 = abstractC4858i.w();
                }
            } while (iW2 == this.f55481b);
            this.f55483d = iW2;
            return;
        }
        if (i11 != 2) {
            throw C4874z.b();
        }
        int iX2 = abstractC4858i.x();
        T(iX2);
        int iD2 = abstractC4858i.d() + iX2;
        do {
            c4862m.e(abstractC4858i.j());
        } while (abstractC4858i.d() < iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final long H() throws IOException {
        R(0);
        return this.f55480a.p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final String I() throws IOException {
        R(2);
        return this.f55480a.v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final <T> T J(f0<T> f0Var, C4864o c4864o) throws IOException {
        R(3);
        return (T) N(f0Var, c4864o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final <T> void K(List<T> list, f0<T> f0Var, C4864o c4864o) throws IOException {
        int iW;
        int i10 = this.f55481b;
        if ((i10 & 7) != 2) {
            throw C4874z.b();
        }
        do {
            list.add(O(f0Var, c4864o));
            AbstractC4858i abstractC4858i = this.f55480a;
            if (abstractC4858i.e() || this.f55483d != 0) {
                return;
            } else {
                iW = abstractC4858i.w();
            }
        } while (iW == i10);
        this.f55483d = iW;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final <T> T L(f0<T> f0Var, C4864o c4864o) throws IOException {
        R(2);
        return (T) O(f0Var, c4864o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final <T> void M(List<T> list, f0<T> f0Var, C4864o c4864o) throws IOException {
        int iW;
        int i10 = this.f55481b;
        if ((i10 & 7) != 3) {
            throw C4874z.b();
        }
        do {
            list.add(N(f0Var, c4864o));
            AbstractC4858i abstractC4858i = this.f55480a;
            if (abstractC4858i.e() || this.f55483d != 0) {
                return;
            } else {
                iW = abstractC4858i.w();
            }
        } while (iW == i10);
        this.f55483d = iW;
    }

    public final <T> T N(f0<T> f0Var, C4864o c4864o) throws IOException {
        int i10 = this.f55482c;
        this.f55482c = ((this.f55481b >>> 3) << 3) | 4;
        try {
            T tD = f0Var.d();
            f0Var.e(tD, this, c4864o);
            f0Var.b(tD);
            if (this.f55481b != this.f55482c) {
                throw C4874z.e();
            }
            this.f55482c = i10;
            return tD;
        } catch (Throwable th2) {
            this.f55482c = i10;
            throw th2;
        }
    }

    public final <T> T O(f0<T> f0Var, C4864o c4864o) throws IOException {
        AbstractC4858i abstractC4858i = this.f55480a;
        int iX = abstractC4858i.x();
        if (abstractC4858i.f55448a >= abstractC4858i.f55449b) {
            throw new C4874z("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iG = abstractC4858i.g(iX);
        T tD = f0Var.d();
        abstractC4858i.f55448a++;
        f0Var.e(tD, this, c4864o);
        f0Var.b(tD);
        abstractC4858i.a(0);
        abstractC4858i.f55448a--;
        abstractC4858i.f(iG);
        return tD;
    }

    public final void P(List<String> list, boolean z10) throws IOException {
        int iW;
        int iW2;
        if ((this.f55481b & 7) != 2) {
            throw C4874z.b();
        }
        boolean z11 = list instanceof E;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z11 || z10) {
            do {
                list.add(z10 ? I() : z());
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW = abstractC4858i.w();
                }
            } while (iW == this.f55481b);
            this.f55483d = iW;
            return;
        }
        E e10 = (E) list;
        do {
            e10.D0(o());
            if (abstractC4858i.e()) {
                return;
            } else {
                iW2 = abstractC4858i.w();
            }
        } while (iW2 == this.f55481b);
        this.f55483d = iW2;
    }

    public final void Q(int i10) throws IOException {
        if (this.f55480a.d() != i10) {
            throw C4874z.f();
        }
    }

    public final void R(int i10) throws IOException {
        if ((this.f55481b & 7) != i10) {
            throw C4874z.b();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final long a() throws IOException {
        R(1);
        return this.f55480a.m();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void b(List<Integer> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C4872x;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 2) {
                int iX = abstractC4858i.x();
                S(iX);
                int iD = abstractC4858i.d() + iX;
                do {
                    list.add(Integer.valueOf(abstractC4858i.q()));
                } while (abstractC4858i.d() < iD);
                return;
            }
            if (i10 != 5) {
                throw C4874z.b();
            }
            do {
                list.add(Integer.valueOf(abstractC4858i.q()));
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW = abstractC4858i.w();
                }
            } while (iW == this.f55481b);
            this.f55483d = iW;
            return;
        }
        C4872x c4872x = (C4872x) list;
        int i11 = this.f55481b & 7;
        if (i11 == 2) {
            int iX2 = abstractC4858i.x();
            S(iX2);
            int iD2 = abstractC4858i.d() + iX2;
            do {
                c4872x.e(abstractC4858i.q());
            } while (abstractC4858i.d() < iD2);
            return;
        }
        if (i11 != 5) {
            throw C4874z.b();
        }
        do {
            c4872x.e(abstractC4858i.q());
            if (abstractC4858i.e()) {
                return;
            } else {
                iW2 = abstractC4858i.w();
            }
        } while (iW2 == this.f55481b);
        this.f55483d = iW2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void c(List<Long> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof G;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC4858i.t()));
                    if (abstractC4858i.e()) {
                        return;
                    } else {
                        iW = abstractC4858i.w();
                    }
                } while (iW == this.f55481b);
                this.f55483d = iW;
                return;
            }
            if (i10 != 2) {
                throw C4874z.b();
            }
            int iD = abstractC4858i.d() + abstractC4858i.x();
            do {
                list.add(Long.valueOf(abstractC4858i.t()));
            } while (abstractC4858i.d() < iD);
            Q(iD);
            return;
        }
        G g10 = (G) list;
        int i11 = this.f55481b & 7;
        if (i11 == 0) {
            do {
                g10.e(abstractC4858i.t());
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW2 = abstractC4858i.w();
                }
            } while (iW2 == this.f55481b);
            this.f55483d = iW2;
            return;
        }
        if (i11 != 2) {
            throw C4874z.b();
        }
        int iD2 = abstractC4858i.d() + abstractC4858i.x();
        do {
            g10.e(abstractC4858i.t());
        } while (abstractC4858i.d() < iD2);
        Q(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final boolean d() throws IOException {
        R(0);
        return this.f55480a.h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final long e() throws IOException {
        R(1);
        return this.f55480a.r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void f(List<Long> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof G;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC4858i.y()));
                    if (abstractC4858i.e()) {
                        return;
                    } else {
                        iW = abstractC4858i.w();
                    }
                } while (iW == this.f55481b);
                this.f55483d = iW;
                return;
            }
            if (i10 != 2) {
                throw C4874z.b();
            }
            int iD = abstractC4858i.d() + abstractC4858i.x();
            do {
                list.add(Long.valueOf(abstractC4858i.y()));
            } while (abstractC4858i.d() < iD);
            Q(iD);
            return;
        }
        G g10 = (G) list;
        int i11 = this.f55481b & 7;
        if (i11 == 0) {
            do {
                g10.e(abstractC4858i.y());
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW2 = abstractC4858i.w();
                }
            } while (iW2 == this.f55481b);
            this.f55483d = iW2;
            return;
        }
        if (i11 != 2) {
            throw C4874z.b();
        }
        int iD2 = abstractC4858i.d() + abstractC4858i.x();
        do {
            g10.e(abstractC4858i.y());
        } while (abstractC4858i.d() < iD2);
        Q(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int g() throws IOException {
        R(0);
        return this.f55480a.x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int getTag() {
        return this.f55481b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void h() throws IOException {
        R(2);
        AbstractC4858i abstractC4858i = this.f55480a;
        abstractC4858i.g(abstractC4858i.x());
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void i(List<Long> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof G;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(abstractC4858i.p()));
                    if (abstractC4858i.e()) {
                        return;
                    } else {
                        iW = abstractC4858i.w();
                    }
                } while (iW == this.f55481b);
                this.f55483d = iW;
                return;
            }
            if (i10 != 2) {
                throw C4874z.b();
            }
            int iD = abstractC4858i.d() + abstractC4858i.x();
            do {
                list.add(Long.valueOf(abstractC4858i.p()));
            } while (abstractC4858i.d() < iD);
            Q(iD);
            return;
        }
        G g10 = (G) list;
        int i11 = this.f55481b & 7;
        if (i11 == 0) {
            do {
                g10.e(abstractC4858i.p());
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW2 = abstractC4858i.w();
                }
            } while (iW2 == this.f55481b);
            this.f55483d = iW2;
            return;
        }
        if (i11 != 2) {
            throw C4874z.b();
        }
        int iD2 = abstractC4858i.d() + abstractC4858i.x();
        do {
            g10.e(abstractC4858i.p());
        } while (abstractC4858i.d() < iD2);
        Q(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void j(List<Integer> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C4872x;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC4858i.k()));
                    if (abstractC4858i.e()) {
                        return;
                    } else {
                        iW = abstractC4858i.w();
                    }
                } while (iW == this.f55481b);
                this.f55483d = iW;
                return;
            }
            if (i10 != 2) {
                throw C4874z.b();
            }
            int iD = abstractC4858i.d() + abstractC4858i.x();
            do {
                list.add(Integer.valueOf(abstractC4858i.k()));
            } while (abstractC4858i.d() < iD);
            Q(iD);
            return;
        }
        C4872x c4872x = (C4872x) list;
        int i11 = this.f55481b & 7;
        if (i11 == 0) {
            do {
                c4872x.e(abstractC4858i.k());
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW2 = abstractC4858i.w();
                }
            } while (iW2 == this.f55481b);
            this.f55483d = iW2;
            return;
        }
        if (i11 != 2) {
            throw C4874z.b();
        }
        int iD2 = abstractC4858i.d() + abstractC4858i.x();
        do {
            c4872x.e(abstractC4858i.k());
        } while (abstractC4858i.d() < iD2);
        Q(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int k() throws IOException {
        R(0);
        return this.f55480a.k();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int l() throws IOException {
        R(0);
        return this.f55480a.s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void m(List<Boolean> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C4855f;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC4858i.h()));
                    if (abstractC4858i.e()) {
                        return;
                    } else {
                        iW = abstractC4858i.w();
                    }
                } while (iW == this.f55481b);
                this.f55483d = iW;
                return;
            }
            if (i10 != 2) {
                throw C4874z.b();
            }
            int iD = abstractC4858i.d() + abstractC4858i.x();
            do {
                list.add(Boolean.valueOf(abstractC4858i.h()));
            } while (abstractC4858i.d() < iD);
            Q(iD);
            return;
        }
        C4855f c4855f = (C4855f) list;
        int i11 = this.f55481b & 7;
        if (i11 == 0) {
            do {
                c4855f.e(abstractC4858i.h());
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW2 = abstractC4858i.w();
                }
            } while (iW2 == this.f55481b);
            this.f55483d = iW2;
            return;
        }
        if (i11 != 2) {
            throw C4874z.b();
        }
        int iD2 = abstractC4858i.d() + abstractC4858i.x();
        do {
            c4855f.e(abstractC4858i.h());
        } while (abstractC4858i.d() < iD2);
        Q(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void n(List<String> list) throws IOException {
        P(list, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final AbstractC4857h o() throws IOException {
        R(2);
        return this.f55480a.i();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int p() throws IOException {
        R(0);
        return this.f55480a.o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void q(List<Long> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof G;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC4858i.m()));
                    if (abstractC4858i.e()) {
                        return;
                    } else {
                        iW = abstractC4858i.w();
                    }
                } while (iW == this.f55481b);
                this.f55483d = iW;
                return;
            }
            if (i10 != 2) {
                throw C4874z.b();
            }
            int iX = abstractC4858i.x();
            T(iX);
            int iD = abstractC4858i.d() + iX;
            do {
                list.add(Long.valueOf(abstractC4858i.m()));
            } while (abstractC4858i.d() < iD);
            return;
        }
        G g10 = (G) list;
        int i11 = this.f55481b & 7;
        if (i11 == 1) {
            do {
                g10.e(abstractC4858i.m());
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW2 = abstractC4858i.w();
                }
            } while (iW2 == this.f55481b);
            this.f55483d = iW2;
            return;
        }
        if (i11 != 2) {
            throw C4874z.b();
        }
        int iX2 = abstractC4858i.x();
        T(iX2);
        int iD2 = abstractC4858i.d() + iX2;
        do {
            g10.e(abstractC4858i.m());
        } while (abstractC4858i.d() < iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void r(List<Integer> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C4872x;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC4858i.s()));
                    if (abstractC4858i.e()) {
                        return;
                    } else {
                        iW = abstractC4858i.w();
                    }
                } while (iW == this.f55481b);
                this.f55483d = iW;
                return;
            }
            if (i10 != 2) {
                throw C4874z.b();
            }
            int iD = abstractC4858i.d() + abstractC4858i.x();
            do {
                list.add(Integer.valueOf(abstractC4858i.s()));
            } while (abstractC4858i.d() < iD);
            Q(iD);
            return;
        }
        C4872x c4872x = (C4872x) list;
        int i11 = this.f55481b & 7;
        if (i11 == 0) {
            do {
                c4872x.e(abstractC4858i.s());
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW2 = abstractC4858i.w();
                }
            } while (iW2 == this.f55481b);
            this.f55483d = iW2;
            return;
        }
        if (i11 != 2) {
            throw C4874z.b();
        }
        int iD2 = abstractC4858i.d() + abstractC4858i.x();
        do {
            c4872x.e(abstractC4858i.s());
        } while (abstractC4858i.d() < iD2);
        Q(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final double readDouble() throws IOException {
        R(1);
        return this.f55480a.j();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final float readFloat() throws IOException {
        R(5);
        return this.f55480a.n();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final long s() throws IOException {
        R(0);
        return this.f55480a.y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void t(List<Integer> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C4872x;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC4858i.x()));
                    if (abstractC4858i.e()) {
                        return;
                    } else {
                        iW = abstractC4858i.w();
                    }
                } while (iW == this.f55481b);
                this.f55483d = iW;
                return;
            }
            if (i10 != 2) {
                throw C4874z.b();
            }
            int iD = abstractC4858i.d() + abstractC4858i.x();
            do {
                list.add(Integer.valueOf(abstractC4858i.x()));
            } while (abstractC4858i.d() < iD);
            Q(iD);
            return;
        }
        C4872x c4872x = (C4872x) list;
        int i11 = this.f55481b & 7;
        if (i11 == 0) {
            do {
                c4872x.e(abstractC4858i.x());
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW2 = abstractC4858i.w();
                }
            } while (iW2 == this.f55481b);
            this.f55483d = iW2;
            return;
        }
        if (i11 != 2) {
            throw C4874z.b();
        }
        int iD2 = abstractC4858i.d() + abstractC4858i.x();
        do {
            c4872x.e(abstractC4858i.x());
        } while (abstractC4858i.d() < iD2);
        Q(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int u() throws IOException {
        R(5);
        return this.f55480a.l();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void v(List<Long> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof G;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(abstractC4858i.r()));
                    if (abstractC4858i.e()) {
                        return;
                    } else {
                        iW = abstractC4858i.w();
                    }
                } while (iW == this.f55481b);
                this.f55483d = iW;
                return;
            }
            if (i10 != 2) {
                throw C4874z.b();
            }
            int iX = abstractC4858i.x();
            T(iX);
            int iD = abstractC4858i.d() + iX;
            do {
                list.add(Long.valueOf(abstractC4858i.r()));
            } while (abstractC4858i.d() < iD);
            return;
        }
        G g10 = (G) list;
        int i11 = this.f55481b & 7;
        if (i11 == 1) {
            do {
                g10.e(abstractC4858i.r());
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW2 = abstractC4858i.w();
                }
            } while (iW2 == this.f55481b);
            this.f55483d = iW2;
            return;
        }
        if (i11 != 2) {
            throw C4874z.b();
        }
        int iX2 = abstractC4858i.x();
        T(iX2);
        int iD2 = abstractC4858i.d() + iX2;
        do {
            g10.e(abstractC4858i.r());
        } while (abstractC4858i.d() < iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void w(List<Integer> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C4872x;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC4858i.o()));
                    if (abstractC4858i.e()) {
                        return;
                    } else {
                        iW = abstractC4858i.w();
                    }
                } while (iW == this.f55481b);
                this.f55483d = iW;
                return;
            }
            if (i10 != 2) {
                throw C4874z.b();
            }
            int iD = abstractC4858i.d() + abstractC4858i.x();
            do {
                list.add(Integer.valueOf(abstractC4858i.o()));
            } while (abstractC4858i.d() < iD);
            Q(iD);
            return;
        }
        C4872x c4872x = (C4872x) list;
        int i11 = this.f55481b & 7;
        if (i11 == 0) {
            do {
                c4872x.e(abstractC4858i.o());
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW2 = abstractC4858i.w();
                }
            } while (iW2 == this.f55481b);
            this.f55483d = iW2;
            return;
        }
        if (i11 != 2) {
            throw C4874z.b();
        }
        int iD2 = abstractC4858i.d() + abstractC4858i.x();
        do {
            c4872x.e(abstractC4858i.o());
        } while (abstractC4858i.d() < iD2);
        Q(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void x(List<Integer> list) throws IOException {
        int iW;
        int iW2;
        boolean z10 = list instanceof C4872x;
        AbstractC4858i abstractC4858i = this.f55480a;
        if (!z10) {
            int i10 = this.f55481b & 7;
            if (i10 == 2) {
                int iX = abstractC4858i.x();
                S(iX);
                int iD = abstractC4858i.d() + iX;
                do {
                    list.add(Integer.valueOf(abstractC4858i.l()));
                } while (abstractC4858i.d() < iD);
                return;
            }
            if (i10 != 5) {
                throw C4874z.b();
            }
            do {
                list.add(Integer.valueOf(abstractC4858i.l()));
                if (abstractC4858i.e()) {
                    return;
                } else {
                    iW = abstractC4858i.w();
                }
            } while (iW == this.f55481b);
            this.f55483d = iW;
            return;
        }
        C4872x c4872x = (C4872x) list;
        int i11 = this.f55481b & 7;
        if (i11 == 2) {
            int iX2 = abstractC4858i.x();
            S(iX2);
            int iD2 = abstractC4858i.d() + iX2;
            do {
                c4872x.e(abstractC4858i.l());
            } while (abstractC4858i.d() < iD2);
            return;
        }
        if (i11 != 5) {
            throw C4874z.b();
        }
        do {
            c4872x.e(abstractC4858i.l());
            if (abstractC4858i.e()) {
                return;
            } else {
                iW2 = abstractC4858i.w();
            }
        } while (iW2 == this.f55481b);
        this.f55483d = iW2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final long y() throws IOException {
        R(0);
        return this.f55480a.t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final String z() throws IOException {
        R(2);
        return this.f55480a.u();
    }
}
