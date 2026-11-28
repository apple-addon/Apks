package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4898l implements U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4896k f55908a;

    public C4898l(AbstractC4896k abstractC4896k) {
        K.a(abstractC4896k, "output");
        this.f55908a = abstractC4896k;
        abstractC4896k.f55895a = this;
    }

    public final void a(int i10, boolean z10) throws IOException {
        this.f55908a.x(i10, z10);
    }

    public final void b(int i10, AbstractC4890h abstractC4890h) throws IOException {
        this.f55908a.z(i10, abstractC4890h);
    }

    public final void c(int i10, double d10) throws IOException {
        this.f55908a.B(i10, d10);
    }

    public final void d(int i10, int i11) throws IOException {
        this.f55908a.H(i10, i11);
    }

    public final void e(int i10, int i11) throws IOException {
        this.f55908a.C(i10, i11);
    }

    public final void f(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        AbstractC4896k abstractC4896k = this.f55908a;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC4896k.C(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4896k.f55893b;
            i12 += 4;
        }
        abstractC4896k.S(i12);
        while (i11 < list.size()) {
            abstractC4896k.D(list.get(i11).intValue());
            i11++;
        }
    }

    public final void g(int i10, long j10) throws IOException {
        this.f55908a.E(i10, j10);
    }

    public final void h(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        AbstractC4896k abstractC4896k = this.f55908a;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC4896k.E(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC4896k.f55893b;
            i12 += 8;
        }
        abstractC4896k.S(i12);
        while (i11 < list.size()) {
            abstractC4896k.F(list.get(i11).longValue());
            i11++;
        }
    }

    public final void i(float f10, int i10) throws IOException {
        this.f55908a.G(f10, i10);
    }

    public final void j(int i10, Object obj, A0 a10) throws IOException {
        AbstractC4896k abstractC4896k = this.f55908a;
        abstractC4896k.Q(i10, 3);
        a10.e((InterfaceC4889g0) obj, abstractC4896k.f55895a);
        abstractC4896k.Q(i10, 4);
    }

    public final void k(int i10, int i11) throws IOException {
        this.f55908a.H(i10, i11);
    }

    public final void l(int i10, long j10) throws IOException {
        this.f55908a.T(i10, j10);
    }

    public final void m(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        AbstractC4896k abstractC4896k = this.f55908a;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC4896k.T(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        abstractC4896k.Q(i10, 2);
        int iU = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iU += AbstractC4896k.u(list.get(i12).longValue());
        }
        abstractC4896k.S(iU);
        while (i11 < list.size()) {
            abstractC4896k.U(list.get(i11).longValue());
            i11++;
        }
    }

    public final void n(int i10, Object obj, A0 a10) throws IOException {
        this.f55908a.K(i10, (InterfaceC4889g0) obj, a10);
    }

    public final void o(int i10, Object obj) throws IOException {
        boolean z10 = obj instanceof AbstractC4890h;
        AbstractC4896k abstractC4896k = this.f55908a;
        if (z10) {
            abstractC4896k.N(i10, (AbstractC4890h) obj);
        } else {
            abstractC4896k.M(i10, (InterfaceC4889g0) obj);
        }
    }

    public final void p(int i10, int i11) throws IOException {
        this.f55908a.C(i10, i11);
    }

    public final void q(int i10, long j10) throws IOException {
        this.f55908a.E(i10, j10);
    }

    public final void r(int i10, int i11) throws IOException {
        AbstractC4896k abstractC4896k = this.f55908a;
        abstractC4896k.R(i10, (i11 >> 31) ^ (i11 << 1));
    }

    public final void s(int i10, long j10) throws IOException {
        AbstractC4896k abstractC4896k = this.f55908a;
        abstractC4896k.T(i10, (j10 >> 63) ^ (j10 << 1));
    }

    public final void t(int i10, int i11) throws IOException {
        this.f55908a.R(i10, i11);
    }

    public final void u(int i10, long j10) throws IOException {
        this.f55908a.T(i10, j10);
    }
}
