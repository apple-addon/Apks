package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17997l implements InterfaceC17969U0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC17995k f57388a;

    public C17997l(AbstractC17995k abstractC17995k) {
        C17949K.m23276a(abstractC17995k, "output");
        this.f57388a = abstractC17995k;
        abstractC17995k.f57375a = this;
    }

    /* JADX INFO: renamed from: a */
    public final void m23628a(int i10, boolean z10) throws IOException {
        this.f57388a.mo23602x(i10, z10);
    }

    /* JADX INFO: renamed from: b */
    public final void m23629b(int i10, AbstractC17989h abstractC17989h) throws IOException {
        this.f57388a.mo23604z(i10, abstractC17989h);
    }

    /* JADX INFO: renamed from: c */
    public final void m23630c(int i10, double d10) throws IOException {
        this.f57388a.m23580B(i10, d10);
    }

    /* JADX INFO: renamed from: d */
    public final void m23631d(int i10, int i11) throws IOException {
        this.f57388a.mo23586H(i10, i11);
    }

    /* JADX INFO: renamed from: e */
    public final void m23632e(int i10, int i11) throws IOException {
        this.f57388a.mo23581C(i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public final void m23633f(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        AbstractC17995k abstractC17995k = this.f57388a;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC17995k.mo23581C(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17995k.f57373b;
            i12 += 4;
        }
        abstractC17995k.mo23597S(i12);
        while (i11 < list.size()) {
            abstractC17995k.mo23582D(list.get(i11).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m23634g(int i10, long j10) throws IOException {
        this.f57388a.mo23583E(i10, j10);
    }

    /* JADX INFO: renamed from: h */
    public final void m23635h(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        AbstractC17995k abstractC17995k = this.f57388a;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC17995k.mo23583E(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            Logger logger = AbstractC17995k.f57373b;
            i12 += 8;
        }
        abstractC17995k.mo23597S(i12);
        while (i11 < list.size()) {
            abstractC17995k.mo23584F(list.get(i11).longValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m23636i(float f10, int i10) throws IOException {
        this.f57388a.m23585G(f10, i10);
    }

    /* JADX INFO: renamed from: j */
    public final void m23637j(int i10, Object obj, InterfaceC17930A0 interfaceC17930A0) throws IOException {
        AbstractC17995k abstractC17995k = this.f57388a;
        abstractC17995k.mo23595Q(i10, 3);
        interfaceC17930A0.mo23089e((InterfaceC17988g0) obj, abstractC17995k.f57375a);
        abstractC17995k.mo23595Q(i10, 4);
    }

    /* JADX INFO: renamed from: k */
    public final void m23638k(int i10, int i11) throws IOException {
        this.f57388a.mo23586H(i10, i11);
    }

    /* JADX INFO: renamed from: l */
    public final void m23639l(int i10, long j10) throws IOException {
        this.f57388a.mo23598T(i10, j10);
    }

    /* JADX INFO: renamed from: m */
    public final void m23640m(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        AbstractC17995k abstractC17995k = this.f57388a;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC17995k.mo23598T(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        abstractC17995k.mo23595Q(i10, 2);
        int iM23578u = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM23578u += AbstractC17995k.m23578u(list.get(i12).longValue());
        }
        abstractC17995k.mo23597S(iM23578u);
        while (i11 < list.size()) {
            abstractC17995k.mo23599U(list.get(i11).longValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m23641n(int i10, Object obj, InterfaceC17930A0 interfaceC17930A0) throws IOException {
        this.f57388a.mo23589K(i10, (InterfaceC17988g0) obj, interfaceC17930A0);
    }

    /* JADX INFO: renamed from: o */
    public final void m23642o(int i10, Object obj) throws IOException {
        boolean z10 = obj instanceof AbstractC17989h;
        AbstractC17995k abstractC17995k = this.f57388a;
        if (z10) {
            abstractC17995k.mo23592N(i10, (AbstractC17989h) obj);
        } else {
            abstractC17995k.mo23591M(i10, (InterfaceC17988g0) obj);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m23643p(int i10, int i11) throws IOException {
        this.f57388a.mo23581C(i10, i11);
    }

    /* JADX INFO: renamed from: q */
    public final void m23644q(int i10, long j10) throws IOException {
        this.f57388a.mo23583E(i10, j10);
    }

    /* JADX INFO: renamed from: r */
    public final void m23645r(int i10, int i11) throws IOException {
        AbstractC17995k abstractC17995k = this.f57388a;
        abstractC17995k.mo23596R(i10, (i11 >> 31) ^ (i11 << 1));
    }

    /* JADX INFO: renamed from: s */
    public final void m23646s(int i10, long j10) throws IOException {
        AbstractC17995k abstractC17995k = this.f57388a;
        abstractC17995k.mo23598T(i10, (j10 >> 63) ^ (j10 << 1));
    }

    /* JADX INFO: renamed from: t */
    public final void m23647t(int i10, int i11) throws IOException {
        this.f57388a.mo23596R(i10, i11);
    }

    /* JADX INFO: renamed from: u */
    public final void m23648u(int i10, long j10) throws IOException {
        this.f57388a.mo23598T(i10, j10);
    }
}
