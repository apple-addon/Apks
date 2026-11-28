package O;

/* JADX INFO: renamed from: O.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1740b0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13953c;

    public /* synthetic */ C1740b0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f13951a = r2
            r0.f13952b = r1
            r0.f13953c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r0 = 1
            r1 = 0
            r2 = -1
            java.lang.Object r3 = r8.f13953c
            java.lang.Object r4 = r8.f13952b
            int r8 = r8.f13951a
            switch(r8) {
                case 0: goto L1c7;
                case 1: goto L1b4;
                case 2: goto Lfa;
                case 3: goto L38;
                default: goto Lc;
            }
        Lc:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            int r8 = com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment.f50059b
            boolean r8 = r9.booleanValue()
            if (r8 == 0) goto L35
            android.view.View r4 = (android.view.View) r4
            android.content.Context r8 = W7.d.f24797a
            android.content.res.Resources r8 = r4.getResources()
            r9 = 2132019075(0x7f140783, float:1.9676475E38)
            java.lang.CharSequence r8 = r8.getText(r9)
            com.google.android.material.snackbar.Snackbar r8 = W7.d.c(r4, r8, r2)
            r8.l()
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r3 = (com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment) r3
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r8 = r3.r1()
            r8.onActionFailureShown()
        L35:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L38:
            z0.S r9 = (p506z0.S) r9
            int r8 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
            java.lang.String r8 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r9, r8)
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object r8 = r3.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r4
            r9 = 0
            java.lang.String r3 = "0"
            if (r8 != 0) goto Lca
            boolean r8 = p202ja.C5107c.c()
            if (r8 == 0) goto L5b
            goto Lca
        L5b:
            android.view.View r8 = r4.f38641y
            java.lang.String r5 = "classicalPrestoTooltipViewLayout"
            if (r8 == 0) goto Lc6
            int r8 = r8.getVisibility()
            if (r8 == 0) goto Lca
            android.view.View r8 = r4.f38641y
            if (r8 == 0) goto Lc2
            r8.setVisibility(r1)
            N8.d r8 = r4.impressionLogger
            java.lang.String r5 = p220k7.f.f61884a
            N8.c r8 = r8.e(r5)
            if (r8 != 0) goto Lbc
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r0)
            N8.c r0 = new N8.c
            r0.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r0.f13212a = r5
            r0.f13213b = r1
            java.lang.String r7 = "bubbleTip"
            r0.f13214c = r7
            r0.f13215d = r9
            r0.f13216e = r2
            r0.f13217f = r8
            r0.f13218g = r9
            r0.f13220i = r9
            r0.f13221j = r9
            r0.f13224n = r5
            r0.f13225o = r9
            r0.f13222k = r6
            r0.f13226p = r9
            r0.f13227q = r9
            r0.f13228r = r1
            r0.f13229s = r1
            r0.l = r9
            r0.f13223m = r9
            r0.f13219h = r9
            r0.f13230t = r9
            N8.d r8 = r4.impressionLogger
            r8.h(r0, r3)
            goto Lca
        Lbc:
            N8.d r8 = r4.impressionLogger
            r8.b(r5)
            goto Lca
        Lc2:
            kotlin.jvm.internal.l.m(r5)
            throw r9
        Lc6:
            kotlin.jvm.internal.l.m(r5)
            throw r9
        Lca:
            N8.q r8 = r4.f38620L
            java.lang.String r0 = "metricProvider"
            if (r8 == 0) goto Lf6
            N8.d r8 = r8.getMetricImpressionLogger()
            if (r8 == 0) goto Ldd
            N8.c r1 = p220k7.f.a()
            r8.h(r1, r3)
        Ldd:
            N8.q r8 = r4.f38620L
            if (r8 == 0) goto Lf2
            N8.d r8 = r8.getMetricImpressionLogger()
            if (r8 == 0) goto Lec
            java.lang.String r9 = "OpenInAppleClassical"
            r8.b(r9)
        Lec:
            com.apple.android.music.collection.mediaapi.fragment.n r8 = new com.apple.android.music.collection.mediaapi.fragment.n
            r8.<init>()
            return r8
        Lf2:
            kotlin.jvm.internal.l.m(r0)
            throw r9
        Lf6:
            kotlin.jvm.internal.l.m(r0)
            throw r9
        Lfa:
            android.content.Context r9 = (android.content.Context) r9
            int r8 = com.apple.android.music.ui.fragment.WebViewFragment.f50643a
            java.lang.String r8 = "context"
            kotlin.jvm.internal.l.g(r9, r8)
            android.webkit.WebView r8 = new android.webkit.WebView
            r8.<init>(r9)
            android.view.ViewGroup$LayoutParams r9 = new android.view.ViewGroup$LayoutParams
            r9.<init>(r2, r2)
            r8.setLayoutParams(r9)
            com.apple.android.music.ui.fragment.WebViewFragment$a r4 = (com.apple.android.music.ui.fragment.WebViewFragment.a) r4
            r8.setWebViewClient(r4)
            android.webkit.WebSettings r9 = r8.getSettings()
            r9.setJavaScriptEnabled(r0)
            android.webkit.WebSettings r9 = r8.getSettings()
            r9.setDomStorageEnabled(r0)
            android.webkit.WebSettings r9 = r8.getSettings()
            r9.setAllowFileAccess(r1)
            android.webkit.WebSettings r9 = r8.getSettings()
            r9.setAllowContentAccess(r1)
            D5.g$a r9 = D5.g.f2667a
            java.util.HashSet r9 = D5.a.f2660c
            java.util.Set r9 = java.util.Collections.unmodifiableSet(r9)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.Iterator r9 = r9.iterator()
        L142:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L15e
            java.lang.Object r2 = r9.next()
            D5.d r2 = (D5.d) r2
            java.lang.String r4 = r2.b()
            java.lang.String r5 = "ALGORITHMIC_DARKENING"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L142
            r1.add(r2)
            goto L142
        L15e:
            boolean r9 = r1.isEmpty()
            if (r9 != 0) goto L1ac
            java.util.Iterator r9 = r1.iterator()
        L168:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L1a4
            java.lang.Object r1 = r9.next()
            D5.d r1 = (D5.d) r1
            boolean r1 = r1.a()
            if (r1 == 0) goto L168
            android.webkit.WebSettings r9 = r8.getSettings()
            D5.g$a r1 = D5.g.f2667a
            boolean r1 = r1.d()
            if (r1 == 0) goto L19c
            ae.n r1 = D5.h.a.f2668a
            java.lang.Object r1 = r1.f29070a
            org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface r1 = (org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface) r1
            java.lang.reflect.InvocationHandler r9 = r1.convertSettings(r9)
            java.lang.Class<org.chromium.support_lib_boundary.WebSettingsBoundaryInterface> r1 = org.chromium.support_lib_boundary.WebSettingsBoundaryInterface.class
            java.lang.Object r9 = yk.a.a(r1, r9)
            org.chromium.support_lib_boundary.WebSettingsBoundaryInterface r9 = (org.chromium.support_lib_boundary.WebSettingsBoundaryInterface) r9
            r9.setAlgorithmicDarkeningAllowed(r0)
            goto L1a4
        L19c:
            java.lang.UnsupportedOperationException r8 = new java.lang.UnsupportedOperationException
            java.lang.String r9 = "This method is not supported by the current version of the framework and the current WebView APK"
            r8.<init>(r9)
            throw r8
        L1a4:
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L1ab
            r8.loadUrl(r3)
        L1ab:
            return r8
        L1ac:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            java.lang.String r9 = "Unknown feature ALGORITHMIC_DARKENING"
            r8.<init>(r9)
            throw r8
        L1b4:
            o5.a r9 = (p295o5.a) r9
            java.lang.String r8 = "_connection"
            kotlin.jvm.internal.l.g(r9, r8)
            U5.q r4 = (U5.C2443q) r4
            U5.q$a r8 = r4.f22154b
            U5.m r3 = (U5.C2439m) r3
            r8.insert(r9, r3)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1c7:
            O.F$b r9 = (O.F.b) r9
            long r8 = r9.f13740a
            O.d0 r3 = (O.C1745d0) r3
            boolean r0 = r3.f13973p0
            if (r0 == 0) goto L1d8
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
        L1d3:
            long r8 = U0.c.g(r8, r0)
            goto L1db
        L1d8:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L1d3
        L1db:
            O.D0 r0 = r3.f13969l0
            O.a0$a r1 = O.C1737a0.f13929a
            O.D0 r1 = O.D0.Vertical
            if (r0 != r1) goto L1ef
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r0
        L1e9:
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            goto L1f3
        L1ef:
            r0 = 32
            long r8 = r8 >> r0
            goto L1e9
        L1f3:
            O.X r4 = (O.X) r4
            r4.a(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
