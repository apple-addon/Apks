package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4861l implements com.google.crypto.tink.shaded.protobuf.t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.AbstractC4860k.a f55490a;

    public C4861l(com.google.crypto.tink.shaded.protobuf.AbstractC4860k.a r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "output"
            com.google.crypto.tink.shaded.protobuf.C4873y.a(r2, r0)
            r1.f55490a = r2
            r2.f55486b = r1
            return
    }

    public final void a(int r1, boolean r2) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.k$a r0 = r0.f55490a
            r0.x1(r1, r2)
            return
    }

    public final void b(int r1, com.google.crypto.tink.shaded.protobuf.AbstractC4857h r2) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.k$a r0 = r0.f55490a
            r0.y1(r1, r2)
            return
    }

    public final void c(int r1, double r2) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.k$a r0 = r0.f55490a
            r0.getClass()
            long r2 = java.lang.Double.doubleToRawLongBits(r2)
            r0.B1(r1, r2)
            return
    }

    public final void d(int r1, int r2) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.k$a r0 = r0.f55490a
            r0.D1(r1, r2)
            return
    }

    public final void e(int r1, int r2) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.k$a r0 = r0.f55490a
            r0.z1(r1, r2)
            return
    }

    public final void f(int r1, long r2) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.k$a r0 = r0.f55490a
            r0.B1(r1, r2)
            return
    }

    public final void g(float r1, int r2) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.k$a r0 = r0.f55490a
            r0.getClass()
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            r0.z1(r2, r1)
            return
    }

    public final void h(int r2, java.lang.Object r3, com.google.crypto.tink.shaded.protobuf.f0 r4) throws java.io.IOException {
            r1 = this;
            com.google.crypto.tink.shaded.protobuf.P r3 = (com.google.crypto.tink.shaded.protobuf.P) r3
            com.google.crypto.tink.shaded.protobuf.k$a r1 = r1.f55490a
            r0 = 3
            r1.H1(r2, r0)
            com.google.crypto.tink.shaded.protobuf.l r0 = r1.f55486b
            r4.h(r3, r0)
            r3 = 4
            r1.H1(r2, r3)
            return
    }

    public final void i(int r1, int r2) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.k$a r0 = r0.f55490a
            r0.D1(r1, r2)
            return
    }

    public final void j(int r1, long r2) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.k$a r0 = r0.f55490a
            r0.K1(r1, r2)
            return
    }

    public final void k(int r3, java.lang.Object r4, com.google.crypto.tink.shaded.protobuf.f0 r5) throws java.io.IOException {
            r2 = this;
            com.google.crypto.tink.shaded.protobuf.P r4 = (com.google.crypto.tink.shaded.protobuf.P) r4
            r0 = 2
            com.google.crypto.tink.shaded.protobuf.k$a r2 = r2.f55490a
            r2.H1(r3, r0)
            r3 = r4
            com.google.crypto.tink.shaded.protobuf.a r3 = (com.google.crypto.tink.shaded.protobuf.AbstractC4850a) r3
            int r0 = r3.d()
            r1 = -1
            if (r0 != r1) goto L19
            int r0 = r5.i(r3)
            r3.g(r0)
        L19:
            r2.J1(r0)
            com.google.crypto.tink.shaded.protobuf.l r2 = r2.f55486b
            r5.h(r4, r2)
            return
    }

    public final void l(int r6, java.lang.Object r7) throws java.io.IOException {
            r5 = this;
            boolean r0 = r7 instanceof com.google.crypto.tink.shaded.protobuf.AbstractC4857h
            r1 = 4
            r2 = 2
            r3 = 3
            r4 = 1
            com.google.crypto.tink.shaded.protobuf.k$a r5 = r5.f55490a
            if (r0 == 0) goto L19
            com.google.crypto.tink.shaded.protobuf.h r7 = (com.google.crypto.tink.shaded.protobuf.AbstractC4857h) r7
            r5.H1(r4, r3)
            r5.I1(r2, r6)
            r5.y1(r3, r7)
            r5.H1(r4, r1)
            return
        L19:
            com.google.crypto.tink.shaded.protobuf.P r7 = (com.google.crypto.tink.shaded.protobuf.P) r7
            r5.H1(r4, r3)
            r5.I1(r2, r6)
            r5.H1(r3, r2)
            int r6 = r7.getSerializedSize()
            r5.J1(r6)
            r7.b(r5)
            r5.H1(r4, r1)
            return
    }

    public final void m(int r1, int r2) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.k$a r0 = r0.f55490a
            r0.z1(r1, r2)
            return
    }

    public final void n(int r1, long r2) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.k$a r0 = r0.f55490a
            r0.B1(r1, r2)
            return
    }

    public final void o(int r2, int r3) throws java.io.IOException {
            r1 = this;
            int r0 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r0
            com.google.crypto.tink.shaded.protobuf.k$a r1 = r1.f55490a
            r1.I1(r2, r3)
            return
    }

    public final void p(int r4, long r5) throws java.io.IOException {
            r3 = this;
            r0 = 1
            long r0 = r5 << r0
            r2 = 63
            long r5 = r5 >> r2
            long r5 = r5 ^ r0
            com.google.crypto.tink.shaded.protobuf.k$a r3 = r3.f55490a
            r3.K1(r4, r5)
            return
    }

    public final void q(int r1, int r2) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.k$a r0 = r0.f55490a
            r0.I1(r1, r2)
            return
    }

    public final void r(int r1, long r2) throws java.io.IOException {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.k$a r0 = r0.f55490a
            r0.K1(r1, r2)
            return
    }
}
