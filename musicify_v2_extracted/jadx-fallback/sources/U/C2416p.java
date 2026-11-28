package U;

/* JADX INFO: renamed from: U.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2416p implements U.InterfaceC2413m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U.L f21677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U.C2411k f21678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U.C2405e f21679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W.z0 f21680d;

    public C2416p(U.L r1, U.C2411k r2, U.C2405e r3, W.z0 r4) {
            r0 = this;
            r0.<init>()
            r0.f21677a = r1
            r0.f21678b = r2
            r0.f21679c = r3
            r0.f21680d = r4
            return
    }

    @Override // U.InterfaceC2413m
    public final W.N a() {
            r0 = this;
            W.z0 r0 = r0.f21680d
            return r0
    }

    @Override // W.L
    public final int b(java.lang.Object r1) {
            r0 = this;
            W.z0 r0 = r0.f21680d
            int r0 = r0.b(r1)
            return r0
    }

    @Override // U.InterfaceC2413m
    public final F.A c() {
            r0 = this;
            U.k r0 = r0.f21678b
            F.A r0 = r0.f21670b
            if (r0 == 0) goto L7
            return r0
        L7:
            F.A r0 = F.C1102j.f3638a
            return r0
    }

    @Override // W.L
    public final java.lang.Object d(int r2) {
            r1 = this;
            U.k r1 = r1.f21678b
            W.y0 r1 = r1.i()
            W.g r1 = r1.b(r2)
            int r0 = r1.f24503a
            int r2 = r2 - r0
            W.r$a r1 = r1.f24505c
            oi.l r1 = r1.getType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r1 = r1.invoke(r2)
            return r1
    }

    @Override // U.InterfaceC2413m
    public final U.C2405e e() {
            r0 = this;
            U.e r0 = r0.f21679c
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof U.C2416p
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            U.p r2 = (U.C2416p) r2
            U.k r2 = r2.f21678b
            U.k r1 = r1.f21678b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    @Override // W.L
    public final java.lang.Object f(int r2) {
            r1 = this;
            W.z0 r0 = r1.f21680d
            java.lang.Object r0 = r0.a(r2)
            if (r0 != 0) goto Lf
            U.k r1 = r1.f21678b
            java.lang.Object r1 = r1.j(r2)
            return r1
        Lf:
            return r0
    }

    @Override // W.L
    public final int getItemCount() {
            r0 = this;
            U.k r0 = r0.f21678b
            W.y0 r0 = r0.i()
            int r0 = r0.f24646b
            return r0
    }

    @Override // W.L
    public final void h(int r8, java.lang.Object r9, p506z0.InterfaceC6988n r10, int r11) {
            r7 = this;
            r0 = -462424778(0xffffffffe46ff536, float:-1.7705765E22)
            z0.q r5 = r10.i(r0)
            boolean r10 = r5.e(r8)
            if (r10 == 0) goto Lf
            r10 = 4
            goto L10
        Lf:
            r10 = 2
        L10:
            r10 = r10 | r11
            boolean r0 = r5.C(r9)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r10 = r10 | r0
            boolean r0 = r5.O(r7)
            if (r0 == 0) goto L26
            r0 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r0 = 128(0x80, float:1.8E-43)
        L28:
            r10 = r10 | r0
            r0 = r10 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            r2 = 1
            if (r0 == r1) goto L32
            r0 = r2
            goto L33
        L32:
            r0 = 0
        L33:
            r1 = r10 & 1
            boolean r0 = r5.s(r1, r0)
            if (r0 == 0) goto L5e
            U.L r0 = r7.f21677a
            W.e0 r3 = r0.f21619r
            U.n r0 = new U.n
            r1 = 0
            r0.<init>(r8, r1, r7)
            r1 = -824725566(0xffffffffced7afc2, float:-1.80931E9)
            H0.h r4 = H0.i.c(r1, r2, r0, r5)
            int r0 = r10 >> 3
            r0 = r0 & 14
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            int r10 = r10 << 3
            r10 = r10 & 112(0x70, float:1.57E-43)
            r6 = r0 | r10
            r2 = r8
            r1 = r9
            E0.x.g(r1, r2, r3, r4, r5, r6)
            goto L63
        L5e:
            r2 = r8
            r1 = r9
            r5.I()
        L63:
            z0.S0 r8 = r5.a0()
            if (r8 == 0) goto L70
            U.o r9 = new U.o
            r9.<init>(r7, r2, r1, r11)
            r8.f85921d = r9
        L70:
            return
    }

    public final int hashCode() {
            r0 = this;
            U.k r0 = r0.f21678b
            int r0 = r0.hashCode()
            return r0
    }
}
