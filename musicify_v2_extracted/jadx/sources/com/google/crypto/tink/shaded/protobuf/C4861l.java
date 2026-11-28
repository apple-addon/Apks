package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4861l implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4860k.a f55490a;

    public C4861l(AbstractC4860k.a aVar) {
        C4873y.a(aVar, "output");
        this.f55490a = aVar;
        aVar.f55486b = this;
    }

    public final void a(int i10, boolean z10) throws IOException {
        this.f55490a.x1(i10, z10);
    }

    public final void b(int i10, AbstractC4857h abstractC4857h) throws IOException {
        this.f55490a.y1(i10, abstractC4857h);
    }

    public final void c(int i10, double d10) throws IOException {
        AbstractC4860k.a aVar = this.f55490a;
        aVar.getClass();
        aVar.B1(i10, Double.doubleToRawLongBits(d10));
    }

    public final void d(int i10, int i11) throws IOException {
        this.f55490a.D1(i10, i11);
    }

    public final void e(int i10, int i11) throws IOException {
        this.f55490a.z1(i10, i11);
    }

    public final void f(int i10, long j10) throws IOException {
        this.f55490a.B1(i10, j10);
    }

    public final void g(float f10, int i10) throws IOException {
        AbstractC4860k.a aVar = this.f55490a;
        aVar.getClass();
        aVar.z1(i10, Float.floatToRawIntBits(f10));
    }

    public final void h(int i10, Object obj, f0 f0Var) throws IOException {
        AbstractC4860k.a aVar = this.f55490a;
        aVar.H1(i10, 3);
        f0Var.h((P) obj, aVar.f55486b);
        aVar.H1(i10, 4);
    }

    public final void i(int i10, int i11) throws IOException {
        this.f55490a.D1(i10, i11);
    }

    public final void j(int i10, long j10) throws IOException {
        this.f55490a.K1(i10, j10);
    }

    public final void k(int i10, Object obj, f0 f0Var) throws IOException {
        P p8 = (P) obj;
        AbstractC4860k.a aVar = this.f55490a;
        aVar.H1(i10, 2);
        AbstractC4850a abstractC4850a = (AbstractC4850a) p8;
        int iD = abstractC4850a.d();
        if (iD == -1) {
            iD = f0Var.i(abstractC4850a);
            abstractC4850a.g(iD);
        }
        aVar.J1(iD);
        f0Var.h(p8, aVar.f55486b);
    }

    public final void l(int i10, Object obj) throws IOException {
        boolean z10 = obj instanceof AbstractC4857h;
        AbstractC4860k.a aVar = this.f55490a;
        if (z10) {
            aVar.H1(1, 3);
            aVar.I1(2, i10);
            aVar.y1(3, (AbstractC4857h) obj);
            aVar.H1(1, 4);
            return;
        }
        P p8 = (P) obj;
        aVar.H1(1, 3);
        aVar.I1(2, i10);
        aVar.H1(3, 2);
        aVar.J1(p8.getSerializedSize());
        p8.b(aVar);
        aVar.H1(1, 4);
    }

    public final void m(int i10, int i11) throws IOException {
        this.f55490a.z1(i10, i11);
    }

    public final void n(int i10, long j10) throws IOException {
        this.f55490a.B1(i10, j10);
    }

    public final void o(int i10, int i11) throws IOException {
        AbstractC4860k.a aVar = this.f55490a;
        aVar.I1(i10, (i11 >> 31) ^ (i11 << 1));
    }

    public final void p(int i10, long j10) throws IOException {
        AbstractC4860k.a aVar = this.f55490a;
        aVar.K1(i10, (j10 >> 63) ^ (j10 << 1));
    }

    public final void q(int i10, int i11) throws IOException {
        this.f55490a.I1(i10, i11);
    }

    public final void r(int i10, long j10) throws IOException {
        this.f55490a.K1(i10, j10);
    }
}
