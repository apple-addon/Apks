package Aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f369b;

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f368a = r2
            r0.f369b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            r0 = 0
            r1 = 0
            java.lang.Object r2 = r9.f369b
            int r9 = r9.f368a
            switch(r9) {
                case 0: goto L1ed;
                case 1: goto L1e0;
                case 2: goto L1d6;
                case 3: goto L1c3;
                case 4: goto L17f;
                case 5: goto L163;
                case 6: goto L154;
                case 7: goto L14b;
                case 8: goto Ld6;
                case 9: goto Lb6;
                case 10: goto L59;
                case 11: goto L3e;
                case 12: goto L35;
                case 13: goto L1c;
                case 14: goto L13;
                default: goto L9;
            }
        L9:
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            m0.q r2 = (p251m0.q) r2
            r2.d()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L13:
            com.apple.android.music.concerts.ConcertHubLocationViewModel r2 = (com.apple.android.music.concerts.ConcertHubLocationViewModel) r2
            android.location.Location r10 = (android.location.Location) r10
            kotlin.Unit r9 = com.apple.android.music.concerts.ConcertHubLocationViewModel.b(r2, r10)
            return r9
        L1c:
            gk.l r10 = (gk.l) r10
            java.lang.String r9 = "node"
            kotlin.jvm.internal.l.g(r10, r9)
            hk.e r2 = (hk.AbstractC5023e) r2
            java.lang.Object r9 = r2.f6668a
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            java.lang.Object r9 = p042bi.v.l0(r9)
            java.lang.String r9 = (java.lang.String) r9
            r2.F(r10, r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L35:
            z0.S r10 = (p506z0.S) r10
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r2 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r2
            z0.Q r9 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.e(r2, r10)
            return r9
        L3e:
            java.lang.Long r10 = (java.lang.Long) r10
            long r9 = r10.longValue()
            com.apple.android.music.ttml.javanative.model.LyricsLineVector r2 = (com.apple.android.music.ttml.javanative.model.LyricsLineVector) r2
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r9 = r2.get(r9)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r9 = r9.get()
            java.lang.String r9 = r9.getHtmlLineText()
            java.lang.String r10 = "\n"
            java.lang.String r9 = A.c.d(r9, r10)
            return r9
        L59:
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            int r9 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            com.apple.android.music.settings2.fragment.SettingsFragment r2 = (com.apple.android.music.settings2.fragment.SettingsFragment) r2
            O4.w r3 = E1.M.g(r2)
            r9 = 2132017805(0x7f14028d, float:1.9673899E38)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "title"
            r0.<init>(r1, r9)
            r9 = 200(0xc8, float:2.8E-43)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r4 = "default_value"
            r1.<init>(r4, r9)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r4 = "selected_value"
            r9.<init>(r4, r10)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r4 = "preference_key"
            java.lang.String r5 = "key_streaming_cache_size"
            r10.<init>(r4, r5)
            com.apple.android.music.settings2.model.SettingsViewModel r4 = r2.t1()
            Sa.Q[] r4 = r4.getPlaybackCacheOptions()
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "entries"
            r5.<init>(r6, r4)
            kotlin.Pair[] r9 = new kotlin.Pair[]{r0, r1, r9, r10, r5}
            android.os.Bundle r5 = p352r2.c.a(r9)
            O4.L r6 = r2.f49502d
            r7 = 0
            r4 = 2131364285(0x7f0a09bd, float:1.8348403E38)
            r8 = 8
            M9.p.p(r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lb6:
            android.view.View r10 = (android.view.View) r10
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r2 = (com.apple.android.music.player.fragment.PlayerLyricsViewFragment) r2
            q8.X4 r9 = r2.f46566l0
            com.apple.android.music.common.views.VocalAttenuationControl r9 = r9.f71518r0
            q8.eg r10 = r9.f42506e
            android.widget.ImageView r0 = r10.f72272Z
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Ld3
            android.widget.ImageView r10 = r10.f72272Z
            boolean r10 = r10.isActivated()
            if (r10 == 0) goto Ld3
            r9.r(r1)
        Ld3:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Ld6:
            java.util.SortedSet r10 = (java.util.SortedSet) r10
            java.lang.String r9 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r2 = (com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment) r2
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r9 = r2.h1()
            androidx.lifecycle.H r9 = r9.getSongInfoLiveResult()
            java.lang.Object r9 = r9.getValue()
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r9 = (com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr) r9
            if (r9 == 0) goto L148
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r9 = r9.get()
            if (r9 == 0) goto L148
            Dk.a r3 = r9.getAvailableTiming()
            if (r3 != 0) goto Lfa
            r3 = -1
            goto L102
        Lfa:
            int[] r4 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f.f40995a
            int r3 = r3.ordinal()
            r3 = r4[r3]
        L102:
            r4 = 1
            if (r3 == r4) goto L109
            r4 = 2
            if (r3 == r4) goto L109
            goto L148
        L109:
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsEpoxyController r3 = r2.f40982V
            if (r3 == 0) goto L110
            r3.setData(r9, r10)
        L110:
            q8.w5 r9 = r2.f40978M
            java.lang.String r3 = "mBinding"
            if (r9 == 0) goto L144
            int r4 = r10.size()
            r9.q0(r4)
            q8.w5 r9 = r2.f40978M
            if (r9 == 0) goto L140
            boolean r0 = r10.isEmpty()
            if (r0 == 0) goto L128
            goto L13c
        L128:
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsLineStateViewModel r0 = r2.h1()
            java.lang.Object r1 = r10.first()
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r10 = r10.last()
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r1 = r0.sumCharacterCount(r1, r10)
        L13c:
            r9.o0(r1)
            goto L148
        L140:
            kotlin.jvm.internal.l.m(r3)
            throw r0
        L144:
            kotlin.jvm.internal.l.m(r3)
            throw r0
        L148:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L14b:
            com.apple.android.music.common.BaseActivityFragment r2 = (com.apple.android.music.common.BaseActivityFragment) r2
            java.lang.Integer r10 = (java.lang.Integer) r10
            kotlin.Unit r9 = com.apple.android.music.common.BaseActivityFragment.j1(r2, r10)
            return r9
        L154:
            m1.A r10 = (p252m1.A) r10
            b0.U0 r2 = (p024b0.U0) r2
            b0.O1 r9 = r2.d()
            if (r9 == 0) goto L160
            r9.f34335c = r10
        L160:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L163:
            O1.l r10 = (O1.l) r10
            long r9 = r10.f14406a
            r0 = 32
            long r9 = r9 >> r0
            int r9 = (int) r9
            float r9 = (float) r9
            Wb.A r2 = (Wb.A) r2
            z0.z0 r10 = r2.f24847d
            float r0 = r10.a()
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 != 0) goto L179
            goto L17c
        L179:
            r10.o(r9)
        L17c:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L17f:
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            W.r0 r2 = (W.r0) r2
            vi.m r10 = r2.f24568L
            java.lang.Object r10 = r10.invoke()
            W.L r10 = (W.L) r10
            if (r9 < 0) goto L198
            int r1 = r10.getItemCount()
            if (r9 >= r1) goto L198
            goto L1b3
        L198:
            java.lang.String r1 = "Can't scroll to index "
            java.lang.String r3 = ", it is out of bounds [0, "
            java.lang.StringBuilder r1 = J3.C1334e.c(r9, r1, r3)
            int r10 = r10.getItemCount()
            r1.append(r10)
            r10 = 41
            r1.append(r10)
            java.lang.String r10 = r1.toString()
            R.d.a(r10)
        L1b3:
            Nj.G r10 = r2.f2()
            W.r0$a r1 = new W.r0$a
            r1.<init>(r2, r9, r0)
            r9 = 3
            Nj.C1699g.c(r10, r0, r0, r1, r9)
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L1c3:
            z1.Q r10 = (p507z1.Q) r10
            java.lang.String r9 = "layoutResult"
            kotlin.jvm.internal.l.g(r10, r9)
            z1.s r9 = r10.f86314b
            int r9 = r9.f86402f
            z0.r0 r2 = (p506z0.InterfaceC6996r0) r2
            r2.f(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L1d6:
            m1.y0$a r10 = (m1.y0.a) r10
            m1.y0 r2 = (p252m1.y0) r2
            m1.y0.a.i(r10, r2, r1, r1)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L1e0:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r10.booleanValue()
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel r2 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel) r2
            kotlin.Unit r9 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.d(r2, r9)
            return r9
        L1ed:
            com.apple.android.music.room2.PathRoomFragment r2 = (com.apple.android.music.room2.PathRoomFragment) r2
            z0.S r10 = (p506z0.S) r10
            z0.Q r9 = com.apple.android.music.room2.PathRoomFragment.x1(r2, r10)
            return r9
    }
}
