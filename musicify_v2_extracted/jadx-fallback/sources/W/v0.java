package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v0 implements L0.n, L0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0.o f24628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L0.l f24629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.L<java.lang.Object> f24630c;

    public v0(L0.n r3, java.util.Map r4, L0.l r5) {
            r2 = this;
            U5.N r0 = new U5.N
            r1 = 1
            r0.<init>(r3, r1)
            z0.E1 r3 = L0.q.f11351a
            L0.o r3 = new L0.o
            r3.<init>(r4, r0)
            r2.<init>()
            r2.f24628a = r3
            r2.f24629b = r5
            F.L r3 = F.Y.a()
            r2.f24630c = r3
            return
    }

    @Override // L0.n
    public final boolean a(java.lang.Object r1) {
            r0 = this;
            L0.o r0 = r0.f24628a
            boolean r0 = r0.a(r1)
            return r0
    }

    @Override // L0.n
    public final L0.n.a b(java.lang.String r1, p308oi.a<? extends java.lang.Object> r2) {
            r0 = this;
            L0.o r0 = r0.f24628a
            L0.n$a r0 = r0.b(r1, r2)
            return r0
    }

    @Override // L0.n
    public final java.util.Map<java.lang.String, java.util.List<java.lang.Object>> c() {
            r14 = this;
            F.L<java.lang.Object> r0 = r14.f24630c
            java.lang.Object[] r1 = r0.f3555b
            long[] r0 = r0.f3554a
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L51
            r3 = 0
            r4 = r3
        Ld:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L4c
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L27:
            if (r9 >= r7) goto L4a
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L46
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            L0.l r11 = r14.f24629b
            F.K<java.lang.Object, L0.n> r12 = r11.f11340b
            java.lang.Object r12 = r12.k(r10)
            if (r12 != 0) goto L46
            java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> r11 = r11.f11339a
            r11.remove(r10)
        L46:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L27
        L4a:
            if (r7 != r8) goto L51
        L4c:
            if (r4 == r2) goto L51
            int r4 = r4 + 1
            goto Ld
        L51:
            L0.o r14 = r14.f24628a
            java.util.Map r14 = r14.c()
            return r14
    }

    @Override // L0.n
    public final java.lang.Object d(java.lang.String r1) {
            r0 = this;
            L0.o r0 = r0.f24628a
            java.lang.Object r0 = r0.d(r1)
            return r0
    }

    @Override // L0.f
    public final void e(java.lang.Object r7, H0.h r8, p506z0.InterfaceC6988n r9, int r10) {
            r6 = this;
            r0 = -858296452(0xffffffffccd76f7c, float:-1.1295024E8)
            z0.q r9 = r9.i(r0)
            r0 = r10 & 6
            if (r0 != 0) goto L16
            boolean r0 = r9.C(r7)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r10
            goto L17
        L16:
            r0 = r10
        L17:
            r1 = r10 & 48
            if (r1 != 0) goto L27
            boolean r1 = r9.C(r8)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
        L27:
            r1 = r10 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L37
            boolean r1 = r9.C(r6)
            if (r1 == 0) goto L34
            r1 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r1 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r1
        L37:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 == r2) goto L3f
            r1 = 1
            goto L40
        L3f:
            r1 = 0
        L40:
            r2 = r0 & 1
            boolean r1 = r9.s(r2, r1)
            if (r1 == 0) goto L71
            r0 = r0 & 126(0x7e, float:1.77E-43)
            L0.l r1 = r6.f24629b
            r1.e(r7, r8, r9, r0)
            boolean r0 = r9.C(r6)
            boolean r1 = r9.C(r7)
            r0 = r0 | r1
            java.lang.Object r1 = r9.A()
            if (r0 != 0) goto L62
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L6b
        L62:
            O.z1 r1 = new O.z1
            r0 = 3
            r1.<init>(r6, r0, r7)
            r9.t(r1)
        L6b:
            oi.l r1 = (p308oi.l) r1
            p506z0.V.c(r7, r1, r9)
            goto L74
        L71:
            r9.I()
        L74:
            z0.S0 r9 = r9.a0()
            if (r9 == 0) goto L86
            W.s0 r0 = new W.s0
            r5 = 0
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r9.f85921d = r0
        L86:
            return
    }
}
