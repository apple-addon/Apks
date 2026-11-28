package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4898l implements com.google.protobuf.U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.protobuf.AbstractC4896k f55908a;

    public C4898l(com.google.protobuf.AbstractC4896k r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "output"
            com.google.protobuf.K.a(r2, r0)
            r1.f55908a = r2
            r2.f55895a = r1
            return
    }

    public final void a(int r1, boolean r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            r0.x(r1, r2)
            return
    }

    public final void b(int r1, com.google.protobuf.AbstractC4890h r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            r0.z(r1, r2)
            return
    }

    public final void c(int r1, double r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            r0.B(r1, r2)
            return
    }

    public final void d(int r1, int r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            r0.H(r1, r2)
            return
    }

    public final void e(int r1, int r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            r0.C(r1, r2)
            return
    }

    public final void f(int r3, java.util.List<java.lang.Integer> r4, boolean r5) throws java.io.IOException {
            r2 = this;
            r0 = 0
            com.google.protobuf.k r2 = r2.f55908a
            if (r5 == 0) goto L3a
            r5 = 2
            r2.Q(r3, r5)
            r3 = r0
            r5 = r3
        Lb:
            int r1 = r4.size()
            if (r3 >= r1) goto L21
            java.lang.Object r1 = r4.get(r3)
            java.lang.Integer r1 = (java.lang.Integer) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.protobuf.AbstractC4896k.f55893b
            int r5 = r5 + 4
            int r3 = r3 + 1
            goto Lb
        L21:
            r2.S(r5)
        L24:
            int r3 = r4.size()
            if (r0 >= r3) goto L50
            java.lang.Object r3 = r4.get(r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r2.D(r3)
            int r0 = r0 + 1
            goto L24
        L3a:
            int r5 = r4.size()
            if (r0 >= r5) goto L50
            java.lang.Object r5 = r4.get(r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r2.C(r3, r5)
            int r0 = r0 + 1
            goto L3a
        L50:
            return
    }

    public final void g(int r1, long r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            r0.E(r1, r2)
            return
    }

    public final void h(int r4, java.util.List<java.lang.Long> r5, boolean r6) throws java.io.IOException {
            r3 = this;
            r0 = 0
            com.google.protobuf.k r3 = r3.f55908a
            if (r6 == 0) goto L3a
            r6 = 2
            r3.Q(r4, r6)
            r4 = r0
            r6 = r4
        Lb:
            int r1 = r5.size()
            if (r4 >= r1) goto L21
            java.lang.Object r1 = r5.get(r4)
            java.lang.Long r1 = (java.lang.Long) r1
            r1.getClass()
            java.util.logging.Logger r1 = com.google.protobuf.AbstractC4896k.f55893b
            int r6 = r6 + 8
            int r4 = r4 + 1
            goto Lb
        L21:
            r3.S(r6)
        L24:
            int r4 = r5.size()
            if (r0 >= r4) goto L50
            java.lang.Object r4 = r5.get(r0)
            java.lang.Long r4 = (java.lang.Long) r4
            long r1 = r4.longValue()
            r3.F(r1)
            int r0 = r0 + 1
            goto L24
        L3a:
            int r6 = r5.size()
            if (r0 >= r6) goto L50
            java.lang.Object r6 = r5.get(r0)
            java.lang.Long r6 = (java.lang.Long) r6
            long r1 = r6.longValue()
            r3.E(r4, r1)
            int r0 = r0 + 1
            goto L3a
        L50:
            return
    }

    public final void i(float r1, int r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            r0.G(r1, r2)
            return
    }

    public final void j(int r2, java.lang.Object r3, com.google.protobuf.A0 r4) throws java.io.IOException {
            r1 = this;
            com.google.protobuf.g0 r3 = (com.google.protobuf.InterfaceC4889g0) r3
            com.google.protobuf.k r1 = r1.f55908a
            r0 = 3
            r1.Q(r2, r0)
            com.google.protobuf.l r0 = r1.f55895a
            r4.e(r3, r0)
            r3 = 4
            r1.Q(r2, r3)
            return
    }

    public final void k(int r1, int r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            r0.H(r1, r2)
            return
    }

    public final void l(int r1, long r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            r0.T(r1, r2)
            return
    }

    public final void m(int r4, java.util.List<java.lang.Long> r5, boolean r6) throws java.io.IOException {
            r3 = this;
            r0 = 0
            com.google.protobuf.k r3 = r3.f55908a
            if (r6 == 0) goto L3c
            r6 = 2
            r3.Q(r4, r6)
            r4 = r0
            r6 = r4
        Lb:
            int r1 = r5.size()
            if (r4 >= r1) goto L23
            java.lang.Object r1 = r5.get(r4)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            int r1 = com.google.protobuf.AbstractC4896k.u(r1)
            int r6 = r6 + r1
            int r4 = r4 + 1
            goto Lb
        L23:
            r3.S(r6)
        L26:
            int r4 = r5.size()
            if (r0 >= r4) goto L52
            java.lang.Object r4 = r5.get(r0)
            java.lang.Long r4 = (java.lang.Long) r4
            long r1 = r4.longValue()
            r3.U(r1)
            int r0 = r0 + 1
            goto L26
        L3c:
            int r6 = r5.size()
            if (r0 >= r6) goto L52
            java.lang.Object r6 = r5.get(r0)
            java.lang.Long r6 = (java.lang.Long) r6
            long r1 = r6.longValue()
            r3.T(r4, r1)
            int r0 = r0 + 1
            goto L3c
        L52:
            return
    }

    public final void n(int r1, java.lang.Object r2, com.google.protobuf.A0 r3) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            com.google.protobuf.g0 r2 = (com.google.protobuf.InterfaceC4889g0) r2
            r0.K(r1, r2, r3)
            return
    }

    public final void o(int r2, java.lang.Object r3) throws java.io.IOException {
            r1 = this;
            boolean r0 = r3 instanceof com.google.protobuf.AbstractC4890h
            com.google.protobuf.k r1 = r1.f55908a
            if (r0 == 0) goto Lc
            com.google.protobuf.h r3 = (com.google.protobuf.AbstractC4890h) r3
            r1.N(r2, r3)
            return
        Lc:
            com.google.protobuf.g0 r3 = (com.google.protobuf.InterfaceC4889g0) r3
            r1.M(r2, r3)
            return
    }

    public final void p(int r1, int r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            r0.C(r1, r2)
            return
    }

    public final void q(int r1, long r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            r0.E(r1, r2)
            return
    }

    public final void r(int r2, int r3) throws java.io.IOException {
            r1 = this;
            int r0 = r3 << 1
            int r3 = r3 >> 31
            r3 = r3 ^ r0
            com.google.protobuf.k r1 = r1.f55908a
            r1.R(r2, r3)
            return
    }

    public final void s(int r4, long r5) throws java.io.IOException {
            r3 = this;
            r0 = 1
            long r0 = r5 << r0
            r2 = 63
            long r5 = r5 >> r2
            long r5 = r5 ^ r0
            com.google.protobuf.k r3 = r3.f55908a
            r3.T(r4, r5)
            return
    }

    public final void t(int r1, int r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            r0.R(r1, r2)
            return
    }

    public final void u(int r1, long r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.k r0 = r0.f55908a
            r0.T(r1, r2)
            return
    }
}
