package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class Q0 implements ek.d, ek.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f6668a;

    public Q0(int r2) {
            r1 = this;
            switch(r2) {
                case 1: goto L2b;
                case 2: goto L1e;
                case 3: goto L13;
                case 4: goto Lf;
                default: goto L3;
            }
        L3:
            r1.<init>()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            z0.C0 r2 = C4.f.h(r2)
            r1.f6668a = r2
            return
        Lf:
            r1.<init>()
            return
        L13:
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f6668a = r2
            return
        L1e:
            r1.<init>()
            F.B r2 = F.C1104l.f3644a
            F.B r2 = new F.B
            r2.<init>()
            r1.f6668a = r2
            return
        L2b:
            r1.<init>()
            char[] r2 = p103ed.l.f57242a
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r0 = 20
            r2.<init>(r0)
            r1.f6668a = r2
            return
    }

    public void A(Lc.i r3) {
            r2 = this;
            java.lang.Object r2 = r2.f6668a
            java.util.ArrayDeque r2 = (java.util.ArrayDeque) r2
            int r0 = r2.size()
            r1 = 20
            if (r0 >= r1) goto Lf
            r2.offer(r3)
        Lf:
            return
    }

    public java.lang.Object B() {
            r1 = this;
            java.lang.Object r1 = r1.f6668a
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L13
            int r0 = p042bi.o.s(r1)
            java.lang.Object r1 = r1.remove(r0)
            return r1
        L13:
            bk.i r1 = new bk.i
            java.lang.String r0 = "No tag in stack for requested element"
            r1.<init>(r0)
            throw r1
    }

    @Override // ek.b
    public void D(p088dk.e r2, int r3, float r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.z(r2, r3)
            r1.k(r2, r4)
            return
    }

    @Override // ek.d
    public void D0(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r1.B()
            r1.p(r0, r2)
            return
    }

    @Override // ek.d
    public void G(p088dk.e r2, int r3) {
            r1 = this;
            java.lang.String r0 = "enumDescriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r1.B()
            r1.j(r0, r2, r3)
            return
    }

    @Override // ek.d
    public ek.d H(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r1.B()
            ek.d r1 = r1.l(r0, r2)
            return r1
    }

    @Override // ek.b
    public void L(fk.e0 r2, int r3, short r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.z(r2, r3)
            r1.o(r2, r4)
            return
    }

    @Override // ek.b
    public void N(p088dk.e r2, int r3, double r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.z(r2, r3)
            r1.i(r2, r4)
            return
    }

    @Override // ek.b
    public void S(p088dk.e r2, int r3, long r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.z(r2, r3)
            r1.n(r4, r2)
            return
    }

    @Override // ek.d
    public void T(long r2) {
            r1 = this;
            java.lang.Object r0 = r1.B()
            r1.n(r2, r0)
            return
    }

    @Override // ek.b
    public void Y(int r2, int r3, p088dk.e r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r2 = r1.z(r4, r2)
            r1.m(r3, r2)
            return
    }

    @Override // ek.b
    public void Z(p088dk.e r2, int r3, p044bk.j r4, java.lang.Object r5) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r2 = r1.z(r2, r3)
            java.lang.Object r3 = r1.f6668a
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            r3.add(r2)
            r1.x(r4, r5)
            return
    }

    public abstract java.lang.String b(p088dk.e r1, int r2);

    @Override // ek.b
    public void c(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r1.f6668a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L12
            r1.B()
        L12:
            r1.q(r2)
            return
    }

    public abstract void d(java.lang.Object r1, boolean r2);

    public abstract void f(byte r1, java.lang.Object r2);

    @Override // ek.d
    public void f0(short r2) {
            r1 = this;
            java.lang.Object r0 = r1.B()
            r1.o(r0, r2)
            return
    }

    public abstract void h(java.lang.Object r1, char r2);

    @Override // ek.d
    public void h0(boolean r2) {
            r1 = this;
            java.lang.Object r0 = r1.B()
            r1.d(r0, r2)
            return
    }

    public abstract void i(java.lang.Object r1, double r2);

    public abstract void j(java.lang.Object r1, p088dk.e r2, int r3);

    @Override // ek.b
    public void j0(fk.e0 r2, int r3, char r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.z(r2, r3)
            r1.h(r2, r4)
            return
    }

    public abstract void k(java.lang.Object r1, float r2);

    @Override // ek.d
    public void k0(float r2) {
            r1 = this;
            java.lang.Object r0 = r1.B()
            r1.k(r0, r2)
            return
    }

    public abstract ek.d l(java.lang.Object r1, p088dk.e r2);

    @Override // ek.d
    public void l0(char r2) {
            r1 = this;
            java.lang.Object r0 = r1.B()
            r1.h(r0, r2)
            return
    }

    public abstract void m(int r1, java.lang.Object r2);

    public abstract void n(long r1, java.lang.Object r3);

    public abstract void o(java.lang.Object r1, short r2);

    @Override // ek.b
    public ek.d o0(fk.e0 r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = r1.z(r2, r3)
            dk.e r2 = r2.g(r3)
            ek.d r1 = r1.l(r0, r2)
            return r1
    }

    public abstract void p(java.lang.Object r1, java.lang.String r2);

    public abstract void q(p088dk.e r1);

    @Override // ek.d
    public void r(double r2) {
            r1 = this;
            java.lang.Object r0 = r1.B()
            r1.i(r0, r2)
            return
    }

    public abstract W.Y s(int r1, int r2, long r3, int r5);

    public java.util.List u(W.X r5, int r6, long r7) {
            r4 = this;
            java.lang.Object r4 = r4.f6668a
            F.B r4 = (F.B) r4
            java.lang.Object r0 = r4.b(r6)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Ld
            return r0
        Ld:
            java.util.List r5 = r5.b(r6)
            int r0 = r5.size()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        L1b:
            if (r2 >= r0) goto L2d
            java.lang.Object r3 = r5.get(r2)
            m1.Z r3 = (p252m1.Z) r3
            m1.y0 r3 = r3.z(r7)
            r1.add(r3)
            int r2 = r2 + 1
            goto L1b
        L2d:
            r4.i(r6, r1)
            return r1
    }

    @Override // ek.b
    public void v(p088dk.e r2, int r3, p044bk.j r4, java.lang.Object r5) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r2 = r1.z(r2, r3)
            java.lang.Object r3 = r1.f6668a
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            r3.add(r2)
            r1.P(r4, r5)
            return
    }

    @Override // ek.d
    public void w(byte r2) {
            r1 = this;
            java.lang.Object r0 = r1.B()
            r1.f(r2, r0)
            return
    }

    @Override // ek.b
    public void w0(p088dk.e r2, int r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r2 = r1.z(r2, r3)
            r1.p(r2, r4)
            return
    }

    @Override // ek.d
    public void x0(int r2) {
            r1 = this;
            java.lang.Object r0 = r1.B()
            r1.m(r2, r0)
            return
    }

    @Override // ek.b
    public void y(p088dk.e r2, int r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.z(r2, r3)
            r1.d(r2, r4)
            return
    }

    @Override // ek.b
    public void y0(fk.e0 r2, int r3, byte r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.z(r2, r3)
            r1.f(r4, r2)
            return
    }

    public java.lang.String z(p088dk.e r2, int r3) {
            r1 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.b(r2, r3)
            java.lang.String r3 = "nestedName"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.Object r1 = r1.f6668a
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r1 = p042bi.v.m0(r1)
            java.lang.String r1 = (java.lang.String) r1
            return r2
    }
}
