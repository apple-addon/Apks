package Sb;

/* JADX INFO: renamed from: Sb.p5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2263p5 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20388b;

    public /* synthetic */ C2263p5(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f20387a = r2
            r0.f20388b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 0
            r2 = 0
            r3 = 1
            r4 = 0
            int r5 = r6.f20387a
            switch(r5) {
                case 0: goto L183;
                case 1: goto L160;
                case 2: goto L126;
                case 3: goto L11b;
                case 4: goto L108;
                case 5: goto Lc5;
                case 6: goto Lb4;
                case 7: goto L67;
                case 8: goto L3d;
                default: goto Lb;
            }
        Lb:
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            java.lang.String r0 = "year"
            kotlin.jvm.internal.l.g(r7, r0)
            int r0 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            java.lang.Object r6 = r6.f20388b
            com.apple.android.music.replayinapp.ReplayInAppFragment r6 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r6
            com.apple.android.music.replayinapp.ReplayInAppViewModel r0 = r6.t1()
            r0.onYearSelected(r7)
            android.content.Context r6 = r6.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
            if (r7 == 0) goto L32
            java.lang.Integer r7 = r7.getYear()
            goto L33
        L32:
            r7 = r4
        L33:
            java.lang.String r7 = java.lang.String.valueOf(r7)
            com.apple.android.music.metrics.b.v(r6, r0, r1, r7, r4)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L3d:
            V0.M r7 = (V0.M) r7
            java.lang.Object r6 = r6.f20388b
            I.c r6 = (I.C1231c) r6
            java.lang.Object r6 = r6.d()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            float r2 = p446w0.N2.d(r7, r6)
            float r6 = p446w0.N2.e(r7, r6)
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 != 0) goto L5a
            goto L5c
        L5a:
            float r0 = r2 / r6
        L5c:
            r7.f1(r0)
            long r0 = p446w0.N2.f78431c
            r7.y0(r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L67:
            V0.M r7 = (V0.M) r7
            java.lang.Object r6 = r6.f20388b
            w0.n4 r6 = (p446w0.C6461n4) r6
            x0.v<w0.o4> r2 = r6.f79432d
            z0.z0 r2 = r2.f82718j
            float r2 = r2.a()
            x0.v<w0.o4> r6 = r6.f79432d
            x0.V r6 = r6.e()
            float r6 = r6.d()
            int r3 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r3 >= 0) goto L85
            float r6 = r6 - r2
            goto L86
        L85:
            r6 = r1
        L86:
            int r2 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r2 <= 0) goto La5
            long r2 = r7.c()
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r0 = (int) r2
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r0 = r0 + r6
            long r2 = r7.c()
            long r2 = r2 & r4
            int r6 = (int) r2
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r0 = r0 / r6
        La5:
            r7.f1(r0)
            r6 = 1056964608(0x3f000000, float:0.5)
            long r0 = V0.C2551q.a(r6, r1)
            r7.y0(r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lb4:
            X0.e r7 = (X0.e) r7
            java.lang.String r0 = "$this$record"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r6 = r6.f20388b
            X0.c r6 = (X0.c) r6
            r6.Z1()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lc5:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            int r0 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            java.lang.Object r6 = r6.f20388b
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r6 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r6
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.u1()
            r0.setForceCellularDataSaverEnabled(r7)
            if (r7 != 0) goto L105
            android.content.Context r6 = r6.getContext()
            if (r6 == 0) goto L105
            android.content.Context r6 = r6.getApplicationContext()
            if (r6 == 0) goto L105
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r7 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.u1()
            boolean r7 = r7.getUseCellularData(r6)
            if (r7 == 0) goto Lfe
            gc.d r7 = p144gc.d.d()
            r7.getClass()
            boolean r6 = p144gc.d.h(r6)
            if (r6 == 0) goto Lfe
            r2 = r3
        Lfe:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r6 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.u1()
            r6.setCellularDataSaverEnabled(r2)
        L105:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L108:
            androidx.databinding.ViewDataBinding r7 = (androidx.databinding.ViewDataBinding) r7
            java.lang.String r0 = "$this$splitIntoCharacters"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Object r6 = r6.f20388b
            com.apple.android.music.player.A r6 = (com.apple.android.music.player.A) r6
            r6.getClass()
            com.apple.android.music.common.views.CustomTextView r6 = com.apple.android.music.player.A.w0(r7)
            return r6
        L11b:
            java.lang.Object r6 = r6.f20388b
            com.apple.android.music.common.fragment.a r6 = (com.apple.android.music.common.fragment.C3464a) r6
            P9.a r7 = (P9.a) r7
            kotlin.Unit r6 = com.apple.android.music.common.fragment.C3464a.d1(r6, r7)
            return r6
        L126:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r6.f20388b
            com.apple.android.music.commerce.fragments.WelcomeUpsellFragment r6 = (com.apple.android.music.commerce.fragments.WelcomeUpsellFragment) r6
            if (r7 != 0) goto L140
            r6.showLoader(r2, r2)
            com.apple.android.music.common.views.CustomTextView r7 = r6.f40189f
            if (r7 == 0) goto L138
            r7.setEnabled(r3)
        L138:
            com.apple.android.music.common.views.CustomTextButton r6 = r6.f40190g
            if (r6 == 0) goto L15d
            r6.setEnabled(r3)
            goto L15d
        L140:
            java.lang.String r0 = "cip_code_engagementCheckInProgress"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L15a
            r6.showLoader(r3, r2)
            com.apple.android.music.common.views.CustomTextView r7 = r6.f40189f
            if (r7 == 0) goto L152
            r7.setEnabled(r2)
        L152:
            com.apple.android.music.common.views.CustomTextButton r6 = r6.f40190g
            if (r6 == 0) goto L15d
            r6.setEnabled(r2)
            goto L15d
        L15a:
            com.apple.android.music.commerce.fragments.AbstractC3382p.d1(r6, r3)
        L15d:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L160:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.booleanValue()
            java.lang.Object r6 = r6.f20388b
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r6 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r6
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r7 = r6.f38940g
            if (r7 == 0) goto L17d
            boolean r7 = r7.getHasNoSearchResults()
            if (r7 == 0) goto L17a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r6 = r6.B1()
            r6.refreshData()
        L17a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L17d:
            java.lang.String r6 = "playlistPageController"
            kotlin.jvm.internal.l.m(r6)
            throw r4
        L183:
            java.lang.Object r6 = r6.f20388b
            Sb.i5 r6 = (Sb.C2214i5) r6
            z0.S r7 = (p506z0.S) r7
            java.lang.String r0 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r7, r0)
            r6.getClass()
            android.os.Handler r7 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r7.<init>(r0)
            r6.f20227m = r7
            boolean r7 = r6.f20222g
            if (r7 == 0) goto L1a1
            goto L1b7
        L1a1:
            lh.b r7 = p248lh.b.b()     // Catch: java.lang.Exception -> L1b5
            boolean r7 = r7.e(r6)     // Catch: java.lang.Exception -> L1b5
            if (r7 != 0) goto L1b2
            lh.b r7 = p248lh.b.b()     // Catch: java.lang.Exception -> L1b5
            r7.j(r2, r6, r2)     // Catch: java.lang.Exception -> L1b5
        L1b2:
            r6.f20222g = r3     // Catch: java.lang.Exception -> L1b5
            goto L1b7
        L1b5:
            r6.f20222g = r2
        L1b7:
            Sb.l5 r7 = r6.f20221f
            if (r7 != 0) goto L1c2
            Sb.l5 r7 = new Sb.l5
            r7.<init>(r6)
            r6.f20221f = r7
        L1c2:
            com.apple.android.music.download.controller.a.u(r7)
            com.apple.android.music.download.controller.a.q(r7)
            Uj.d r7 = r6.f20224i
            if (r7 == 0) goto L1d3
            boolean r7 = Nj.H.g(r7)
            if (r7 != r3) goto L1d3
            goto L1f1
        L1d3:
            Xj.c r7 = Nj.Y.f13596a
            Oj.e r7 = Uj.q.f22955a
            Nj.L0 r0 = Gj.p.c()
            ei.e r7 = r7.plus(r0)
            Uj.d r7 = Nj.H.a(r7)
            r6.f20224i = r7
            Sb.o5 r0 = new Sb.o5
            r0.<init>(r6, r4)
            r1 = 3
            Nj.J0 r7 = Nj.C1699g.c(r7, r4, r4, r0, r1)
            r6.f20225j = r7
        L1f1:
            Sb.r5 r7 = new Sb.r5
            r7.<init>(r6)
            return r7
    }
}
