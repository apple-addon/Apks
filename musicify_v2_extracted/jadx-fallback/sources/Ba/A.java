package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class A implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f984b;

    public /* synthetic */ A(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f983a = r2
            r0.f984b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r9.f984b
            int r9 = r9.f983a
            switch(r9) {
                case 0: goto Lff;
                case 1: goto La2;
                case 2: goto L91;
                case 3: goto L87;
                case 4: goto L74;
                case 5: goto L66;
                case 6: goto L4f;
                case 7: goto L45;
                case 8: goto L34;
                case 9: goto L2d;
                default: goto L9;
            }
        L9:
            m0.q r2 = (p251m0.q) r2
            l0.m1 r9 = r2.f64740a
            b0.b1 r2 = r9.f63326b
            n0.c r3 = p270n0.c.MergeIfPossible
            k0.e r9 = r9.f63325a
            k0.a r4 = r9.f61749b
            l0.n r4 = r4.a()
            r4.b()
            k0.a r4 = r9.f61749b
            l0.E0 r5 = r4.f61730b
            int r5 = r5.length()
            Re.M.g(r4, r1, r5)
            p213k0.e.a(r9, r2, r0, r3)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L2d:
            com.apple.android.music.songcredits.SongCreditsEpoxyController r2 = (com.apple.android.music.songcredits.SongCreditsEpoxyController) r2
            fb.f r9 = com.apple.android.music.songcredits.SongCreditsEpoxyController.a(r2)
            return r9
        L34:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "unblockProfile failed for profileId="
            r9.<init>(r0)
            java.lang.String r2 = (java.lang.String) r2
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            return r9
        L45:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L4f:
            int r9 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            com.apple.android.music.settings2.fragment.SettingsFragment r2 = (com.apple.android.music.settings2.fragment.SettingsFragment) r2
            O4.w r3 = E1.M.g(r2)
            O4.L r6 = r2.f49502d
            r7 = 0
            r4 = 2131364291(0x7f0a09c3, float:1.8348415E38)
            r5 = 0
            r8 = 10
            M9.p.p(r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L66:
            int r9 = com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.f48920u0
            ic.a r9 = new ic.a
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r2 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r2
            androidx.fragment.app.t r0 = r2.getActivity()
            r9.<init>(r0)
            return r9
        L74:
            int r9 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
            android.os.Handler r9 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r9.<init>(r0)
            com.apple.android.music.player2.FullScreenVideoActivity$k r0 = new com.apple.android.music.player2.FullScreenVideoActivity$k
            com.apple.android.music.player2.FullScreenVideoActivity r2 = (com.apple.android.music.player2.FullScreenVideoActivity) r2
            r0.<init>(r2, r9)
            return r0
        L87:
            int r9 = p033b9.AbstractC3109x.f35576j
            b9.x r2 = (p033b9.AbstractC3109x) r2
            r2.x1()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L91:
            K.p1 r2 = (K.p1) r2
            z0.A0 r9 = r2.f9759a
            int r9 = r9.p()
            if (r9 <= 0) goto L9c
            goto L9d
        L9c:
            r0 = r1
        L9d:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            return r9
        La2:
            G5.g r2 = (G5.g) r2
            java.lang.ClassLoader r9 = r2.f5035a
            java.lang.String r3 = "androidx.window.extensions.layout.SupportedWindowFeatures"
            java.lang.Class r9 = r9.loadClass(r3)
            java.lang.String r3 = "loadClass(...)"
            kotlin.jvm.internal.l.f(r9, r3)
            java.lang.Class[] r4 = new java.lang.Class[r1]
            java.lang.String r5 = "getDisplayFoldFeatures"
            java.lang.reflect.Method r9 = r9.getMethod(r5, r4)
            java.lang.reflect.Type r4 = r9.getGenericReturnType()
            java.lang.String r5 = "null cannot be cast to non-null type java.lang.reflect.ParameterizedType"
            kotlin.jvm.internal.l.e(r4, r5)
            java.lang.reflect.ParameterizedType r4 = (java.lang.reflect.ParameterizedType) r4
            java.lang.reflect.Type[] r4 = r4.getActualTypeArguments()
            r4 = r4[r1]
            java.lang.String r5 = "null cannot be cast to non-null type java.lang.Class<*>"
            kotlin.jvm.internal.l.e(r4, r5)
            java.lang.Class r4 = (java.lang.Class) r4
            int r5 = r9.getModifiers()
            boolean r5 = java.lang.reflect.Modifier.isPublic(r5)
            if (r5 == 0) goto Lf9
            java.lang.Class<java.util.List> r5 = java.util.List.class
            java.lang.Class r9 = r9.getReturnType()
            boolean r9 = r9.equals(r5)
            if (r9 == 0) goto Lf9
            java.lang.ClassLoader r9 = r2.f5035a
            java.lang.String r2 = "androidx.window.extensions.layout.DisplayFoldFeature"
            java.lang.Class r9 = r9.loadClass(r2)
            kotlin.jvm.internal.l.f(r9, r3)
            boolean r9 = r4.equals(r9)
            if (r9 == 0) goto Lf9
            goto Lfa
        Lf9:
            r0 = r1
        Lfa:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            return r9
        Lff:
            Ba.C$d r2 = (Ba.C.d) r2
            oi.l<m1.A, kotlin.Unit> r9 = r2.f1005d
            if (r9 == 0) goto L109
            r0 = 0
            r9.invoke(r0)
        L109:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
