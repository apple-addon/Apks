package p035bb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35594b;

    public /* synthetic */ a(Ck.I r1, com.apple.android.music.common.activity.BaseActivity r2) {
            r0 = this;
            r2 = 3
            r0.f35593a = r2
            r0.<init>()
            r0.f35594b = r1
            return
    }

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f35593a = r2
            r0.f35594b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            r1 = 0
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r4 = 0
            r5 = 0
            r6 = 1
            java.lang.Object r7 = r0.f35594b
            int r0 = r0.f35593a
            switch(r0) {
                case 0: goto L23f;
                case 1: goto L22f;
                case 2: goto L209;
                case 3: goto L1ef;
                case 4: goto L1e0;
                case 5: goto Lb3;
                case 6: goto L66;
                case 7: goto L4e;
                case 8: goto L28;
                default: goto L12;
            }
        L12:
            r0 = r19
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r0, r1)
            wc.b$b r0 = p458wc.b.EnumC0873b.INITIALIZED
            xc.d r7 = (p477xc.d) r7
            r7.g(r0)
            r7.e()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L28:
            r0 = r19
            wa.B0 r0 = (p456wa.B0) r0
            java.lang.String r1 = "tab"
            kotlin.jvm.internal.l.g(r0, r1)
            int r1 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            com.apple.android.music.replayinapp.ReplayInAppFragment r7 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r7
            com.apple.android.music.replayinapp.ReplayInAppViewModel r1 = r7.t1()
            r1.onTabSelected(r0)
            android.content.Context r1 = r7.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r0 = r0.getDisplayName()
            com.apple.android.music.metrics.b.v(r1, r2, r3, r0, r5)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L4e:
            r0 = r19
            java.lang.Float r0 = (java.lang.Float) r0
            r0.floatValue()
            oi.a r7 = (p308oi.a) r7
            java.lang.Object r0 = r7.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
        L66:
            r0 = r19
            V0.M r0 = (V0.M) r0
            w0.n4 r7 = (p446w0.C6461n4) r7
            x0.v<w0.o4> r1 = r7.f79432d
            z0.z0 r1 = r1.f82718j
            float r1 = r1.a()
            x0.v<w0.o4> r5 = r7.f79432d
            x0.V r5 = r5.e()
            float r5 = r5.d()
            int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r7 >= 0) goto L84
            float r5 = r5 - r1
            goto L85
        L84:
            r5 = r4
        L85:
            int r1 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r1 <= 0) goto La2
            float r1 = (float) r6
            long r6 = r0.c()
            long r6 = r6 & r2
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r6 = r6 + r5
            long r7 = r0.c()
            long r2 = r2 & r7
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r6 = r6 / r2
            float r1 = r1 / r6
            goto La4
        La2:
            r1 = 1065353216(0x3f800000, float:1.0)
        La4:
            r0.f1(r1)
            r1 = 1056964608(0x3f000000, float:0.5)
            long r1 = V0.C2551q.a(r1, r4)
            r0.y0(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lb3:
            r0 = r19
            m1.A r0 = (p252m1.A) r0
            p0.p0 r7 = (p311p0.p0) r7
            b0.U0 r8 = r7.f67661d
            if (r8 == 0) goto L1cb
            boolean r9 = r8.f34404p
            if (r9 != 0) goto Lc2
            goto Lc3
        Lc2:
            r8 = r5
        Lc3:
            if (r8 == 0) goto L1cb
            E1.B r9 = r7.f67659b
            E1.L r10 = r7.n()
            long r10 = r10.f3072b
            int r12 = p507z1.W.f86328c
            r12 = 32
            long r10 = r10 >> r12
            int r10 = (int) r10
            int r9 = r9.b(r10)
            E1.B r10 = r7.f67659b
            E1.L r11 = r7.n()
            long r13 = r11.f3072b
            long r13 = r13 & r2
            int r11 = (int) r13
            int r10 = r10.b(r11)
            b0.U0 r11 = r7.f67661d
            r13 = 0
            if (r11 == 0) goto Lfb
            m1.A r11 = r11.c()
            if (r11 == 0) goto Lfb
            r15 = r2
            long r2 = r7.l(r6)
            long r2 = r11.I(r2)
            goto Lfd
        Lfb:
            r15 = r2
            r2 = r13
        Lfd:
            b0.U0 r6 = r7.f67661d
            if (r6 == 0) goto L10f
            m1.A r6 = r6.c()
            if (r6 == 0) goto L10f
            long r13 = r7.l(r1)
            long r13 = r6.I(r13)
        L10f:
            b0.U0 r1 = r7.f67661d
            if (r1 == 0) goto L148
            m1.A r1 = r1.c()
            if (r1 == 0) goto L148
            b0.O1 r6 = r8.d()
            if (r6 == 0) goto L128
            z1.Q r6 = r6.f34333a
            U0.d r6 = r6.c(r9)
            float r6 = r6.f21746b
            goto L129
        L128:
            r6 = r4
        L129:
            int r9 = java.lang.Float.floatToRawIntBits(r4)
            r17 = r4
            r11 = r5
            long r4 = (long) r9
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            r9 = r11
            r18 = r12
            long r11 = (long) r6
            long r4 = r4 << r18
            long r11 = r11 & r15
            long r4 = r4 | r11
            long r4 = r1.I(r4)
            long r4 = r4 & r15
            int r1 = (int) r4
            float r1 = java.lang.Float.intBitsToFloat(r1)
            goto L14f
        L148:
            r17 = r4
            r9 = r5
            r18 = r12
            r1 = r17
        L14f:
            b0.U0 r4 = r7.f67661d
            if (r4 == 0) goto L183
            m1.A r4 = r4.c()
            if (r4 == 0) goto L183
            b0.O1 r5 = r8.d()
            if (r5 == 0) goto L168
            z1.Q r5 = r5.f34333a
            U0.d r5 = r5.c(r10)
            float r5 = r5.f21746b
            goto L16a
        L168:
            r5 = r17
        L16a:
            int r6 = java.lang.Float.floatToRawIntBits(r17)
            long r10 = (long) r6
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r5 = (long) r5
            long r10 = r10 << r18
            long r5 = r5 & r15
            long r5 = r5 | r10
            long r4 = r4.I(r5)
            long r4 = r4 & r15
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            goto L185
        L183:
            r4 = r17
        L185:
            long r5 = r2 >> r18
            int r5 = (int) r5
            float r6 = java.lang.Float.intBitsToFloat(r5)
            long r10 = r13 >> r18
            int r10 = (int) r10
            float r11 = java.lang.Float.intBitsToFloat(r10)
            float r6 = java.lang.Math.min(r6, r11)
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r10 = java.lang.Float.intBitsToFloat(r10)
            float r5 = java.lang.Math.max(r5, r10)
            float r1 = java.lang.Math.min(r1, r4)
            long r2 = r2 & r15
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r3 = r13 & r15
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r2 = java.lang.Math.max(r2, r3)
            r3 = 25
            float r3 = (float) r3
            b0.k1 r4 = r8.f34390a
            O1.c r4 = r4.f34572g
            float r4 = r4.getDensity()
            float r4 = r4 * r3
            float r4 = r4 + r2
            U0.d r2 = new U0.d
            r2.<init>(r6, r1, r5, r4)
            goto L1ce
        L1cb:
            r9 = r5
            U0.d r2 = U0.d.f21744e
        L1ce:
            b0.U0 r1 = r7.f67661d
            if (r1 == 0) goto L1de
            m1.A r1 = r1.c()
            if (r1 != 0) goto L1d9
            goto L1de
        L1d9:
            U0.d r5 = p153h0.m.b(r2, r1, r0)
            goto L1df
        L1de:
            r5 = r9
        L1df:
            return r5
        L1e0:
            r0 = r19
            O1.c r0 = (O1.c) r0
            m0.i r7 = (p251m0.C5429i) r7
            I.c<U0.c, I.p> r0 = r7.f64709X
            java.lang.Object r0 = r0.d()
            U0.c r0 = (U0.c) r0
            return r0
        L1ef:
            r0 = r19
            com.apple.android.music.storeapi.model.BagConfig r0 = (com.apple.android.music.storeapi.model.BagConfig) r0
            int r2 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            if (r0 == 0) goto L1fb
            boolean r1 = r0.getConsumptionOnlyMode()
        L1fb:
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            Ck.I r7 = (Ck.I) r7
            r7.invoke(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L209:
            r9 = r5
            r0 = r19
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L22c
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r7 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r7
            q8.tb r0 = r7.f38934d
            if (r0 == 0) goto L226
            com.google.android.material.appbar.AppBarLayout r0 = r0.f73566b0
            java.lang.String r1 = "collapsingSearchAppBar"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.N1(r0, r6)
            goto L22c
        L226:
            java.lang.String r0 = "mBinding"
            kotlin.jvm.internal.l.m(r0)
            throw r9
        L22c:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L22f:
            r0 = r19
            J9.a r0 = (J9.a) r0
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r1 = 57
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r7 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r7
            r7.notifyActivityOfEvent(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L23f:
            r0 = r19
            android.net.Uri r0 = (android.net.Uri) r0
            java.lang.String r1 = "uri"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.android.music.social.lightidentity.a r7 = (com.apple.android.music.social.lightidentity.a) r7
            r7.f50290c = r6
            q8.i7 r1 = r7.f50289b
            if (r1 == 0) goto L257
            java.lang.String r0 = r0.toString()
            r1.o0(r0)
        L257:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
