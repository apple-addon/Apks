package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P2 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.ui.modal.e1 f19685a;

        public a(com.apple.android.music.ui.modal.e1 r1) {
                r0 = this;
                r0.<init>()
                r0.f19685a = r1
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                com.apple.android.music.ui.modal.e1 r1 = r1.f19685a
                oi.l<java.lang.String, kotlin.Unit> r0 = r1.f50890f
                java.lang.String r1 = r1.f50885a
                r0.invoke(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.l<java.lang.Integer, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List f19686a;

        public b(java.util.List r1) {
                r0 = this;
                r0.<init>()
                r0.f19686a = r1
                return
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(java.lang.Integer r1) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.util.List r0 = r0.f19686a
                r0.get(r1)
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List f19687a;

        public c(java.util.List r1) {
                r0 = this;
                r0.<init>()
                r0.f19687a = r1
                return
        }

        @Override // p308oi.r
        public final kotlin.Unit invoke(U.InterfaceC2404d r7, java.lang.Integer r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r6 = this;
                U.d r7 = (U.InterfaceC2404d) r7
                java.lang.Number r8 = (java.lang.Number) r8
                int r8 = r8.intValue()
                r4 = r9
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r10 = (java.lang.Number) r10
                int r9 = r10.intValue()
                r10 = r9 & 6
                if (r10 != 0) goto L20
                boolean r7 = r4.O(r7)
                if (r7 == 0) goto L1d
                r7 = 4
                goto L1e
            L1d:
                r7 = 2
            L1e:
                r7 = r7 | r9
                goto L21
            L20:
                r7 = r9
            L21:
                r9 = r9 & 48
                if (r9 != 0) goto L31
                boolean r9 = r4.e(r8)
                if (r9 == 0) goto L2e
                r9 = 32
                goto L30
            L2e:
                r9 = 16
            L30:
                r7 = r7 | r9
            L31:
                r9 = r7 & 147(0x93, float:2.06E-43)
                r10 = 146(0x92, float:2.05E-43)
                r0 = 1
                if (r9 == r10) goto L3a
                r9 = r0
                goto L3b
            L3a:
                r9 = 0
            L3b:
                r7 = r7 & r0
                boolean r7 = r4.s(r7, r9)
                if (r7 == 0) goto Lb0
                java.util.List r6 = r6.f19687a
                java.lang.Object r6 = r6.get(r8)
                com.apple.android.music.ui.modal.e1 r6 = (com.apple.android.music.ui.modal.e1) r6
                r7 = 153654702(0x92895ae, float:2.0292643E-33)
                r4.P(r7)
                r7 = r0
                android.graphics.drawable.Drawable r0 = r6.f50889e
                r8 = 1944621051(0x73e88ffb, float:3.6850987E31)
                r4.P(r8)
                if (r0 == 0) goto La9
                r8 = -1481639319(0xffffffffa7affa69, float:-4.8843753E-15)
                r4.P(r8)
                z0.T r8 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
                java.lang.Object r8 = r4.y(r8)
                android.content.res.Configuration r8 = (android.content.res.Configuration) r8
                int r8 = r8.screenWidthDp
                float r8 = (float) r8
                float r9 = Sb.Q2.f19720a
                float r8 = r8 - r9
                r10 = 1083179008(0x40900000, float:4.5)
                double r1 = (double) r10
                double r1 = java.lang.Math.ceil(r1)
                float r1 = (float) r1
                int r1 = (int) r1
                int r1 = r1 - r7
                float r7 = (float) r1
                float r9 = r9 * r7
                float r8 = r8 - r9
                float r1 = r8 / r10
                r4.J()
                r7 = 1944628397(0x73e8acad, float:3.6868749E31)
                r4.P(r7)
                boolean r7 = r4.C(r6)
                java.lang.Object r8 = r4.A()
                if (r7 != 0) goto L95
                z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
                if (r8 != r7) goto L9d
            L95:
                Sb.P2$a r8 = new Sb.P2$a
                r8.<init>(r6)
                r4.t(r8)
            L9d:
                r3 = r8
                oi.a r3 = (p308oi.a) r3
                r4.J()
                java.lang.String r2 = r6.f50886b
                r5 = 0
                Sb.M2.a(r0, r1, r2, r3, r4, r5)
            La9:
                r4.J()
                r4.J()
                goto Lb3
            Lb0:
                r4.I()
            Lb3:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public static final void a(java.util.List<com.apple.android.music.ui.modal.e1> r13, p506z0.InterfaceC6988n r14, int r15) {
            java.lang.String r0 = "sharePlatforms"
            kotlin.jvm.internal.l.g(r13, r0)
            r0 = 1514465870(0x5a44ea4e, float:1.3856679E16)
            z0.q r10 = r14.i(r0)
            boolean r14 = r10.C(r13)
            r0 = 2
            if (r14 == 0) goto L15
            r14 = 4
            goto L16
        L15:
            r14 = r0
        L16:
            r14 = r14 | r15
            r14 = r14 & 3
            if (r14 != r0) goto L26
            boolean r14 = r10.j()
            if (r14 != 0) goto L22
            goto L26
        L22:
            r10.I()
            goto L62
        L26:
            float r14 = Sb.Q2.f19720a
            S.T0 r3 = new S.T0
            r3.<init>(r14, r14, r14, r14)
            S.e$j r4 = S.C2057e.g(r14)
            r14 = 1997368295(0x770d6be7, float:2.8683687E33)
            r10.P(r14)
            boolean r14 = r10.C(r13)
            java.lang.Object r0 = r10.A()
            if (r14 != 0) goto L45
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r14) goto L4e
        L45:
            Sb.N2 r0 = new Sb.N2
            r14 = 0
            r0.<init>(r13, r14)
            r10.t(r0)
        L4e:
            r9 = r0
            oi.l r9 = (p308oi.l) r9
            r14 = 0
            r10.Y(r14)
            r7 = 0
            r8 = 0
            r1 = 0
            r2 = 0
            r5 = 0
            r6 = 0
            r11 = 24960(0x6180, float:3.4976E-41)
            r12 = 491(0x1eb, float:6.88E-43)
            U.C2403c.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L62:
            z0.S0 r14 = r10.a0()
            if (r14 == 0) goto L70
            Sb.O2 r0 = new Sb.O2
            r1 = 0
            r0.<init>(r15, r1, r13)
            r14.f85921d = r0
        L70:
            return
    }
}
