package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4008b;

    public /* synthetic */ m(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4007a = r2
            r0.f4008b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r8 = this;
            r0 = 0
            java.lang.Object r1 = r8.f4008b
            int r8 = r8.f4007a
            switch(r8) {
                case 0: goto L13d;
                case 1: goto Lff;
                case 2: goto Lf3;
                case 3: goto Lea;
                case 4: goto Ld7;
                case 5: goto Lcd;
                case 6: goto Lc6;
                case 7: goto Lbf;
                case 8: goto Lb0;
                case 9: goto L9a;
                case 10: goto L93;
                case 11: goto L81;
                case 12: goto L77;
                case 13: goto L5f;
                case 14: goto L1f;
                case 15: goto L13;
                default: goto L8;
            }
        L8:
            z0.q0 r1 = (p506z0.InterfaceC6995q0) r1
            float r8 = r1.a()
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            return r8
        L13:
            p0.p0 r1 = (p311p0.p0) r1
            oi.a<kotlin.Unit> r8 = r1.f67664g
            if (r8 == 0) goto L1c
            r8.invoke()
        L1c:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L1f:
            ob.b r1 = (p301ob.b) r1
            com.apple.android.music.foothill.impl.b r8 = r1.f67245a
            S8.e r8 = S8.e.Daemon
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r8, r0)
            org.bytedeco.javacpp.IntPointer r0 = new org.bytedeco.javacpp.IntPointer
            r1 = 1
            int[] r2 = new int[]{r1}
            r0.<init>(r2)
            org.bytedeco.javacpp.IntPointer r2 = new org.bytedeco.javacpp.IntPointer
            int[] r3 = new int[]{r1}
            r2.<init>(r3)
            org.bytedeco.javacpp.IntPointer r3 = new org.bytedeco.javacpp.IntPointer
            int[] r1 = new int[]{r1}
            r3.<init>(r1)
            com.apple.android.music.foothill.javanative.FPDIInterface$Companion r1 = com.apple.android.music.foothill.javanative.FPDIInterface.f43123a
            int r8 = r8.a()
            int r8 = r1.FPDIGetVersion(r8, r0, r2, r3)
            H1.a.n(r8)
            r0.get()
            r2.get()
            r3.get()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L5f:
            o0.q r1 = (p290o0.q) r1
            r1.f66439b0 = r0
            o1.E r8 = p291o1.C5571k.g(r1)
            r8.Q()
            o1.E r8 = p291o1.C5571k.g(r1)
            r8.P()
            p291o1.C5583s.a(r1)
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        L77:
            la.d r1 = (p242la.C5328d) r1
            O.l r8 = r1.l
            r8.invoke()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L81:
            int r8 = com.apple.android.music.concerts.ConcertDetailsFragment.f42721g
            com.apple.android.music.common.views.b0 r8 = new com.apple.android.music.common.views.b0
            r0 = 2131364295(0x7f0a09c7, float:1.8348423E38)
            r8.<init>(r0)
            com.apple.android.music.concerts.ConcertDetailsFragment r1 = (com.apple.android.music.concerts.ConcertDetailsFragment) r1
            r1.onOptionsItemSelected(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L93:
            oi.a r1 = (p308oi.a) r1
            kotlin.Unit r8 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationView.j(r1)
            return r8
        L9a:
            int r8 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r1 = (com.apple.android.music.social.fragments.SocialProfileFragment) r1
            O4.w r2 = E1.M.g(r1)
            r4 = 0
            r7 = 14
            r3 = 2131364359(0x7f0a0a07, float:1.8348553E38)
            r5 = 0
            r6 = 0
            M9.p.p(r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lb0:
            int r8 = com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment.f49481b
            com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment r1 = (com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment) r1
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r8 = r1.s1()
            r0 = 0
            r8.setEditMode(r0)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lbf:
            com.apple.android.music.listennow.ListenNowEpoxyController r1 = (com.apple.android.music.listennow.ListenNowEpoxyController) r1
            kotlin.Unit r8 = com.apple.android.music.listennow.ListenNowEpoxyController.r(r1)
            return r8
        Lc6:
            com.apple.android.music.data.emoji.db.EmojiDatabase_Impl r1 = (com.apple.android.music.data.emoji.db.EmojiDatabase_Impl) r1
            com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl r8 = com.apple.android.music.data.emoji.db.EmojiDatabase_Impl.c(r1)
            return r8
        Lcd:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r8 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r1
            r1.I1()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Ld7:
            java.util.HashMap<java.lang.String, java.lang.String> r8 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r1
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r8 = r1.A1()
            z0.t0 r8 = r8.getFirstTrackArtwork()
            java.lang.Object r8 = r8.getValue()
            java.lang.String r8 = (java.lang.String) r8
            return r8
        Lea:
            db.b r1 = (p079db.b) r1
            java.lang.String r8 = r1.f56691b
            z0.C0 r8 = C4.f.h(r8)
            return r8
        Lf3:
            oi.l r1 = (p308oi.l) r1
            if (r1 == 0) goto Lfc
            Sb.P1 r8 = Sb.P1.Start
            r1.invoke(r8)
        Lfc:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lff:
            O.a1 r1 = (O.C1738a1) r1
            T0.I r8 = r1.f13938r0
            O0.i$c r1 = r8.g()
            boolean r1 = r1.f14366H
            if (r1 != 0) goto L10c
            goto L13c
        L10c:
            T0.G r1 = r8.H()
            T0.H r1 = (T0.H) r1
            boolean r2 = r1.e()
            if (r2 != 0) goto L119
            goto L13c
        L119:
            boolean r1 = r1.a()
            if (r1 == 0) goto L126
            T0.J r8 = (T0.J) r8
            U0.d r0 = r8.u2(r0)
            goto L13c
        L126:
            o1.q0 r1 = p291o1.C5571k.h(r8)
            T0.r r1 = r1.getFocusOwner()
            T0.J r1 = r1.f()
            if (r1 == 0) goto L13c
            o1.d0 r8 = p291o1.C5571k.f(r8)
            U0.d r0 = r1.u2(r8)
        L13c:
            return r0
        L13d:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r1 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel) r1
            Qj.j0 r8 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.m(r1)
            return r8
    }
}
