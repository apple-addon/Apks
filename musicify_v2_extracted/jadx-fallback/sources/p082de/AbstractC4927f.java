package p082de;

/* JADX INFO: renamed from: de.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4927f implements com.airbnb.epoxy.InterfaceC3230g, ek.c, ek.a, ek.d, ek.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56795a;

    public /* synthetic */ AbstractC4927f(int r1) {
            r0 = this;
            r0.f56795a = r1
            r0.<init>()
            return
    }

    public AbstractC4927f(p1.G0.a r1) {
            r0 = this;
            r1 = 23
            r0.f56795a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ AbstractC4927f(boolean r1, int r2) {
            r0 = this;
            r0.f56795a = r2
            r0.<init>()
            return
    }

    public static java.lang.String I0(java.lang.Object r1, java.lang.String r2) {
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.lang.String r2 = " value: "
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    @Override // ek.c
    public abstract byte A0();

    @Override // ek.c
    public abstract int B();

    @Override // ek.a
    public byte B0(fk.e0 r1, int r2) {
            r0 = this;
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r2)
            byte r0 = r0.A0()
            return r0
    }

    @Override // ek.a
    public int C(p088dk.e r1, int r2) {
            r0 = this;
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r2)
            int r0 = r0.B()
            return r0
    }

    @Override // ek.a
    public long C0(p088dk.e r1, int r2) {
            r0 = this;
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r2)
            long r0 = r0.I()
            return r0
    }

    @Override // ek.b
    public void D(p088dk.e r2, int r3, float r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.M0(r2, r3)
            r1.k0(r4)
            return
    }

    @Override // ek.d
    public void D0(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.N0(r2)
            return
    }

    public abstract void E0(Ei.InterfaceC1069b r1);

    public abstract java.lang.Object F0();

    @Override // ek.d
    public void G(p088dk.e r2, int r3) {
            r1 = this;
            java.lang.String r0 = "enumDescriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r1.N0(r2)
            return
    }

    public abstract void G0(Ei.InterfaceC1069b r1, Ei.InterfaceC1069b r2);

    @Override // ek.d
    public ek.d H(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            return r1
    }

    public abstract boolean H0(p271n1.c r1);

    @Override // ek.c
    public abstract long I();

    public p509z3.z J0(p176i4.a r3) {
            r2 = this;
            java.nio.ByteBuffer r0 = r3.f6068d
            r0.getClass()
            int r1 = r0.position()
            if (r1 != 0) goto L19
            boolean r1 = r0.hasArray()
            if (r1 == 0) goto L19
            int r1 = r0.arrayOffset()
            if (r1 != 0) goto L19
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            F3.m.n(r1)
            z3.z r2 = r2.K0(r3, r0)
            return r2
    }

    @Override // ek.a
    public boolean K(p088dk.e r1, int r2) {
            r0 = this;
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r2)
            boolean r0 = r0.d0()
            return r0
    }

    public abstract p509z3.z K0(p176i4.a r1, java.nio.ByteBuffer r2);

    @Override // ek.b
    public void L(fk.e0 r2, int r3, short r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.M0(r2, r3)
            r1.f0(r4)
            return
    }

    public void L0() {
            r3 = this;
            bk.i r0 = new bk.i
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Class r3 = r3.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r3 = r2.b(r3)
            r1.append(r3)
            java.lang.String r3 = " can't retrieve untyped values"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    @Override // ek.a
    public java.lang.String M(p088dk.e r1, int r2) {
            r0 = this;
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r0 = r0.p0()
            return r0
    }

    public void M0(p088dk.e r1, int r2) {
            r0 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // ek.b
    public void N(p088dk.e r2, int r3, double r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.M0(r2, r3)
            r1.r(r4)
            return
    }

    public void N0(java.lang.Object r4) {
            r3 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r4, r0)
            bk.i r0 = new bk.i
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Non-serializable "
            r1.<init>(r2)
            java.lang.Class r4 = r4.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r4 = r2.b(r4)
            r1.append(r4)
            java.lang.String r4 = " is not supported by "
            r1.append(r4)
            java.lang.Class r3 = r3.getClass()
            vi.d r3 = r2.b(r3)
            r1.append(r3)
            java.lang.String r3 = " encoder"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    @Override // ek.c
    public int O(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "enumDescriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.L0()
            r1 = 0
            throw r1
    }

    public abstract java.lang.Object O0(p271n1.h r1);

    public abstract java.lang.annotation.Annotation P0(java.lang.Class r1);

    @Override // ek.a
    public double Q(p088dk.e r1, int r2) {
            r0 = this;
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r2)
            double r0 = r0.X()
            return r0
    }

    public abstract p044bk.c Q0(p445vi.d r1, java.util.List r2);

    @Override // ek.a
    public ek.c R(fk.e0 r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r2 = r2.g(r3)
            ek.c r1 = r1.s0(r2)
            return r1
    }

    public abstract p044bk.b R0(java.lang.String r1, p445vi.d r2);

    @Override // ek.b
    public void S(p088dk.e r2, int r3, long r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.M0(r2, r3)
            r1.T(r4)
            return
    }

    public abstract p044bk.j S0(p445vi.d r1, java.lang.Object r2);

    @Override // ek.d
    public void T(long r1) {
            r0 = this;
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.N0(r1)
            return
    }

    public abstract java.lang.Class T0();

    @Override // ek.c
    public abstract short U();

    public abstract p303od.g U0();

    @Override // ek.c
    public float V() {
            r0 = this;
            r0.L0()
            r0 = 0
            throw r0
    }

    public abstract p303od.g V0();

    public abstract float W0(java.lang.Object r1);

    @Override // ek.c
    public double X() {
            r0 = this;
            r0.L0()
            r0 = 0
            throw r0
    }

    public abstract boolean X0(com.airbnb.epoxy.AbstractC3245w r1);

    @Override // ek.b
    public void Y(int r2, int r3, p088dk.e r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.M0(r4, r2)
            r1.x0(r3)
            return
    }

    public boolean Y0() {
            r0 = this;
            od.g r0 = r0.U0()
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // ek.b
    public void Z(p088dk.e r2, int r3, p044bk.j r4, java.lang.Object r5) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.M0(r2, r3)
            r1.x(r4, r5)
            return
    }

    public abstract void Z0(int r1, int r2, android.view.View r3, com.airbnb.epoxy.AbstractC3245w r4);

    public abstract int a1();

    @Override // ek.d
    public void b0() {
            r1 = this;
            bk.i r1 = new bk.i
            java.lang.String r0 = "'null' is not supported by default"
            r1.<init>(r0)
            throw r1
    }

    public abstract p082de.AbstractC4927f b1(java.lang.String r1, p308oi.l r2);

    @Override // ek.a, ek.b
    public void c(p088dk.e r1) {
            r0 = this;
            int r0 = r0.f56795a
            switch(r0) {
                case 15: goto Lb;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r0)
            return
        Lb:
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void c1(Ei.InterfaceC1069b r1, java.util.Collection r2) {
            r0 = this;
            java.lang.String r0 = "member"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.C0(r2)
            return
    }

    @Override // ek.c
    public boolean d0() {
            r0 = this;
            r0.L0()
            r0 = 0
            throw r0
    }

    @Override // ek.c
    public ek.a e(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            return r1
    }

    @Override // ek.d
    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public ek.b mo562e(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            return r1
    }

    @Override // ek.c
    public char e0() {
            r0 = this;
            r0.L0()
            r0 = 0
            throw r0
    }

    public abstract void e1(java.lang.Object r1, float r2);

    @Override // ek.d
    public void f0(short r1) {
            r0 = this;
            java.lang.Short r1 = java.lang.Short.valueOf(r1)
            r0.N0(r1)
            return
    }

    public abstract java.lang.String f1();

    @Override // ek.a
    public short g0(fk.e0 r1, int r2) {
            r0 = this;
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r2)
            short r0 = r0.U()
            return r0
    }

    public boolean g1(zk.b[] r5) {
            r4 = this;
            java.lang.String r0 = "subscribers is null"
            java.util.Objects.requireNonNull(r5, r0)
            int r4 = r4.a1()
            int r0 = r5.length
            if (r0 == r4) goto L2f
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "parallelism = "
            java.lang.String r2 = ", subscribers = "
            java.lang.StringBuilder r4 = J3.C1334e.c(r4, r1, r2)
            int r1 = r5.length
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            int r4 = r5.length
            r1 = 0
            r2 = r1
        L24:
            if (r2 >= r4) goto L2e
            r3 = r5[r2]
            Qh.d.a(r0, r3)
            int r2 = r2 + 1
            goto L24
        L2e:
            return r1
        L2f:
            r4 = 1
            return r4
    }

    public abstract java.lang.String getName();

    @Override // ek.d
    public void h0(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.N0(r1)
            return
    }

    @Override // ek.a
    public java.lang.Object i0(p088dk.e r1, int r2, p044bk.b r3, java.lang.Object r4) {
            r0 = this;
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r1 = "deserializer"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.Object r0 = r0.a0(r3)
            return r0
    }

    @Override // ek.b
    public void j0(fk.e0 r2, int r3, char r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.M0(r2, r3)
            r1.l0(r4)
            return
    }

    @Override // ek.d
    public void k0(float r1) {
            r0 = this;
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.N0(r1)
            return
    }

    @Override // ek.d
    public void l0(char r1) {
            r0 = this;
            java.lang.Character r1 = java.lang.Character.valueOf(r1)
            r0.N0(r1)
            return
    }

    @Override // ek.b
    public ek.d o0(fk.e0 r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.M0(r2, r3)
            dk.e r2 = r2.g(r3)
            ek.d r1 = r1.H(r2)
            return r1
    }

    @Override // ek.a
    public char p(fk.e0 r1, int r2) {
            r0 = this;
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r2)
            char r0 = r0.e0()
            return r0
    }

    @Override // ek.c
    public java.lang.String p0() {
            r0 = this;
            r0.L0()
            r0 = 0
            throw r0
    }

    @Override // ek.d
    public void r(double r1) {
            r0 = this;
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r0.N0(r1)
            return
    }

    @Override // ek.a
    public float r0(p088dk.e r1, int r2) {
            r0 = this;
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r2)
            float r0 = r0.V()
            return r0
    }

    @Override // ek.c
    public ek.c s0(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            return r1
    }

    @Override // ek.c
    public boolean t0() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // ek.b
    public void v(p088dk.e r2, int r3, p044bk.j r4, java.lang.Object r5) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.M0(r2, r3)
            r1.P(r4, r5)
            return
    }

    @Override // ek.d
    public void w(byte r1) {
            r0 = this;
            java.lang.Byte r1 = java.lang.Byte.valueOf(r1)
            r0.N0(r1)
            return
    }

    @Override // ek.b
    public void w0(p088dk.e r2, int r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.M0(r2, r3)
            r1.D0(r4)
            return
    }

    @Override // ek.d
    public void x0(int r1) {
            r0 = this;
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.N0(r1)
            return
    }

    @Override // ek.b
    public void y(p088dk.e r2, int r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.M0(r2, r3)
            r1.h0(r4)
            return
    }

    @Override // ek.b
    public void y0(fk.e0 r2, int r3, byte r4) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.M0(r2, r3)
            r1.w(r4)
            return
    }

    @Override // ek.a
    public java.lang.Object z0(p088dk.e r1, int r2, p044bk.b r3, java.lang.Object r4) {
            r0 = this;
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r1 = "deserializer"
            kotlin.jvm.internal.l.g(r3, r1)
            dk.e r1 = r3.getDescriptor()
            boolean r1 = r1.b()
            if (r1 != 0) goto L1d
            boolean r1 = r0.t0()
            if (r1 == 0) goto L1b
            goto L1d
        L1b:
            r0 = 0
            return r0
        L1d:
            java.lang.Object r0 = r0.a0(r3)
            return r0
    }
}
