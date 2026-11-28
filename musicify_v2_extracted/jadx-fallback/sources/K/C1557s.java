package K;

/* JADX INFO: renamed from: K.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1557s {
    public static final void a(O0.i r11, boolean r12, p308oi.l r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = 0
            r1 = 1
            r2 = 217541314(0xcf76ac2, float:3.8120628E-31)
            z0.q r8 = r14.i(r2)
            r14 = r15 & 6
            if (r14 != 0) goto L18
            boolean r14 = r8.O(r11)
            if (r14 == 0) goto L15
            r14 = 4
            goto L16
        L15:
            r14 = 2
        L16:
            r14 = r14 | r15
            goto L19
        L18:
            r14 = r15
        L19:
            r2 = r14 | 48
            r3 = r15 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L21
            r2 = r14 | 176(0xb0, float:2.47E-43)
        L21:
            r14 = r2 | 3072(0xc00, float:4.305E-42)
            r2 = r15 & 24576(0x6000, float:3.4438E-41)
            r3 = 16384(0x4000, float:2.2959E-41)
            if (r2 != 0) goto L34
            boolean r2 = r8.C(r13)
            if (r2 == 0) goto L31
            r2 = r3
            goto L33
        L31:
            r2 = 8192(0x2000, float:1.148E-41)
        L33:
            r14 = r14 | r2
        L34:
            r2 = r14 & 9363(0x2493, float:1.312E-41)
            r4 = 9362(0x2492, float:1.3119E-41)
            if (r2 == r4) goto L3c
            r2 = r1
            goto L3d
        L3c:
            r2 = r0
        L3d:
            r4 = r14 & 1
            boolean r2 = r8.s(r4, r2)
            if (r2 == 0) goto Lee
            r8.z0()
            r2 = r15 & 1
            if (r2 == 0) goto L59
            boolean r2 = r8.g0()
            if (r2 == 0) goto L53
            goto L59
        L53:
            r8.I()
            r14 = r14 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L5c
        L59:
            r14 = r14 & (-897(0xfffffffffffffc7f, float:NaN))
            r12 = r1
        L5c:
            r8.Z()
            java.lang.Object r2 = r8.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r4) goto L71
            z0.S r2 = p506z0.V.f85954a
            ei.e r2 = r8.p()
            z0.e1 r2 = I.B0.f(r2, r8)
        L71:
            Nj.G r2 = (Nj.G) r2
            java.lang.Object r5 = r8.A()
            if (r5 != r4) goto L86
            K.m r5 = new K.m
            r5.<init>(r2)
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>()
            r8.t(r5)
        L86:
            K.m r5 = (K.TextureViewSurfaceTextureListenerC1546m) r5
            java.lang.Object r2 = r8.A()
            if (r2 != r4) goto L96
            K.o r2 = new K.o
            r2.<init>(r0)
            r8.t(r2)
        L96:
            oi.l r2 = (p308oi.l) r2
            java.lang.Object r6 = r8.A()
            if (r6 != r4) goto La6
            K.p r6 = new K.p
            r6.<init>(r0)
            r8.t(r6)
        La6:
            oi.l r6 = (p308oi.l) r6
            r9 = 0
            boolean r7 = r8.f(r9)
            boolean r9 = r8.C(r5)
            r7 = r7 | r9
            r9 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r14
            if (r9 != r3) goto Lbb
            r3 = r1
            goto Lbc
        Lbb:
            r3 = r0
        Lbc:
            r3 = r3 | r7
            r7 = r14 & 112(0x70, float:1.57E-43)
            r9 = 32
            if (r7 != r9) goto Lc4
            r0 = r1
        Lc4:
            r0 = r0 | r3
            r1 = 0
            boolean r1 = r8.C(r1)
            r0 = r0 | r1
            java.lang.Object r1 = r8.A()
            if (r0 != 0) goto Ld3
            if (r1 != r4) goto Ldb
        Ld3:
            K.q r1 = new K.q
            r1.<init>(r5, r13, r12)
            r8.t(r1)
        Ldb:
            r7 = r1
            oi.l r7 = (p308oi.l) r7
            int r14 = r14 << 3
            r14 = r14 & 112(0x70, float:1.57E-43)
            r9 = r14 | 390(0x186, float:5.47E-43)
            r10 = 8
            r5 = r6
            r6 = 0
            r4 = r11
            r3 = r2
            R1.e.a(r3, r4, r5, r6, r7, r8, r9, r10)
            goto Lf2
        Lee:
            r4 = r11
            r8.I()
        Lf2:
            z0.S0 r11 = r8.a0()
            if (r11 == 0) goto Lff
            K.r r14 = new K.r
            r14.<init>(r4, r12, r13, r15)
            r11.f85921d = r14
        Lff:
            return
    }
}
