package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f11325b;

    public /* synthetic */ g(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f11324a = r2
            r0.f11325b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            r0 = 1
            java.lang.Object r1 = r9.f11325b
            int r9 = r9.f11324a
            switch(r9) {
                case 0: goto L182;
                case 1: goto L171;
                case 2: goto L162;
                case 3: goto L137;
                case 4: goto L12e;
                case 5: goto L125;
                case 6: goto L115;
                case 7: goto L8c;
                case 8: goto L83;
                default: goto L8;
            }
        L8:
            U.E r10 = (U.E) r10
            java.lang.String r9 = "$this$LazyColumn"
            kotlin.jvm.internal.l.g(r10, r9)
            com.apple.android.music.widget.charts.a r1 = (com.apple.android.music.widget.charts.a) r1
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r9 = r1.g1()
            java.util.List r9 = r9.getChartSections()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
            r2 = 0
        L20:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L80
            java.lang.Object r3 = r9.next()
            int r4 = r2 + 1
            if (r2 < 0) goto L7b
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$a r3 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.a) r3
            if (r2 <= 0) goto L3e
            java.lang.String r5 = "spacer_"
            java.lang.String r5 = F9.c.a(r2, r5)
            H0.h r6 = p281nc.n.f65852a
            r7 = 2
            U.E.f(r10, r5, r6, r7)
        L3e:
            java.lang.String r5 = "header_"
            java.lang.String r5 = F9.c.a(r2, r5)
            com.apple.android.music.widget.charts.a$b r6 = new com.apple.android.music.widget.charts.a$b
            r6.<init>(r3, r1)
            H0.h r7 = new H0.h
            r8 = -1028548841(0xffffffffc2b19717, float:-88.7951)
            r7.<init>(r8, r6, r0)
            r10.e(r5, r7)
            java.util.ArrayList r5 = r3.f51591c
            com.apple.mediaservices.amsuikit.pageview.controls.j r6 = new com.apple.mediaservices.amsuikit.pageview.controls.j
            r6.<init>(r2, r0)
            int r2 = r5.size()
            com.apple.android.music.widget.charts.a$d r7 = new com.apple.android.music.widget.charts.a$d
            r7.<init>(r6, r5)
            com.apple.android.music.widget.charts.a$e r6 = new com.apple.android.music.widget.charts.a$e
            r6.<init>(r5)
            com.apple.android.music.widget.charts.a$f r8 = new com.apple.android.music.widget.charts.a$f
            r8.<init>(r5, r3, r1)
            H0.h r3 = new H0.h
            r5 = 2039820996(0x799532c4, float:9.683524E34)
            r3.<init>(r5, r8, r0)
            r10.b(r2, r7, r6, r3)
            r2 = r4
            goto L20
        L7b:
            p042bi.o.z()
            r9 = 0
            throw r9
        L80:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L83:
            com.apple.android.music.profiles2.ArtistViewModel r1 = (com.apple.android.music.profiles2.ArtistViewModel) r1
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            kotlin.Unit r9 = com.apple.android.music.profiles2.ArtistViewModel.h(r1, r10)
            return r9
        L8c:
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            int r0 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            hi.a r0 = com.apple.android.music.player.O.a()     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r9 = r0.get(r9)     // Catch: java.lang.Throwable -> L9f
            com.apple.android.music.player.O r9 = (com.apple.android.music.player.O) r9     // Catch: java.lang.Throwable -> L9f
            goto La5
        L9f:
            r0 = move-exception
            r9 = r0
            ai.q$a r9 = p020ai.r.a(r9)
        La5:
            com.apple.android.music.player.O r0 = com.apple.android.music.player.O.LYRICS
            boolean r2 = r9 instanceof ai.q.a
            if (r2 == 0) goto Lac
            r9 = r0
        Lac:
            com.apple.android.music.player.O r9 = (com.apple.android.music.player.O) r9
            p202ja.C5120i0.k(r9)
            com.apple.android.music.settings2.fragment.SettingsFragment r1 = (com.apple.android.music.settings2.fragment.SettingsFragment) r1
            O4.w r2 = E1.M.g(r1)
            r9 = 2132019575(0x7f140977, float:1.9677489E38)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r0 = "title"
            r3.<init>(r0, r9)
            int r9 = p202ja.C5120i0.f60843j
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r0 = "default_value"
            r4.<init>(r0, r9)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r9 = "selected_value"
            r5.<init>(r9, r10)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r9 = "preference_key"
            java.lang.String r10 = "key_player_lyrics_larger_text_option_int"
            r6.<init>(r9, r10)
            com.apple.android.music.settings2.model.SettingsViewModel r9 = r1.t1()
            Sa.Q[] r9 = r9.getLyricsOptions()
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r10 = "entries"
            r7.<init>(r10, r9)
            r9 = 2132019576(0x7f140978, float:1.967749E38)
            java.lang.String r9 = r1.getString(r9)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r10 = "preference_description"
            r8.<init>(r10, r9)
            kotlin.Pair[] r9 = new kotlin.Pair[]{r3, r4, r5, r6, r7, r8}
            android.os.Bundle r4 = p352r2.c.a(r9)
            O4.L r5 = r1.f49502d
            r6 = 0
            r3 = 2131364285(0x7f0a09bd, float:1.8348403E38)
            r7 = 8
            M9.p.p(r2, r3, r4, r5, r6, r7)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L115:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r10.booleanValue()
            if (r9 == 0) goto L122
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog r1 = (com.apple.android.music.settings.fragment.GiftCardRedeemDialog) r1
            r1.dismiss()
        L122:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L125:
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r1 = (com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl) r1
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            com.apple.android.medialibrary.results.n r9 = com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl.a(r1, r10)
            return r9
        L12e:
            com.apple.android.music.common.fragment.MusicContentFragment r1 = (com.apple.android.music.common.fragment.MusicContentFragment) r1
            java.lang.Integer r10 = (java.lang.Integer) r10
            kotlin.Unit r9 = com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1.a(r1, r10)
            return r9
        L137:
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment.f38698c
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment) r1
            r1.getClass()
            if (r10 != 0) goto L143
            goto L14d
        L143:
            int r9 = r10.intValue()
            if (r9 != r0) goto L14d
            r1.showLoader(r0)
            goto L15f
        L14d:
            if (r10 != 0) goto L150
            goto L15f
        L150:
            int r9 = r10.intValue()
            r10 = 8
            if (r9 != r10) goto L15f
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r9 = r1.r1()
            r9.getCollaboratorsListReadOnly()
        L15f:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L162:
            z1.Q r10 = (p507z1.Q) r10
            java.lang.String r9 = "it"
            kotlin.jvm.internal.l.g(r10, r9)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r10)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L171:
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            com.apple.android.music.settings2.model.b$b r1 = (com.apple.android.music.settings2.model.b.AbstractC0601b) r1
            com.apple.android.music.settings2.model.b$b$d r1 = (com.apple.android.music.settings2.model.b.AbstractC0601b.d) r1
            kotlin.jvm.internal.k r9 = r1.f49972g
            r9.invoke(r10)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L182:
            L0.l r1 = (L0.l) r1
            L0.n r9 = r1.f11341c
            if (r9 == 0) goto L18c
            boolean r0 = r9.a(r10)
        L18c:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            return r9
    }
}
