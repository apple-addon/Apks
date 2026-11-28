package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class K1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19599b;

    public /* synthetic */ K1(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f19598a = r2
            r0.f19599b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r11.f19599b
            int r11 = r11.f19598a
            switch(r11) {
                case 0: goto Lf9;
                case 1: goto Lec;
                case 2: goto Le0;
                case 3: goto Lcb;
                case 4: goto Lc2;
                case 5: goto Lb1;
                case 6: goto L8c;
                case 7: goto L75;
                case 8: goto L56;
                case 9: goto L4d;
                case 10: goto L3a;
                default: goto L9;
            }
        L9:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r11 = r12.booleanValue()
            o0.o r2 = (p290o0.o) r2
            o0.o$a r12 = r2.f66415g0
            if (r12 != 0) goto L16
            goto L35
        L16:
            oi.l<? super o0.o$a, kotlin.Unit> r0 = r2.f66411c0
            if (r0 == 0) goto L1d
            r0.invoke(r12)
        L1d:
            o0.o$a r12 = r2.f66415g0
            if (r12 == 0) goto L23
            r12.f66418c = r11
        L23:
            o1.E r11 = p291o1.C5571k.g(r2)
            r11.Q()
            o1.E r11 = p291o1.C5571k.g(r2)
            r11.P()
            p291o1.C5583s.a(r2)
            r0 = r1
        L35:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r0)
            return r11
        L3a:
            O1.l r12 = (O1.l) r12
            long r11 = r12.f14406a
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r0
            int r11 = (int) r11
            z0.r0 r2 = (p506z0.InterfaceC6996r0) r2
            r2.f(r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L4d:
            java.util.List r2 = (java.util.List) r2
            com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener r12 = (com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener) r12
            kotlin.Unit r11 = com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1.e(r2, r12)
            return r11
        L56:
            P9.a r12 = (P9.a) r12
            int r11 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            java.lang.String r11 = "appEvent"
            kotlin.jvm.internal.l.g(r12, r11)
            com.apple.android.music.viewmodel.e r11 = com.apple.android.music.viewmodel.e.SOCIAL_PROFILE_BLOCK_STATUS_CHANGED
            com.apple.android.music.viewmodel.e r12 = r12.f15327a
            if (r12 == r11) goto L69
            com.apple.android.music.viewmodel.e r11 = com.apple.android.music.viewmodel.e.SOCIAL_PROFILE_FOLLOWER_REMOVED
            if (r12 != r11) goto L72
        L69:
            com.apple.android.music.social.fragments.SocialProfileFragment r2 = (com.apple.android.music.social.fragments.SocialProfileFragment) r2
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r11 = r2.t1()
            r11.reload(r1)
        L72:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L75:
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            int r11 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.f48885o0
            if (r12 == 0) goto L7e
            r12.getPersistentId()
        L7e:
            if (r12 == 0) goto L89
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r2 = (com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment) r2
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r11 = r2.f48889i0
            if (r11 == 0) goto L89
            r11.onPersistentIdUpdated(r12)
        L89:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L8c:
            int[] r12 = (int[]) r12
            java.lang.String r11 = "gradientToUse"
            kotlin.jvm.internal.l.g(r12, r11)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            int r3 = r12.length
            r4 = r0
        L9a:
            if (r4 >= r3) goto Lb0
            r5 = r12[r4]
            r6 = r2
            com.apple.android.music.player.A r6 = (com.apple.android.music.player.A) r6
            int[] r6 = r6.f45834Y
            r6 = r6[r0]
            if (r5 == r6) goto Lae
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r11.add(r5)
        Lae:
            int r4 = r4 + r1
            goto L9a
        Lb0:
            return r11
        Lb1:
            android.view.View r12 = (android.view.View) r12
            int r11 = com.apple.android.music.common.MainActivity.f40503n1
            r11 = 2131361878(0x7f0a0056, float:1.834352E38)
            r12 = 0
            com.apple.android.music.common.MainActivity r2 = (com.apple.android.music.common.MainActivity) r2
            r0 = 6
            M9.p.d(r2, r11, r12, r0)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lc2:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r2
            androidx.paging.T r12 = (androidx.paging.T) r12
            kotlin.Unit r11 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.s1(r2, r12)
            return r11
        Lcb:
            java.lang.String r12 = (java.lang.String) r12
            java.util.HashMap<java.lang.String, java.lang.String> r11 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            java.lang.String r11 = "newVal"
            kotlin.jvm.internal.l.g(r12, r11)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r2
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r11 = r2.x1()
            r11.setTitleToShow(r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Le0:
            kotlin.Unit r12 = (kotlin.Unit) r12
            int r11 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r2
            r2.reload()
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lec:
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r11 = r12.intValue()
            U.t r2 = (U.t) r2
            U.A r11 = U.B.F(r2, r11)
            return r11
        Lf9:
            r0 = r12
            X0.e r0 = (X0.e) r0
            java.lang.String r11 = "$this$onDrawBehind"
            kotlin.jvm.internal.l.g(r0, r11)
            r1 = r2
            V0.Z r1 = (V0.Z) r1
            r8 = 0
            r9 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r10 = 126(0x7e, float:1.77E-43)
            X0.e.J1(r0, r1, r2, r4, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
