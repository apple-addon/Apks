package C4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Re.Q, Dj.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1884a;

    public /* synthetic */ f(int r1) {
            r0 = this;
            r0.f1884a = r1
            r0.<init>()
            return
    }

    public static final p506z0.InterfaceC7000t0 b(Qj.InterfaceC1832g r3, java.lang.Object r4, p108ei.e r5, p506z0.InterfaceC6988n r6, int r7, int r8) {
            r7 = r8 & 2
            if (r7 == 0) goto L6
            ei.f r5 = p108ei.f.f57341a
        L6:
            boolean r7 = r6.C(r5)
            boolean r8 = r6.C(r3)
            r7 = r7 | r8
            java.lang.Object r8 = r6.A()
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            r1 = 0
            if (r7 != 0) goto L1a
            if (r8 != r0) goto L22
        L1a:
            z0.z1 r8 = new z0.z1
            r8.<init>(r5, r3, r1)
            r6.t(r8)
        L22:
            oi.p r8 = (p308oi.p) r8
            java.lang.Object r7 = r6.A()
            if (r7 != r0) goto L31
            z0.C0 r7 = h(r4)
            r6.t(r7)
        L31:
            z0.t0 r7 = (p506z0.InterfaceC7000t0) r7
            boolean r4 = r6.C(r8)
            java.lang.Object r2 = r6.A()
            if (r4 != 0) goto L3f
            if (r2 != r0) goto L47
        L3f:
            z0.x1 r2 = new z0.x1
            r2.<init>(r8, r7, r1)
            r6.t(r2)
        L47:
            oi.p r2 = (p308oi.p) r2
            p506z0.V.f(r3, r5, r2, r6)
            return r7
    }

    public static final p506z0.InterfaceC7000t0 c(Qj.x0 r6, p506z0.InterfaceC6988n r7) {
            ei.f r2 = p108ei.f.f57341a
            java.lang.Object r1 = r6.getValue()
            r4 = 0
            r5 = 0
            r0 = r6
            r3 = r7
            z0.t0 r6 = b(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static final B0.c e() {
            H0.p<B0.c<z0.O>> r0 = p506z0.u1.f86188b
            java.lang.Object r1 = r0.a()
            B0.c r1 = (B0.c) r1
            if (r1 != 0) goto L15
            B0.c r1 = new B0.c
            r2 = 0
            z0.O[] r3 = new p506z0.O[r2]
            r1.<init>(r2, r3)
            r0.b(r1)
        L15:
            return r1
    }

    public static final p506z0.M f(p308oi.a r2) {
            H0.p<H0.j> r0 = p506z0.u1.f86187a
            z0.M r0 = new z0.M
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    public static final p506z0.M g(p308oi.a r1, p506z0.t1 r2) {
            H0.p<H0.j> r0 = p506z0.u1.f86187a
            z0.M r0 = new z0.M
            r0.<init>(r1, r2)
            return r0
    }

    public static p506z0.C0 h(java.lang.Object r2) {
            z0.G1 r0 = p506z0.G1.f85886a
            z0.C0 r1 = new z0.C0
            r1.<init>(r2, r0)
            return r1
    }

    public static final p506z0.InterfaceC7000t0 i(java.lang.Object r4, p308oi.p r5, p506z0.InterfaceC6988n r6) {
            java.lang.Object r0 = r6.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto Lf
            z0.C0 r0 = h(r4)
            r6.t(r0)
        Lf:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            kotlin.Unit r4 = kotlin.Unit.f62964a
            boolean r2 = r6.C(r5)
            java.lang.Object r3 = r6.A()
            if (r2 != 0) goto L1f
            if (r3 != r1) goto L28
        L1f:
            z0.v1 r3 = new z0.v1
            r1 = 0
            r3.<init>(r5, r0, r1)
            r6.t(r3)
        L28:
            oi.p r3 = (p308oi.p) r3
            p506z0.V.g(r4, r3, r6)
            return r0
    }

    public static final p506z0.InterfaceC7000t0 j(java.lang.Object r2, p506z0.InterfaceC6988n r3) {
            java.lang.Object r0 = r3.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto Lf
            z0.C0 r0 = h(r2)
            r3.t(r0)
        Lf:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r0.setValue(r2)
            return r0
    }

    public static C4.g k(C4.g r3, java.lang.String[] r4, java.util.Map r5) {
            r0 = 0
            r1 = 1
            if (r3 != 0) goto L2e
            if (r4 != 0) goto L8
            r3 = 0
            return r3
        L8:
            int r2 = r4.length
            if (r2 != r1) goto L14
            r3 = r4[r0]
            java.lang.Object r3 = r5.get(r3)
            C4.g r3 = (C4.g) r3
            return r3
        L14:
            int r2 = r4.length
            if (r2 <= r1) goto L55
            C4.g r3 = new C4.g
            r3.<init>()
            int r1 = r4.length
        L1d:
            if (r0 >= r1) goto L2d
            r2 = r4[r0]
            java.lang.Object r2 = r5.get(r2)
            C4.g r2 = (C4.g) r2
            r3.a(r2)
            int r0 = r0 + 1
            goto L1d
        L2d:
            return r3
        L2e:
            if (r4 == 0) goto L3f
            int r2 = r4.length
            if (r2 != r1) goto L3f
            r4 = r4[r0]
            java.lang.Object r4 = r5.get(r4)
            C4.g r4 = (C4.g) r4
            r3.a(r4)
            return r3
        L3f:
            if (r4 == 0) goto L55
            int r2 = r4.length
            if (r2 <= r1) goto L55
            int r1 = r4.length
        L45:
            if (r0 >= r1) goto L55
            r2 = r4[r0]
            java.lang.Object r2 = r5.get(r2)
            C4.g r2 = (C4.g) r2
            r3.a(r2)
            int r0 = r0 + 1
            goto L45
        L55:
            return r3
    }

    public static final Qj.m0 l(p308oi.a r2) {
            z0.A1 r0 = new z0.A1
            r1 = 0
            r0.<init>(r2, r1)
            Qj.m0 r2 = new Qj.m0
            r2.<init>(r0)
            return r2
    }

    public static final Sb.B3 m(java.util.List r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            Sb.B3 r0 = new Sb.B3
            r0.<init>(r1)
            return r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f1884a
            switch(r2) {
                case 3: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.N()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.t5 r2 = com.google.android.gms.internal.measurement.C4697t5.f53887b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.w5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4718w5) r2
            boolean r2 = r2.g()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // Dj.a.c
    public java.lang.Iterable d(java.lang.Object r1) {
            r0 = this;
            Ei.b r1 = (Ei.InterfaceC1069b) r1
            if (r1 == 0) goto Ld
            java.util.Collection r0 = r1.k()
            if (r0 == 0) goto Ld
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            return r0
        Ld:
            bi.x r0 = p042bi.x.f36258a
            return r0
    }
}
