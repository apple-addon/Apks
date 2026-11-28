package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class T implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19237a;

    public /* synthetic */ T(int r1) {
            r0 = this;
            r0.f19237a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r19) {
            r18 = this;
            r0 = 1
            r1 = 2
            r2 = 0
            r3 = r18
            int r3 = r3.f19237a
            switch(r3) {
                case 0: goto L2d1;
                case 1: goto L2a4;
                case 2: goto L292;
                case 3: goto L38;
                case 4: goto L33;
                case 5: goto L1e;
                case 6: goto L11;
                default: goto La;
            }
        La:
            r0 = r19
            w1.L r0 = (p447w1.L) r0
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L11:
            r0 = r19
            o5.a r0 = (p295o5.a) r0
            long r0 = com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl.f(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
        L1e:
            r0 = r19
            H.q r0 = (H.InterfaceC1183q) r0
            java.lang.String r1 = "$this$AnimatedContent"
            kotlin.jvm.internal.l.g(r0, r1)
            H.N0 r0 = Ta.C2385j.f21309a
            H.P0 r1 = Ta.C2385j.f21310b
            int r2 = H.C1155c.f5745b
            H.b0 r2 = new H.b0
            r2.<init>(r0, r1)
            return r2
        L33:
            r0 = r19
            Y2.c r0 = (Y2.c) r0
            return r0
        L38:
            r3 = r19
            X2.k r3 = (X2.k) r3
            boolean r4 = r3 instanceof X2.o
            if (r4 == 0) goto L65
            r5 = r3
            X2.o r5 = (X2.o) r5
            g3.n r6 = new g3.n
            r6.<init>()
            java.util.ArrayList r7 = r6.f25531c
            java.util.ArrayList r8 = r5.f25531c
            p042bi.s.D(r8, r7)
            g3.a r7 = r5.f25528d
            r6.f58573e = r7
            X2.s r7 = r5.a()
            r6.f58572d = r7
            java.util.ArrayList r7 = r5.f25531c
            r7.clear()
            r7.add(r6)
            g3.a r6 = p135g3.C4987a.f58548e
            r5.f25528d = r6
        L65:
            if (r4 != 0) goto L291
            boolean r4 = r3 instanceof Z2.S
            if (r4 == 0) goto L6d
            goto L291
        L6d:
            boolean r4 = r3 instanceof X2.l
            r5 = 0
            X2.s$a r6 = X2.s.a.f25535a
            if (r4 == 0) goto Ld9
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 30
            if (r7 <= r8) goto Ld9
            r7 = r3
            X2.l r7 = (X2.l) r7
            X2.s r8 = r7.f25521d
            Z2.N0 r9 = Z2.N0.f27669a
            boolean r9 = r8.a(r9)
            if (r9 == 0) goto L95
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r5, r6)
            Z2.O0 r10 = Z2.O0.f27671a
            java.lang.Object r8 = r8.b(r9, r10)
            kotlin.Pair r8 = (kotlin.Pair) r8
            goto L9b
        L95:
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r5, r8)
            r8 = r9
        L9b:
            java.lang.Object r9 = r8.component1()
            X2.d$b r9 = (X2.InterfaceC2702d.b) r9
            java.lang.Object r8 = r8.component2()
            X2.s r8 = (X2.s) r8
            if (r9 == 0) goto Lab
            r7.f25521d = r8
        Lab:
            X2.s r8 = r7.f25521d
            Z2.P0 r9 = Z2.P0.f27675a
            boolean r9 = r8.a(r9)
            if (r9 == 0) goto Lc3
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r5, r6)
            Z2.Q0 r10 = Z2.Q0.f27678a
            java.lang.Object r8 = r8.b(r9, r10)
            kotlin.Pair r8 = (kotlin.Pair) r8
            goto Lc9
        Lc3:
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r5, r8)
            r8 = r9
        Lc9:
            java.lang.Object r9 = r8.component1()
            X2.d$b r9 = (X2.InterfaceC2702d.b) r9
            java.lang.Object r8 = r8.component2()
            X2.s r8 = (X2.s) r8
            if (r9 == 0) goto Ld9
            r7.f25521d = r8
        Ld9:
            X2.s r7 = r3.a()
            Z2.H0 r8 = new Z2.H0
            r8.<init>(r4, r3)
            boolean r7 = r7.a(r8)
            if (r7 != 0) goto Lea
            goto L291
        Lea:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            X2.s r9 = r3.a()
            Z2.R0 r10 = Z2.R0.f27679a
            boolean r10 = r9.a(r10)
            if (r10 == 0) goto L10e
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r5, r6)
            Z2.S0 r11 = Z2.S0.f27682a
            java.lang.Object r9 = r9.b(r10, r11)
            kotlin.Pair r9 = (kotlin.Pair) r9
            goto L114
        L10e:
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r5, r9)
            r9 = r10
        L114:
            java.lang.Object r10 = r9.component1()
            X2.d r10 = (X2.InterfaceC2702d) r10
            java.lang.Object r9 = r9.component2()
            X2.s r9 = (X2.s) r9
            if (r10 == 0) goto L183
            if (r4 == 0) goto L14f
            X2.n r11 = new X2.n
            r11.<init>()
            X2.s r12 = p135g3.B.b(r6)
            r11.f25523a = r12
            X2.a r12 = new X2.a
            r13 = 2131231912(0x7f0804a8, float:1.8079918E38)
            r12.<init>(r13)
            r11.f25524b = r12
            boolean r12 = r10 instanceof X2.InterfaceC2702d.a
            if (r12 == 0) goto L140
            X2.d$a r10 = (X2.InterfaceC2702d.a) r10
            goto L141
        L140:
            r10 = r5
        L141:
            if (r10 == 0) goto L14c
            m3.d r10 = r10.f25507a
            Z2.m1 r12 = new Z2.m1
            r12.<init>(r10)
            r11.f25525c = r12
        L14c:
            r11.f25527e = r1
            goto L184
        L14f:
            boolean r11 = r10 instanceof X2.InterfaceC2702d.b
            if (r11 == 0) goto L175
            X2.n r11 = new X2.n
            r11.<init>()
            X2.s r12 = p135g3.B.b(r6)
            r11.f25523a = r12
            X2.d$b r10 = (X2.InterfaceC2702d.b) r10
            X2.E r12 = r10.f25508a
            r11.f25524b = r12
            int r12 = r10.f25509b
            r11.f25527e = r12
            X2.f r10 = r10.f25510c
            if (r10 == 0) goto L16f
            X2.F r10 = r10.f25512a
            goto L170
        L16f:
            r10 = r5
        L170:
            r11.f25525c = r10
            r11.f25526d = r5
            goto L184
        L175:
            boolean r11 = r10 instanceof X2.InterfaceC2702d.a
            if (r11 == 0) goto L17d
            r8.add(r10)
            goto L183
        L17d:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L183:
            r11 = r5
        L184:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r2)
            Z2.I0 r12 = new Z2.I0
            r12.<init>(r2, r2)
            java.lang.Object r2 = r9.b(r10, r12)
            java.lang.Number r2 = (java.lang.Number) r2
            r2.intValue()
            Z2.T0 r2 = Z2.T0.f27684a
            boolean r2 = r9.a(r2)
            if (r2 == 0) goto L1ac
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r5, r6)
            Z2.U0 r10 = Z2.U0.f27686a
            java.lang.Object r2 = r9.b(r2, r10)
            kotlin.Pair r2 = (kotlin.Pair) r2
            goto L1b1
        L1ac:
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r5, r9)
        L1b1:
            java.lang.Object r9 = r2.component1()
            Y2.b r9 = (Y2.b) r9
            java.lang.Object r2 = r2.component2()
            X2.s r2 = (X2.s) r2
            r7.add(r9)
            if (r9 == 0) goto L1e9
            boolean r9 = Z2.M0.b(r3)
            if (r9 != 0) goto L1e9
            if (r4 == 0) goto L1d3
            X2.a r9 = new X2.a
            r10 = 2131231913(0x7f0804a9, float:1.807992E38)
            r9.<init>(r10)
            goto L1db
        L1d3:
            X2.a r9 = new X2.a
            r10 = 2131231924(0x7f0804b4, float:1.8079943E38)
            r9.<init>(r10)
        L1db:
            X2.n r10 = new X2.n
            r10.<init>()
            X2.s r6 = p135g3.B.b(r6)
            r10.f25523a = r6
            r10.f25524b = r9
            goto L1ea
        L1e9:
            r10 = r5
        L1ea:
            E7.b r6 = new E7.b
            r6.<init>(r1)
            boolean r1 = r2.a(r6)
            if (r1 == 0) goto L207
            Z2.V r0 = new Z2.V
            r1 = 3
            r0.<init>(r5, r1)
            Z2.J0 r1 = new Z2.J0
            r1.<init>()
            java.lang.Object r0 = r2.b(r0, r1)
            Z2.V r0 = (Z2.V) r0
            goto L20d
        L207:
            Z2.V r1 = new Z2.V
            r1.<init>(r2, r0)
            r0 = r1
        L20d:
            X2.s r1 = r0.f27687a
            r7.add(r1)
            X2.s r0 = r0.f27688b
            X2.s r0 = p135g3.B.b(r0)
            r8.add(r0)
            boolean r0 = r3 instanceof X2.l
            if (r0 == 0) goto L269
            X2.l r3 = (X2.l) r3
            boolean r0 = r3.f25522e
            Z2.U r1 = new Z2.U
            r1.<init>(r0)
            r7.add(r1)
            l3.a r0 = new l3.a
            r0.<init>()
            X2.s r1 = r3.f25521d
            r0.f63407d = r1
            java.lang.String r2 = r3.f25532a
            r0.f25532a = r2
            l3.f r2 = r3.f25533b
            r0.f25533b = r2
            int r2 = r3.f25534c
            r0.f25534c = r2
            Z2.V0 r2 = Z2.V0.f27689a
            java.lang.Object r1 = r1.b(r5, r2)
            if (r1 != 0) goto L268
            r1 = 16
            float r1 = (float) r1
            r2 = 8
            float r2 = (float) r2
            g3.u r12 = new g3.u
            g3.s r13 = p135g3.t.e(r1)
            g3.s r14 = p135g3.t.e(r2)
            g3.s r15 = p135g3.t.e(r1)
            g3.s r16 = p135g3.t.e(r2)
            r17 = 9
            r12.<init>(r13, r14, r15, r16, r17)
            r8.add(r12)
        L268:
            r3 = r0
        L269:
            g3.n r0 = new g3.n
            r0.<init>()
            X2.s r1 = Z2.M0.a(r7)
            r0.f58572d = r1
            X2.s r1 = Z2.M0.a(r8)
            r3.c(r1)
            if (r4 == 0) goto L281
            g3.a r1 = p135g3.C4987a.f58549f
            r0.f58573e = r1
        L281:
            java.util.ArrayList r1 = r0.f25531c
            if (r11 == 0) goto L288
            r1.add(r11)
        L288:
            r1.add(r3)
            if (r10 == 0) goto L290
            r1.add(r10)
        L290:
            r3 = r0
        L291:
            return r3
        L292:
            r0 = r19
            V0.M r0 = (V0.M) r0
            java.lang.String r1 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = 1065185444(0x3f7d70a4, float:0.99)
            r0.r(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L2a4:
            r1 = r19
            com.apple.android.music.common.views.DancingProgressBar r1 = (com.apple.android.music.common.views.DancingProgressBar) r1
            java.lang.String r3 = "view"
            kotlin.jvm.internal.l.g(r1, r3)
            r1.f42264j = r2
            com.apple.android.music.common.views.DancingProgressBar$a[] r1 = r1.f42260e
            int r3 = r1.length
            r4 = r2
        L2b3:
            if (r4 >= r3) goto L2ce
            r5 = r1[r4]
            r5.f42267c = r2
            r5.f42266b = r2
            com.apple.android.music.common.views.DancingProgressBar r6 = r5.f42269e
            int r6 = r6.f42258c
            r5.f42265a = r6
            android.animation.ValueAnimator r5 = r5.f42268d
            boolean r6 = r5.isRunning()
            if (r6 == 0) goto L2cc
            r5.cancel()
        L2cc:
            int r4 = r4 + r0
            goto L2b3
        L2ce:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L2d1:
            r0 = r19
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            kotlin.Unit r0 = com.apple.android.music.settings2.model.SettingsViewModel.f(r0)
            return r0
    }
}
