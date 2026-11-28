package Ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q0 implements ek.c, ek.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.io.Serializable f3470c;

    public q0() {
            r1 = this;
            r0 = 1
            r1.f3468a = r0
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f3470c = r0
            return
    }

    public q0(java.lang.String r2, boolean r3) {
            r1 = this;
            r0 = 0
            r1.f3468a = r0
            r1.<init>()
            r1.f3470c = r2
            r1.f3469b = r3
            return
    }

    @Override // ek.c
    public byte A0() {
            r1 = this;
            java.lang.Object r0 = r1.v()
            byte r1 = r1.f(r0)
            return r1
    }

    @Override // ek.c
    public int B() {
            r1 = this;
            java.lang.Object r0 = r1.v()
            int r1 = r1.m(r0)
            return r1
    }

    @Override // ek.a
    public byte B0(fk.e0 r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.t(r2, r3)
            byte r1 = r1.f(r2)
            return r1
    }

    @Override // ek.a
    public int C(p088dk.e r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.t(r2, r3)
            int r1 = r1.m(r2)
            return r1
    }

    @Override // ek.a
    public long C0(p088dk.e r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.t(r2, r3)
            long r1 = r1.n(r2)
            return r1
    }

    @Override // ek.c
    public long I() {
            r2 = this;
            java.lang.Object r0 = r2.v()
            long r0 = r2.n(r0)
            return r0
    }

    @Override // ek.a
    public boolean K(p088dk.e r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.t(r2, r3)
            boolean r1 = r1.d(r2)
            return r1
    }

    @Override // ek.a
    public java.lang.String M(p088dk.e r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.t(r2, r3)
            java.lang.String r1 = r1.q(r2)
            return r1
    }

    @Override // ek.c
    public int O(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "enumDescriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r1.v()
            int r1 = r1.j(r0, r2)
            return r1
    }

    @Override // ek.a
    public double Q(p088dk.e r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.t(r2, r3)
            double r1 = r1.i(r2)
            return r1
    }

    @Override // ek.a
    public ek.c R(fk.e0 r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = r1.t(r2, r3)
            dk.e r2 = r2.g(r3)
            ek.c r1 = r1.l(r0, r2)
            return r1
    }

    @Override // ek.c
    public short U() {
            r1 = this;
            java.lang.Object r0 = r1.v()
            short r1 = r1.o(r0)
            return r1
    }

    @Override // ek.c
    public float V() {
            r1 = this;
            java.lang.Object r0 = r1.v()
            float r1 = r1.k(r0)
            return r1
    }

    @Override // ek.c
    public double X() {
            r2 = this;
            java.lang.Object r0 = r2.v()
            double r0 = r2.i(r0)
            return r0
    }

    public java.lang.Integer b(Ei.q0 r2) {
            r1 = this;
            java.lang.String r0 = "visibility"
            kotlin.jvm.internal.l.g(r2, r0)
            ci.c r0 = Ei.p0.f3442a
            if (r1 != r2) goto Lf
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        Lf:
            ci.c r0 = Ei.p0.f3442a
            java.lang.Object r1 = r0.get(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r2 = r0.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r1 == 0) goto L36
            if (r2 == 0) goto L36
            boolean r0 = r1.equals(r2)
            if (r0 == 0) goto L28
            goto L36
        L28:
            int r1 = r1.intValue()
            int r2 = r2.intValue()
            int r1 = r1 - r2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L36:
            r1 = 0
            return r1
    }

    public abstract boolean d(java.lang.Object r1);

    @Override // ek.c
    public boolean d0() {
            r1 = this;
            java.lang.Object r0 = r1.v()
            boolean r1 = r1.d(r0)
            return r1
    }

    @Override // ek.c
    public char e0() {
            r1 = this;
            java.lang.Object r0 = r1.v()
            char r1 = r1.h(r0)
            return r1
    }

    public abstract byte f(java.lang.Object r1);

    @Override // ek.a
    public short g0(fk.e0 r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.t(r2, r3)
            short r1 = r1.o(r2)
            return r1
    }

    public abstract char h(java.lang.Object r1);

    public abstract double i(java.lang.Object r1);

    @Override // ek.a
    public java.lang.Object i0(p088dk.e r1, int r2, p044bk.b r3, java.lang.Object r4) {
            r0 = this;
            java.lang.String r4 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "deserializer"
            kotlin.jvm.internal.l.g(r3, r4)
            java.lang.String r1 = r0.t(r1, r2)
            java.io.Serializable r2 = r0.f3470c
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r1)
            java.lang.String r1 = "deserializer"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.Object r1 = r0.a0(r3)
            boolean r2 = r0.f3469b
            if (r2 != 0) goto L25
            r0.v()
        L25:
            r2 = 0
            r0.f3469b = r2
            return r1
    }

    public abstract int j(java.lang.Object r1, p088dk.e r2);

    public abstract float k(java.lang.Object r1);

    public abstract ek.c l(java.lang.Object r1, p088dk.e r2);

    public abstract int m(java.lang.Object r1);

    public abstract long n(java.lang.Object r1);

    public abstract short o(java.lang.Object r1);

    @Override // ek.a
    public char p(fk.e0 r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.t(r2, r3)
            char r1 = r1.h(r2)
            return r1
    }

    @Override // ek.c
    public java.lang.String p0() {
            r1 = this;
            java.lang.Object r0 = r1.v()
            java.lang.String r1 = r1.q(r0)
            return r1
    }

    public abstract java.lang.String q(java.lang.Object r1);

    public java.lang.String r(p088dk.e r1, int r2) {
            r0 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = r1.e(r2)
            return r0
    }

    @Override // ek.a
    public float r0(p088dk.e r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.t(r2, r3)
            float r1 = r1.k(r2)
            return r1
    }

    public java.lang.String s() {
            r0 = this;
            java.io.Serializable r0 = r0.f3470c
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // ek.c
    public ek.c s0(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r1.v()
            ek.c r1 = r1.l(r0, r2)
            return r1
    }

    public java.lang.String t(p088dk.e r2, int r3) {
            r1 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r1.r(r2, r3)
            java.lang.String r3 = "nestedName"
            kotlin.jvm.internal.l.g(r2, r3)
            java.io.Serializable r1 = r1.f3470c
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r1 = p042bi.v.m0(r1)
            java.lang.String r1 = (java.lang.String) r1
            return r2
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.f3468a
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r1 = super.toString()
            return r1
        La:
            java.lang.String r1 = r1.s()
            return r1
    }

    public Ei.q0 u() {
            r0 = this;
            return r0
    }

    public java.lang.Object v() {
            r2 = this;
            java.io.Serializable r0 = r2.f3470c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = p042bi.o.s(r0)
            java.lang.Object r0 = r0.remove(r1)
            r1 = 1
            r2.f3469b = r1
            return r0
    }

    public java.lang.String w() {
            r6 = this;
            java.io.Serializable r6 = r6.f3470c
            r0 = r6
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r6 = r0.isEmpty()
            if (r6 == 0) goto Le
            java.lang.String r6 = "$"
            return r6
        Le:
            r3 = 0
            r4 = 0
            java.lang.String r1 = "."
            java.lang.String r2 = "$."
            r5 = 60
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r6
    }

    @Override // ek.a
    public java.lang.Object z0(p088dk.e r1, int r2, p044bk.b r3, java.lang.Object r4) {
            r0 = this;
            java.lang.String r4 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "deserializer"
            kotlin.jvm.internal.l.g(r3, r4)
            java.lang.String r1 = r0.t(r1, r2)
            java.io.Serializable r2 = r0.f3470c
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r1)
            dk.e r1 = r3.getDescriptor()
            boolean r1 = r1.b()
            if (r1 != 0) goto L28
            boolean r1 = r0.t0()
            if (r1 == 0) goto L26
            goto L28
        L26:
            r1 = 0
            goto L2c
        L28:
            java.lang.Object r1 = r0.a0(r3)
        L2c:
            boolean r2 = r0.f3469b
            if (r2 != 0) goto L33
            r0.v()
        L33:
            r2 = 0
            r0.f3469b = r2
            return r1
    }
}
