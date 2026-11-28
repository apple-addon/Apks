package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17754l implements InterfaceC17771t0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC17752k.a f56964a;

    public C17754l(AbstractC17752k.a aVar) {
        C17776y.m23012a(aVar, "output");
        this.f56964a = aVar;
        aVar.f56960b = this;
    }

    /* JADX INFO: renamed from: a */
    public final void m22886a(int i10, boolean z10) throws IOException {
        this.f56964a.m22883x1(i10, z10);
    }

    /* JADX INFO: renamed from: b */
    public final void m22887b(int i10, AbstractC17746h abstractC17746h) throws IOException {
        this.f56964a.m22884y1(i10, abstractC17746h);
    }

    /* JADX INFO: renamed from: c */
    public final void m22888c(int i10, double d10) throws IOException {
        AbstractC17752k.a aVar = this.f56964a;
        aVar.getClass();
        aVar.m22870B1(i10, Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: d */
    public final void m22889d(int i10, int i11) throws IOException {
        this.f56964a.m22872D1(i10, i11);
    }

    /* JADX INFO: renamed from: e */
    public final void m22890e(int i10, int i11) throws IOException {
        this.f56964a.m22885z1(i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public final void m22891f(int i10, long j10) throws IOException {
        this.f56964a.m22870B1(i10, j10);
    }

    /* JADX INFO: renamed from: g */
    public final void m22892g(float f10, int i10) throws IOException {
        AbstractC17752k.a aVar = this.f56964a;
        aVar.getClass();
        aVar.m22885z1(i10, Float.floatToRawIntBits(f10));
    }

    /* JADX INFO: renamed from: h */
    public final void m22893h(int i10, Object obj, InterfaceC17743f0 interfaceC17743f0) throws IOException {
        AbstractC17752k.a aVar = this.f56964a;
        aVar.m22876H1(i10, 3);
        interfaceC17743f0.mo22666h((InterfaceC17722P) obj, aVar.f56960b);
        aVar.m22876H1(i10, 4);
    }

    /* JADX INFO: renamed from: i */
    public final void m22894i(int i10, int i11) throws IOException {
        this.f56964a.m22872D1(i10, i11);
    }

    /* JADX INFO: renamed from: j */
    public final void m22895j(int i10, long j10) throws IOException {
        this.f56964a.m22879K1(i10, j10);
    }

    /* JADX INFO: renamed from: k */
    public final void m22896k(int i10, Object obj, InterfaceC17743f0 interfaceC17743f0) throws IOException {
        InterfaceC17722P interfaceC17722P = (InterfaceC17722P) obj;
        AbstractC17752k.a aVar = this.f56964a;
        aVar.m22876H1(i10, 2);
        AbstractC17732a abstractC17732a = (AbstractC17732a) interfaceC17722P;
        int iMo22684d = abstractC17732a.mo22684d();
        if (iMo22684d == -1) {
            iMo22684d = interfaceC17743f0.mo22667i(abstractC17732a);
            abstractC17732a.mo22686g(iMo22684d);
        }
        aVar.m22878J1(iMo22684d);
        interfaceC17743f0.mo22666h(interfaceC17722P, aVar.f56960b);
    }

    /* JADX INFO: renamed from: l */
    public final void m22897l(int i10, Object obj) throws IOException {
        boolean z10 = obj instanceof AbstractC17746h;
        AbstractC17752k.a aVar = this.f56964a;
        if (z10) {
            aVar.m22876H1(1, 3);
            aVar.m22877I1(2, i10);
            aVar.m22884y1(3, (AbstractC17746h) obj);
            aVar.m22876H1(1, 4);
            return;
        }
        InterfaceC17722P interfaceC17722P = (InterfaceC17722P) obj;
        aVar.m22876H1(1, 3);
        aVar.m22877I1(2, i10);
        aVar.m22876H1(3, 2);
        aVar.m22878J1(interfaceC17722P.getSerializedSize());
        interfaceC17722P.mo22627b(aVar);
        aVar.m22876H1(1, 4);
    }

    /* JADX INFO: renamed from: m */
    public final void m22898m(int i10, int i11) throws IOException {
        this.f56964a.m22885z1(i10, i11);
    }

    /* JADX INFO: renamed from: n */
    public final void m22899n(int i10, long j10) throws IOException {
        this.f56964a.m22870B1(i10, j10);
    }

    /* JADX INFO: renamed from: o */
    public final void m22900o(int i10, int i11) throws IOException {
        AbstractC17752k.a aVar = this.f56964a;
        aVar.m22877I1(i10, (i11 >> 31) ^ (i11 << 1));
    }

    /* JADX INFO: renamed from: p */
    public final void m22901p(int i10, long j10) throws IOException {
        AbstractC17752k.a aVar = this.f56964a;
        aVar.m22879K1(i10, (j10 >> 63) ^ (j10 << 1));
    }

    /* JADX INFO: renamed from: q */
    public final void m22902q(int i10, int i11) throws IOException {
        this.f56964a.m22877I1(i10, i11);
    }

    /* JADX INFO: renamed from: r */
    public final void m22903r(int i10, long j10) throws IOException {
        this.f56964a.m22879K1(i10, j10);
    }
}
