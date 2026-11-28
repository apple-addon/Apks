package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18551b;

    public /* synthetic */ B0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18550a = r2
            r0.f18551b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            r1 = 0
            r2 = 0
            r3 = 1
            java.lang.Object r4 = r0.f18551b
            int r0 = r0.f18550a
            switch(r0) {
                case 0: goto L2b6;
                case 1: goto L95;
                case 2: goto L7a;
                case 3: goto L6f;
                case 4: goto L50;
                case 5: goto L45;
                case 6: goto L34;
                default: goto Lc;
            }
        Lc:
            r5 = r19
            X0.e r5 = (X0.e) r5
            java.lang.String r0 = "$this$onDrawBehind"
            kotlin.jvm.internal.l.g(r5, r0)
            long r0 = r5.c()
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 1073741824(0x40000000, float:2.0)
            float r7 = r0 / r1
            r6 = r4
            V0.Z r6 = (V0.Z) r6
            r10 = 0
            r11 = 0
            r8 = 0
            r12 = 124(0x7c, float:1.74E-43)
            X0.e.M1(r5, r6, r7, r8, r10, r11, r12)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L34:
            r0 = r19
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            int r0 = com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.f49111U0
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity r4 = (com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity) r4
            r4.Z0()
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.Y0(r4)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L45:
            Y7.d r4 = (Y7.d) r4
            r0 = r19
            android.view.View r0 = (android.view.View) r0
            kotlin.Unit r0 = com.apple.android.music.profiles.ArtistEpoxyController.J(r4, r0)
            return r0
        L50:
            r0 = r19
            w6.c r0 = (p452w6.c) r0
            int r1 = com.apple.android.music.library2.LibraryTabbedContentFragment.f44138W
            if (r0 == 0) goto L5b
            w6.c$a r1 = r0.f80338a
            goto L5c
        L5b:
            r1 = r2
        L5c:
            java.util.Objects.toString(r1)
            if (r0 == 0) goto L63
            w6.c$a r2 = r0.f80338a
        L63:
            w6.c$a r0 = w6.c.a.ENTITY_CHANGE_EVENT
            if (r2 != r0) goto L6c
            com.apple.android.music.library2.LibraryTabbedContentFragment r4 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r4
            r4.l(r3)
        L6c:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L6f:
            com.apple.android.music.common.BaseActivityFragment r4 = (com.apple.android.music.common.BaseActivityFragment) r4
            r0 = r19
            com.apple.android.music.common.v0 r0 = (com.apple.android.music.common.v0) r0
            kotlin.Unit r0 = com.apple.android.music.common.BaseActivityFragment.f1(r4, r0)
            return r0
        L7a:
            r0 = r19
            m1.y0$a r0 = (m1.y0.a) r0
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            int r2 = r4.size()
            r5 = r1
        L85:
            if (r5 >= r2) goto L92
            java.lang.Object r6 = r4.get(r5)
            m1.y0 r6 = (p252m1.y0) r6
            m1.y0.a.k(r0, r6, r1, r1)
            int r5 = r5 + r3
            goto L85
        L92:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L95:
            r0 = r19
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            float r0 = -r0
            r5 = 0
            int r6 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            U.L r4 = (U.L) r4
            if (r6 >= 0) goto Lab
            boolean r6 = r4.d()
            if (r6 == 0) goto Lb5
        Lab:
            int r6 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r6 <= 0) goto Lb8
            boolean r6 = r4.c()
            if (r6 != 0) goto Lb8
        Lb5:
            r0 = r5
            goto L2b0
        Lb8:
            float r6 = r4.f21610h
            float r6 = java.lang.Math.abs(r6)
            r7 = 1056964608(0x3f000000, float:0.5)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 > 0) goto Lc5
            goto Lca
        Lc5:
            java.lang.String r6 = "entered drag with non-zero pending scroll"
            R.d.c(r6)
        Lca:
            r4.f21606d = r3
            float r6 = r4.f21610h
            float r6 = r6 + r0
            r4.f21610h = r6
            float r6 = java.lang.Math.abs(r6)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L2a0
            float r6 = r4.f21610h
            int r8 = java.lang.Math.round(r6)
            z0.C0 r9 = r4.f21608f
            java.lang.Object r9 = r9.getValue()
            U.z r9 = (U.z) r9
            boolean r10 = r4.f21604b
            r10 = r10 ^ r3
            U.z r9 = r9.p(r8, r10)
            if (r9 == 0) goto Lfe
            U.z r10 = r4.f21605c
            if (r10 == 0) goto Lfe
            U.z r8 = r10.p(r8, r3)
            if (r8 == 0) goto Lfd
            r4.f21605c = r8
            goto Lfe
        Lfd:
            r9 = r2
        Lfe:
            r8 = -1
            U.J r10 = r4.f21618q
            U.a r11 = r4.f21603a
            if (r9 == 0) goto L1d3
            boolean r12 = r4.f21604b
            r4.g(r9, r12, r3)
            z0.t0<kotlin.Unit> r12 = r4.f21623v
            W.B0.b(r12)
            float r12 = r4.f21610h
            float r6 = r6 - r12
            boolean r12 = r4.f21612j
            if (r12 == 0) goto L2a0
            r11.getClass()
            java.util.List r12 = r9.h()
            java.util.Collection r12 = (java.util.Collection) r12
            boolean r12 = r12.isEmpty()
            if (r12 != 0) goto L1cf
            int r12 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r12 >= 0) goto L12a
            r1 = r3
        L12a:
            int r13 = U.C2401a.a(r9, r1)
            if (r13 < 0) goto L1cf
            int r3 = r9.k()
            if (r13 >= r3) goto L1cf
            int r3 = r11.f21642a
            if (r13 == r3) goto L183
            boolean r3 = r11.f21644c
            if (r3 == r1) goto L149
            r11.f21642a = r8
            W.f0$b r3 = r11.f21643b
            if (r3 == 0) goto L147
            r3.cancel()
        L147:
            r11.f21643b = r2
        L149:
            r11.f21644c = r1
            r11.f21642a = r13
            U.L r3 = r10.f21600a
            M0.g r8 = M0.g.a.a()
            if (r8 == 0) goto L159
            oi.l r2 = r8.e()
        L159:
            M0.g r10 = M0.g.a.b(r8)
            z0.C0 r12 = r3.f21608f     // Catch: java.lang.Throwable -> L17e
            java.lang.Object r12 = r12.getValue()     // Catch: java.lang.Throwable -> L17e
            U.z r12 = (U.z) r12     // Catch: java.lang.Throwable -> L17e
            M0.g.a.d(r8, r10, r2)
            long r14 = r12.f21732j
            boolean r2 = r3.f21606d
            K.f1 r8 = new K.f1
            r8.<init>(r13, r12)
            W.f0 r12 = r3.f21617p
            r16 = r2
            r17 = r8
            W.f0$b r2 = r12.a(r13, r14, r16, r17)
            r11.f21643b = r2
            goto L183
        L17e:
            r0 = move-exception
            M0.g.a.d(r8, r10, r2)
            throw r0
        L183:
            if (r1 == 0) goto L1b0
            java.util.List r1 = r9.h()
            java.lang.Object r1 = p042bi.v.l0(r1)
            U.l r1 = (U.InterfaceC2412l) r1
            int r2 = r9.l()
            int r3 = r1.a()
            int r1 = r1.getSize()
            int r1 = r1 + r3
            int r1 = r1 + r2
            int r2 = r9.i()
            int r1 = r1 - r2
            float r1 = (float) r1
            float r2 = -r6
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L1cf
            W.f0$b r1 = r11.f21643b
            if (r1 == 0) goto L1cf
            r1.c()
            goto L1cf
        L1b0:
            java.util.List r1 = r9.h()
            java.lang.Object r1 = p042bi.v.b0(r1)
            U.l r1 = (U.InterfaceC2412l) r1
            int r2 = r9.m()
            int r1 = r1.a()
            int r2 = r2 - r1
            float r1 = (float) r2
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 >= 0) goto L1cf
            W.f0$b r1 = r11.f21643b
            if (r1 == 0) goto L1cf
            r1.c()
        L1cf:
            r11.f21646e = r6
            goto L2a0
        L1d3:
            o1.E r9 = r4.f21613k
            if (r9 == 0) goto L1da
            r9.f()
        L1da:
            float r9 = r4.f21610h
            float r6 = r6 - r9
            U.w r9 = r4.j()
            boolean r12 = r4.f21612j
            if (r12 == 0) goto L2a0
            r11.getClass()
            java.util.List r12 = r9.h()
            java.util.Collection r12 = (java.util.Collection) r12
            boolean r12 = r12.isEmpty()
            if (r12 != 0) goto L29e
            int r12 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r12 >= 0) goto L1f9
            r1 = r3
        L1f9:
            int r13 = U.C2401a.a(r9, r1)
            if (r13 < 0) goto L29e
            int r3 = r9.k()
            if (r13 >= r3) goto L29e
            int r3 = r11.f21642a
            if (r13 == r3) goto L252
            boolean r3 = r11.f21644c
            if (r3 == r1) goto L218
            r11.f21642a = r8
            W.f0$b r3 = r11.f21643b
            if (r3 == 0) goto L216
            r3.cancel()
        L216:
            r11.f21643b = r2
        L218:
            r11.f21644c = r1
            r11.f21642a = r13
            U.L r3 = r10.f21600a
            M0.g r8 = M0.g.a.a()
            if (r8 == 0) goto L228
            oi.l r2 = r8.e()
        L228:
            M0.g r10 = M0.g.a.b(r8)
            z0.C0 r12 = r3.f21608f     // Catch: java.lang.Throwable -> L24d
            java.lang.Object r12 = r12.getValue()     // Catch: java.lang.Throwable -> L24d
            U.z r12 = (U.z) r12     // Catch: java.lang.Throwable -> L24d
            M0.g.a.d(r8, r10, r2)
            long r14 = r12.f21732j
            boolean r2 = r3.f21606d
            K.f1 r8 = new K.f1
            r8.<init>(r13, r12)
            W.f0 r12 = r3.f21617p
            r16 = r2
            r17 = r8
            W.f0$b r2 = r12.a(r13, r14, r16, r17)
            r11.f21643b = r2
            goto L252
        L24d:
            r0 = move-exception
            M0.g.a.d(r8, r10, r2)
            throw r0
        L252:
            if (r1 == 0) goto L27f
            java.util.List r1 = r9.h()
            java.lang.Object r1 = p042bi.v.l0(r1)
            U.l r1 = (U.InterfaceC2412l) r1
            int r2 = r9.l()
            int r3 = r1.a()
            int r1 = r1.getSize()
            int r1 = r1 + r3
            int r1 = r1 + r2
            int r2 = r9.i()
            int r1 = r1 - r2
            float r1 = (float) r1
            float r2 = -r6
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L29e
            W.f0$b r1 = r11.f21643b
            if (r1 == 0) goto L29e
            r1.c()
            goto L29e
        L27f:
            java.util.List r1 = r9.h()
            java.lang.Object r1 = p042bi.v.b0(r1)
            U.l r1 = (U.InterfaceC2412l) r1
            int r2 = r9.m()
            int r1 = r1.a()
            int r2 = r2 - r1
            float r1 = (float) r2
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 >= 0) goto L29e
            W.f0$b r1 = r11.f21643b
            if (r1 == 0) goto L29e
            r1.c()
        L29e:
            r11.f21646e = r6
        L2a0:
            float r1 = r4.f21610h
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 > 0) goto L2ab
            goto L2b0
        L2ab:
            float r1 = r4.f21610h
            float r0 = r0 - r1
            r4.f21610h = r5
        L2b0:
            float r0 = -r0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
        L2b6:
            r0 = r19
            p1.I0 r0 = (p312p1.I0) r0
            r0.getClass()
            java.lang.String r1 = "offset"
            bi.u r0 = r0.f67807a
            oi.l r4 = (p308oi.l) r4
            r0.c(r1, r4)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
