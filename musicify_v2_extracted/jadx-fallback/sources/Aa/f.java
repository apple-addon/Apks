package Aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f388b;

    public /* synthetic */ f(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f387a = r2
            r0.f388b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r9.f388b
            int r9 = r9.f387a
            switch(r9) {
                case 0: goto L1fc;
                case 1: goto L183;
                case 2: goto L16c;
                case 3: goto L156;
                case 4: goto Ld5;
                case 5: goto Lb1;
                case 6: goto La9;
                case 7: goto L9f;
                case 8: goto L88;
                case 9: goto L74;
                case 10: goto L6a;
                case 11: goto L59;
                case 12: goto L52;
                case 13: goto L4a;
                case 14: goto L36;
                case 15: goto L2e;
                case 16: goto L14;
                default: goto L9;
            }
        L9:
            java.util.List r2 = (java.util.List) r2
            int r9 = r2.size()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            return r9
        L14:
            w0.M4 r2 = (p446w0.M4) r2
            z0.C0 r9 = r2.f78396n
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L2b
            oi.a<kotlin.Unit> r9 = r2.f78385b
            if (r9 == 0) goto L2b
            r9.invoke()
        L2b:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L2e:
            q0.E0 r2 = (p331q0.E0) r2
            r2.dismiss()
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L36:
            m0.q r2 = (p251m0.q) r2
            z0.C0 r9 = r2.f64759u
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            r9 = r9 ^ r0
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            return r9
        L4a:
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L52:
            com.apple.android.music.songcredits.SongCreditsEpoxyController r2 = (com.apple.android.music.songcredits.SongCreditsEpoxyController) r2
            com.apple.android.music.common.t0 r9 = com.apple.android.music.songcredits.SongCreditsEpoxyController.f(r2)
            return r9
        L59:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "toggleFollow failed for profileId="
            r9.<init>(r0)
            java.lang.String r2 = (java.lang.String) r2
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            return r9
        L6a:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L74:
            com.apple.android.music.social.fragments.SocialProfileRoomFragment r2 = (com.apple.android.music.social.fragments.SocialProfileRoomFragment) r2
            androidx.fragment.app.t r9 = r2.getActivity()
            if (r9 == 0) goto L85
            e.y r9 = r9.m0()
            if (r9 == 0) goto L85
            r9.d()
        L85:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L88:
            int r9 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            com.apple.android.music.settings2.fragment.SettingsFragment r2 = (com.apple.android.music.settings2.fragment.SettingsFragment) r2
            O4.w r3 = E1.M.g(r2)
            O4.L r6 = r2.f49502d
            r7 = 0
            r4 = 2131364279(0x7f0a09b7, float:1.834839E38)
            r5 = 0
            r8 = 10
            M9.p.p(r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L9f:
            int r9 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
            com.apple.android.music.player2.FullScreenVideoActivity$f r9 = new com.apple.android.music.player2.FullScreenVideoActivity$f
            com.apple.android.music.player2.FullScreenVideoActivity r2 = (com.apple.android.music.player2.FullScreenVideoActivity) r2
            r9.<init>(r2)
            return r9
        La9:
            com.apple.android.music.common.fragment.MusicContentFragment r2 = (com.apple.android.music.common.fragment.MusicContentFragment) r2
            r2.n1()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lb1:
            int r9 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r2
            android.view.View r9 = r2.getView()
            if (r9 != 0) goto Lbe
            kotlin.Unit r9 = kotlin.Unit.f62964a
            goto Ld4
        Lbe:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r0 = r2.y1()
            com.apple.android.music.mediaapi.models.Album r0 = r0.getCurrentAlbum()
            if (r0 != 0) goto Lcb
            kotlin.Unit r9 = kotlin.Unit.f62964a
            goto Ld4
        Lcb:
            com.apple.android.music.common.t0 r1 = r2.getViewController()
            r1.A(r0, r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
        Ld4:
            return r9
        Ld5:
            java.util.HashMap<java.lang.String, java.lang.String> r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r2
            r9 = 2131361920(0x7f0a0080, float:1.8343606E38)
            O4.w r3 = E1.M.g(r2)     // Catch: java.lang.IllegalArgumentException -> Le6
            R4.m r3 = r3.f14735b     // Catch: java.lang.IllegalArgumentException -> Le6
            r3.e(r9)     // Catch: java.lang.IllegalArgumentException -> Le6
            goto Le7
        Le6:
            r0 = r1
        Le7:
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r3 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            if (r0 == 0) goto L126
            O4.w r0 = E1.M.g(r2)
            R4.m r0 = r0.f14735b
            O4.s r9 = r0.e(r9)
            G5.d r0 = new G5.d
            r4 = 2
            r0.<init>(r9, r4)
            ai.m r9 = p020ai.m.NONE
            com.apple.android.music.collection.mediaapi.fragment.z0 r4 = new com.apple.android.music.collection.mediaapi.fragment.z0
            r4.<init>(r0)
            ai.k r9 = p020ai.l.a(r9, r4)
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r0.b(r3)
            com.apple.android.music.collection.mediaapi.fragment.A0 r3 = new com.apple.android.music.collection.mediaapi.fragment.A0
            r3.<init>(r9, r1)
            com.apple.android.music.collection.mediaapi.fragment.B0 r1 = new com.apple.android.music.collection.mediaapi.fragment.B0
            r1.<init>(r9)
            com.apple.android.music.collection.mediaapi.fragment.C0 r4 = new com.apple.android.music.collection.mediaapi.fragment.C0
            r4.<init>(r2, r9)
            androidx.lifecycle.d0 r9 = androidx.fragment.app.a0.a(r2, r0, r3, r1, r4)
            java.lang.Object r9 = r9.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r9
            goto L155
        L126:
            com.apple.android.music.collection.mediaapi.fragment.D0 r9 = new com.apple.android.music.collection.mediaapi.fragment.D0
            r9.<init>(r2, r1)
            ai.m r0 = p020ai.m.NONE
            com.apple.android.music.collection.mediaapi.fragment.E0 r4 = new com.apple.android.music.collection.mediaapi.fragment.E0
            r4.<init>(r9, r1)
            ai.k r9 = p020ai.l.a(r0, r4)
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r0.b(r3)
            com.apple.android.music.collection.mediaapi.fragment.F0 r1 = new com.apple.android.music.collection.mediaapi.fragment.F0
            r1.<init>(r9)
            com.apple.android.music.collection.mediaapi.fragment.G0 r3 = new com.apple.android.music.collection.mediaapi.fragment.G0
            r3.<init>(r9)
            com.apple.android.music.collection.mediaapi.fragment.H0 r4 = new com.apple.android.music.collection.mediaapi.fragment.H0
            r4.<init>(r2, r9)
            androidx.lifecycle.d0 r9 = androidx.fragment.app.a0.a(r2, r0, r1, r3, r4)
            java.lang.Object r9 = r9.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r9
        L155:
            return r9
        L156:
            int r9 = com.apple.android.music.icloud2.fragment.ChildAccountCreationStartFragment.f43359e
            com.apple.android.music.icloud2.fragment.ChildAccountCreationStartFragment r2 = (com.apple.android.music.icloud2.fragment.ChildAccountCreationStartFragment) r2
            O4.w r3 = E1.M.g(r2)
            r6 = 0
            r7 = 0
            r4 = 2131362754(0x7f0a03c2, float:1.8345298E38)
            r5 = 0
            r8 = 14
            M9.p.p(r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L16c:
            K.p1 r2 = (K.p1) r2
            z0.A0 r9 = r2.f9759a
            int r9 = r9.p()
            z0.A0 r2 = r2.f9763e
            int r2 = r2.p()
            if (r9 >= r2) goto L17d
            goto L17e
        L17d:
            r0 = r1
        L17e:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            return r9
        L183:
            G5.g r2 = (G5.g) r2
            java.lang.ClassLoader r9 = r2.f5035a
            java.lang.String r2 = "androidx.window.extensions.layout.FoldingFeature"
            java.lang.Class r9 = r9.loadClass(r2)
            java.lang.String r2 = "loadClass(...)"
            kotlin.jvm.internal.l.f(r9, r2)
            java.lang.Class[] r2 = new java.lang.Class[r1]
            java.lang.String r3 = "getBounds"
            java.lang.reflect.Method r2 = r9.getMethod(r3, r2)
            java.lang.String r3 = "getType"
            java.lang.Class[] r4 = new java.lang.Class[r1]
            java.lang.reflect.Method r3 = r9.getMethod(r3, r4)
            java.lang.String r4 = "getState"
            java.lang.Class[] r5 = new java.lang.Class[r1]
            java.lang.reflect.Method r9 = r9.getMethod(r4, r5)
            kotlin.jvm.internal.l.d(r2)
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<android.graphics.Rect> r5 = android.graphics.Rect.class
            vi.d r5 = r4.b(r5)
            boolean r5 = D1.c.k(r2, r5)
            if (r5 == 0) goto L1f6
            int r2 = r2.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isPublic(r2)
            if (r2 == 0) goto L1f6
            kotlin.jvm.internal.l.d(r3)
            java.lang.Class r2 = java.lang.Integer.TYPE
            vi.d r5 = r4.b(r2)
            boolean r5 = D1.c.k(r3, r5)
            if (r5 == 0) goto L1f6
            int r3 = r3.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isPublic(r3)
            if (r3 == 0) goto L1f6
            kotlin.jvm.internal.l.d(r9)
            vi.d r2 = r4.b(r2)
            boolean r2 = D1.c.k(r9, r2)
            if (r2 == 0) goto L1f6
            int r9 = r9.getModifiers()
            boolean r9 = java.lang.reflect.Modifier.isPublic(r9)
            if (r9 == 0) goto L1f6
            goto L1f7
        L1f6:
            r0 = r1
        L1f7:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            return r9
        L1fc:
            com.apple.android.music.room2.PathRoomFragment r2 = (com.apple.android.music.room2.PathRoomFragment) r2
            Rb.z r9 = com.apple.android.music.room2.PathRoomFragment.z1(r2)
            return r9
    }
}
