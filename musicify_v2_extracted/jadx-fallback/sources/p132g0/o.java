package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S1.T f58430a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<V0.C2558y, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p090e0.d f58431a;

        public a(p090e0.d r1) {
                r0 = this;
                r0.<init>()
                r0.f58431a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(V0.C2558y r4, p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
                r3 = this;
                V0.y r4 = (V0.C2558y) r4
                long r0 = r4.f23313a
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r6 = (java.lang.Number) r6
                int r4 = r6.intValue()
                r6 = r4 & 6
                if (r6 != 0) goto L1a
                boolean r6 = r5.f(r0)
                if (r6 == 0) goto L18
                r6 = 4
                goto L19
            L18:
                r6 = 2
            L19:
                r4 = r4 | r6
            L1a:
                r6 = r4 & 19
                r2 = 18
                if (r6 == r2) goto L22
                r6 = 1
                goto L23
            L22:
                r6 = 0
            L23:
                r2 = r4 & 1
                boolean r6 = r5.s(r2, r6)
                if (r6 == 0) goto L37
                e0.d r3 = r3.f58431a
                int r3 = r3.f57068c
                int r4 = r4 << 3
                r4 = r4 & 112(0x70, float:1.57E-43)
                p132g0.o.b(r3, r0, r5, r4)
                goto L3a
            L37:
                r5.I()
            L3a:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.a<p090e0.c> {
        @Override // p308oi.a
        public final p090e0.c invoke() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                i0.h r0 = (p172i0.h) r0
                e0.c r0 = r0.Y()
                return r0
        }
    }

    static {
            S1.T r0 = new S1.T
            r1 = 14
            r2 = 1
            r0.<init>(r2, r1)
            p132g0.o.f58430a = r0
            return
    }

    public static final void a(p090e0.g r7, p090e0.c r8, p506z0.InterfaceC6988n r9, int r10) {
            r0 = 1904307118(0x71816bae, float:1.2817198E30)
            z0.q r4 = r9.i(r0)
            boolean r9 = r4.O(r7)
            r0 = 4
            if (r9 == 0) goto L10
            r9 = r0
            goto L11
        L10:
            r9 = 2
        L11:
            r9 = r9 | r10
            boolean r1 = r4.C(r8)
            if (r1 == 0) goto L1b
            r1 = 32
            goto L1d
        L1b:
            r1 = 16
        L1d:
            r9 = r9 | r1
            r1 = r9 & 19
            r2 = 18
            r3 = 1
            r5 = 0
            if (r1 == r2) goto L28
            r1 = r3
            goto L29
        L28:
            r1 = r5
        L29:
            r2 = r9 & 1
            boolean r1 = r4.s(r2, r1)
            if (r1 == 0) goto L70
            r1 = -1009482584(0xffffffffc3d484a8, float:-425.03638)
            r4.P(r1)
            z0.E1 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r1 = r4.y(r1)
            android.content.Context r1 = (android.content.Context) r1
            r4.Y(r5)
            boolean r2 = r4.C(r8)
            r9 = r9 & 14
            if (r9 == r0) goto L4b
            r3 = r5
        L4b:
            r9 = r2 | r3
            boolean r0 = r4.C(r1)
            r9 = r9 | r0
            java.lang.Object r0 = r4.A()
            if (r9 != 0) goto L5c
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r9) goto L65
        L5c:
            com.apple.mediaservices.amsuikit.ui.components.e r0 = new com.apple.mediaservices.amsuikit.ui.components.e
            r9 = 1
            r0.<init>(r8, r1, r7, r9)
            r4.t(r0)
        L65:
            r3 = r0
            oi.l r3 = (p308oi.l) r3
            r1 = 0
            r2 = 0
            r5 = 0
            r6 = 3
            N.n.b(r1, r2, r3, r4, r5, r6)
            goto L73
        L70:
            r4.I()
        L73:
            z0.S0 r9 = r4.a0()
            if (r9 == 0) goto L80
            com.apple.android.music.commerce.activities.g r0 = new com.apple.android.music.commerce.activities.g
            r0.<init>(r7, r8, r10)
            r9.f85921d = r0
        L80:
            return
    }

    public static final void b(int r19, long r20, p506z0.InterfaceC6988n r22, int r23) {
            r0 = r19
            r1 = r20
            r3 = r23
            r4 = -1240244237(0xffffffffb6135ff3, float:-2.1960557E-6)
            r5 = r22
            z0.q r4 = r5.i(r4)
            r5 = r3 & 6
            r6 = 4
            if (r5 != 0) goto L1f
            boolean r5 = r4.e(r0)
            if (r5 == 0) goto L1c
            r5 = r6
            goto L1d
        L1c:
            r5 = 2
        L1d:
            r5 = r5 | r3
            goto L20
        L1f:
            r5 = r3
        L20:
            r7 = r3 & 48
            r8 = 32
            if (r7 != 0) goto L31
            boolean r7 = r4.f(r1)
            if (r7 == 0) goto L2e
            r7 = r8
            goto L30
        L2e:
            r7 = 16
        L30:
            r5 = r5 | r7
        L31:
            r7 = r5 & 19
            r9 = 1
            r10 = 18
            r11 = 0
            if (r7 == r10) goto L3b
            r7 = r9
            goto L3c
        L3b:
            r7 = r11
        L3c:
            r10 = r5 & 1
            boolean r7 = r4.s(r10, r7)
            if (r7 == 0) goto Lca
            z0.E1 r7 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r7 = r4.y(r7)
            android.content.Context r7 = (android.content.Context) r7
            boolean r10 = r4.O(r7)
            r12 = r5 & 14
            if (r12 != r6) goto L56
            r6 = r9
            goto L57
        L56:
            r6 = r11
        L57:
            r6 = r6 | r10
            java.lang.Object r10 = r4.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            r13 = -1
            if (r6 != 0) goto L63
            if (r10 != r12) goto L76
        L63:
            int[] r6 = new int[]{r0}
            android.content.res.TypedArray r6 = r7.obtainStyledAttributes(r6)
            int r6 = r6.getResourceId(r11, r13)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r6)
            r4.t(r10)
        L76:
            java.lang.Number r10 = (java.lang.Number) r10
            int r6 = r10.intValue()
            if (r6 != r13) goto L8c
            z0.S0 r4 = r4.a0()
            if (r4 == 0) goto Lda
            g0.l r5 = new g0.l
            r5.<init>(r0, r1, r3)
            r4.f85921d = r5
            return
        L8c:
            Z0.c r13 = p411u1.c.a(r6, r4, r11)
            r5 = r5 & 112(0x70, float:1.57E-43)
            if (r5 != r8) goto L95
            goto L96
        L95:
            r9 = r11
        L96:
            java.lang.Object r5 = r4.A()
            if (r9 != 0) goto L9e
            if (r5 != r12) goto Laf
        L9e:
            r5 = 16
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto La6
            r5 = 0
            goto Lac
        La6:
            V0.r r5 = new V0.r
            r6 = 5
            r5.<init>(r1, r6)
        Lac:
            r4.t(r5)
        Laf:
            r17 = r5
            V0.z r17 = (V0.C2559z) r17
            O0.i$a r5 = O0.i.a.f14365a
            float r6 = N.h.f12617j
            O0.i r12 = S.C2062f1.n(r5, r6)
            m1.k$a$e r15 = p252m1.InterfaceC5453k.a.f64980b
            r14 = 0
            r16 = 0
            r18 = 22
            O0.i r5 = S0.r.a(r12, r13, r14, r15, r16, r17, r18)
            S.C2076l.a(r5, r4, r11)
            goto Lcd
        Lca:
            r4.I()
        Lcd:
            z0.S0 r4 = r4.a0()
            if (r4 == 0) goto Lda
            g0.m r5 = new g0.m
            r5.<init>(r0, r1, r3)
            r4.f85921d = r5
        Lda:
            return
    }

    public static final void c(p090e0.g r9, p172i0.h r10, p308oi.a<? extends p252m1.A> r11, p506z0.InterfaceC6988n r12, int r13) {
            r0 = -2040393164(0xffffffff86621234, float:-4.251925E-35)
            z0.q r5 = r12.i(r0)
            r12 = r13 & 6
            r0 = 4
            if (r12 != 0) goto L20
            r12 = r13 & 8
            if (r12 != 0) goto L15
            boolean r12 = r5.O(r9)
            goto L19
        L15:
            boolean r12 = r5.C(r9)
        L19:
            if (r12 == 0) goto L1d
            r12 = r0
            goto L1e
        L1d:
            r12 = 2
        L1e:
            r12 = r12 | r13
            goto L21
        L20:
            r12 = r13
        L21:
            r1 = r13 & 48
            r2 = 32
            if (r1 != 0) goto L3b
            r1 = r13 & 64
            if (r1 != 0) goto L30
            boolean r1 = r5.O(r10)
            goto L34
        L30:
            boolean r1 = r5.C(r10)
        L34:
            if (r1 == 0) goto L38
            r1 = r2
            goto L3a
        L38:
            r1 = 16
        L3a:
            r12 = r12 | r1
        L3b:
            r1 = r13 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L4b
            boolean r1 = r5.C(r11)
            if (r1 == 0) goto L48
            r1 = 256(0x100, float:3.59E-43)
            goto L4a
        L48:
            r1 = 128(0x80, float:1.8E-43)
        L4a:
            r12 = r12 | r1
        L4b:
            r1 = r12 & 147(0x93, float:2.06E-43)
            r3 = 1
            r4 = 146(0x92, float:2.05E-43)
            r6 = 0
            if (r1 == r4) goto L55
            r1 = r3
            goto L56
        L55:
            r1 = r6
        L56:
            r4 = r12 & 1
            boolean r1 = r5.s(r4, r1)
            if (r1 == 0) goto Lc9
            r1 = r12 & 112(0x70, float:1.57E-43)
            if (r1 == r2) goto L6f
            r1 = r12 & 64
            if (r1 == 0) goto L6d
            boolean r1 = r5.O(r10)
            if (r1 == 0) goto L6d
            goto L6f
        L6d:
            r1 = r6
            goto L70
        L6f:
            r1 = r3
        L70:
            java.lang.Object r2 = r5.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != 0) goto L7a
            if (r2 != r4) goto L8d
        L7a:
            g0.q r2 = new g0.q
            Ck.q0 r1 = new Ck.q0
            X.g r7 = new X.g
            r8 = 3
            r7.<init>(r10, r8, r11)
            r1.<init>(r7)
            r2.<init>(r1)
            r5.t(r2)
        L8d:
            r1 = r2
            g0.q r1 = (p132g0.q) r1
            r2 = r12 & 14
            if (r2 == r0) goto L9e
            r12 = r12 & 8
            if (r12 == 0) goto L9f
            boolean r12 = r5.C(r9)
            if (r12 == 0) goto L9f
        L9e:
            r6 = r3
        L9f:
            java.lang.Object r12 = r5.A()
            if (r6 != 0) goto La7
            if (r12 != r4) goto Lb0
        La7:
            com.apple.android.music.library2.q r12 = new com.apple.android.music.library2.q
            r0 = 3
            r12.<init>(r9, r0)
            r5.t(r12)
        Lb0:
            r2 = r12
            oi.a r2 = (p308oi.a) r2
            g0.n r12 = new g0.n
            r0 = 0
            r12.<init>(r10, r0, r9)
            r0 = 1315155414(0x4e63add6, float:9.5495514E8)
            H0.h r4 = H0.i.c(r0, r3, r12, r5)
            r7 = 0
            S1.T r3 = p132g0.o.f58430a
            r6 = 3456(0xd80, float:4.843E-42)
            S1.C2116k.a(r1, r2, r3, r4, r5, r6, r7)
            goto Lcc
        Lc9:
            r5.I()
        Lcc:
            z0.S0 r12 = r5.a0()
            if (r12 == 0) goto Lde
            com.apple.mediaservices.amsuikit.pageview.webcontainer.y r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.y
            r5 = 1
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r12.f85921d = r0
        Lde:
            return
    }

    public static final void d(O0.i r3, H0.h r4, p506z0.InterfaceC6988n r5, int r6) {
            r0 = 1392105195(0x52f9d6eb, float:5.365263E11)
            z0.q r5 = r5.i(r0)
            r0 = r6 & 6
            if (r0 != 0) goto L16
            boolean r0 = r5.O(r3)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r6
            goto L17
        L16:
            r0 = r6
        L17:
            r1 = r6 & 48
            if (r1 != 0) goto L27
            boolean r1 = r5.C(r4)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
        L27:
            r1 = r0 & 19
            r2 = 18
            if (r1 == r2) goto L2f
            r1 = 1
            goto L30
        L2f:
            r1 = 0
        L30:
            r2 = r0 & 1
            boolean r1 = r5.s(r2, r1)
            if (r1 == 0) goto L47
            z0.T r1 = p172i0.j.f59406a
            r2 = r0 & 14
            r2 = r2 | 432(0x1b0, float:6.05E-43)
            int r0 = r0 << 6
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r2
            p172i0.g.a(r3, r1, r4, r5, r0)
            goto L4a
        L47:
            r5.I()
        L4a:
            z0.S0 r5 = r5.a0()
            if (r5 == 0) goto L58
            b0.f0 r0 = new b0.f0
            r1 = 1
            r0.<init>(r3, r4, r6, r1)
            r5.f85921d = r0
        L58:
            return
    }
}
