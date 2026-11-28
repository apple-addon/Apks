package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements V.InterfaceC2524o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V.Z f23155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V.C2522m f23156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W.z0 f23157c;

    public r(V.Z r1, V.C2522m r2, W.z0 r3) {
            r0 = this;
            r0.<init>()
            r0.f23155a = r1
            r0.f23156b = r2
            r0.f23157c = r3
            return
    }

    @Override // V.InterfaceC2524o
    public final W.N a() {
            r0 = this;
            W.z0 r0 = r0.f23157c
            return r0
    }

    @Override // W.L
    public final int b(java.lang.Object r1) {
            r0 = this;
            W.z0 r0 = r0.f23157c
            int r0 = r0.b(r1)
            return r0
    }

    @Override // V.InterfaceC2524o
    public final F.A c() {
            r0 = this;
            V.m r0 = r0.f23156b
            r0.getClass()
            F.A r0 = F.C1102j.f3638a
            return r0
    }

    @Override // W.L
    public final java.lang.Object d(int r2) {
            r1 = this;
            V.m r1 = r1.f23156b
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

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof V.r
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            V.r r2 = (V.r) r2
            V.m r2 = r2.f23156b
            V.m r1 = r1.f23156b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    @Override // W.L
    public final java.lang.Object f(int r2) {
            r1 = this;
            W.z0 r0 = r1.f23157c
            java.lang.Object r0 = r0.a(r2)
            if (r0 != 0) goto Lf
            V.m r1 = r1.f23156b
            java.lang.Object r1 = r1.j(r2)
            return r1
        Lf:
            return r0
    }

    @Override // V.InterfaceC2524o
    public final V.S g() {
            r0 = this;
            V.m r0 = r0.f23156b
            V.S r0 = r0.f23145a
            return r0
    }

    @Override // W.L
    public final int getItemCount() {
            r0 = this;
            V.m r0 = r0.f23156b
            W.y0 r0 = r0.i()
            int r0 = r0.f24646b
            return r0
    }

    @Override // W.L
    public final void h(int r10, java.lang.Object r11, p506z0.InterfaceC6988n r12, int r13) {
            r9 = this;
            r0 = 1493551140(0x5905c824, float:2.3535143E15)
            z0.q r6 = r12.i(r0)
            boolean r0 = r6.e(r10)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r13
            boolean r4 = r6.C(r11)
            if (r4 == 0) goto L1a
            r4 = 32
            goto L1c
        L1a:
            r4 = 16
        L1c:
            r0 = r0 | r4
            boolean r4 = r6.O(r9)
            if (r4 == 0) goto L26
            r4 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r4 = 128(0x80, float:1.8E-43)
        L28:
            r0 = r0 | r4
            r4 = r0 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            r7 = 1
            if (r4 == r5) goto L32
            r4 = r7
            goto L33
        L32:
            r4 = 0
        L33:
            r5 = r0 & 1
            boolean r4 = r6.s(r5, r4)
            if (r4 == 0) goto L5d
            V.Z r4 = r9.f23155a
            W.e0 r4 = r4.f23095q
            V.p r5 = new V.p
            r8 = 0
            r5.<init>(r10, r8, r9)
            r8 = 726189336(0x2b48c518, float:7.1327796E-13)
            H0.h r5 = H0.i.c(r8, r7, r5, r6)
            int r7 = r0 >> 3
            r7 = r7 & 14
            r7 = r7 | 3072(0xc00, float:4.305E-42)
            int r0 = r0 << 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r7 = r7 | r0
            r3 = r10
            r2 = r11
            E0.x.g(r2, r3, r4, r5, r6, r7)
            goto L60
        L5d:
            r6.I()
        L60:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L72
            V.q r0 = new V.q
            r5 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L72:
            return
    }

    public final int hashCode() {
            r0 = this;
            V.m r0 = r0.f23156b
            int r0 = r0.hashCode()
            return r0
    }
}
