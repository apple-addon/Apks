package O4;

/* JADX INFO: renamed from: O4.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1810u implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14730b;

    public /* synthetic */ C1810u(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f14729a = r2
            r0.f14730b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r11 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r11.f14730b
            int r11 = r11.f14729a
            switch(r11) {
                case 0: goto Lbe;
                case 1: goto Lb2;
                case 2: goto L95;
                case 3: goto L8c;
                case 4: goto L7f;
                case 5: goto L70;
                case 6: goto L67;
                case 7: goto L5b;
                case 8: goto L43;
                case 9: goto L37;
                case 10: goto L2d;
                case 11: goto L18;
                default: goto L9;
            }
        L9:
            U.L r2 = (U.L) r2
            U.w r11 = r2.j()
            int r11 = r11.k()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            return r11
        L18:
            int r11 = com.apple.android.music.replayinapp.MilestoneFullScreenFragment.f48385c
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment r2 = (com.apple.android.music.replayinapp.MilestoneFullScreenFragment) r2
            r2.dismissAlertDialog()
            androidx.lifecycle.d0 r11 = r2.f48387b
            java.lang.Object r11 = r11.getValue()
            com.apple.android.music.replayinapp.ReplayShareViewModel r11 = (com.apple.android.music.replayinapp.ReplayShareViewModel) r11
            r11.cancelDownloading()
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L2d:
            p0.p0 r2 = (p311p0.p0) r2
            boolean r11 = r2.f67657C
            r11 = r11 ^ r1
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            return r11
        L37:
            la.v0 r2 = (p242la.C5382v0) r2
            oi.a<kotlin.Unit> r11 = r2.f64200i
            if (r11 == 0) goto L40
            r11.invoke()
        L40:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L43:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            r11 = r2
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            r8 = 0
            r9 = 0
            r0 = r11
            N8.q r0 = (N8.q) r0
            java.lang.String r3 = "Close"
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r10 = 1008(0x3f0, float:1.413E-42)
            com.apple.android.music.metrics.c.h(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L5b:
            r11 = r2
            com.apple.android.music.concerts.ArtistConcertRoomViewModel$b r0 = new com.apple.android.music.concerts.ArtistConcertRoomViewModel$b
            r2 = r11
            com.apple.android.music.concerts.ArtistConcertRoomFragment r2 = (com.apple.android.music.concerts.ArtistConcertRoomFragment) r2
            java.lang.String r11 = r2.f42702c
            r0.<init>(r11)
            return r0
        L67:
            r11 = r2
            r2 = r11
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r11 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.b(r2)
            return r11
        L70:
            r11 = r2
            int r2 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            r2 = r11
            com.apple.android.music.social.fragments.SocialProfileFragment r2 = (com.apple.android.music.social.fragments.SocialProfileFragment) r2
            Yb.f.dismissModalBottomSheet$default(r2, r0, r1, r0)
            r2.u1()
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L7f:
            r11 = r2
            r2 = r11
            com.apple.android.music.library2.LibraryTabbedContentFragment r2 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r2
            boolean r11 = com.apple.android.music.library2.LibraryTabbedContentFragment.s1(r2)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            return r11
        L8c:
            r11 = r2
            r2 = r11
            com.apple.android.music.data.emoji.db.EmojiDatabase_Impl r2 = (com.apple.android.music.data.emoji.db.EmojiDatabase_Impl) r2
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r11 = com.apple.android.music.data.emoji.db.EmojiDatabase_Impl.e(r2)
            return r11
        L95:
            r11 = r2
            r2 = r11
            com.apple.android.music.common.fragment.MusicContentFragment r2 = (com.apple.android.music.common.fragment.MusicContentFragment) r2
            androidx.fragment.app.t r11 = r2.getActivity()
            boolean r1 = r11 instanceof com.apple.android.music.common.MainActivity
            if (r1 == 0) goto La4
            r0 = r11
            com.apple.android.music.common.MainActivity r0 = (com.apple.android.music.common.MainActivity) r0
        La4:
            if (r0 == 0) goto Laf
            androidx.drawerlayout.widget.DrawerLayout r11 = r0.f1()
            if (r11 == 0) goto Laf
            r11.n()
        Laf:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lb2:
            r11 = r2
            r2 = r11
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r2.setValue(r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lbe:
            r11 = r2
            r2 = r11
            O4.w r2 = (O4.C1812w) r2
            r2.getClass()
            O4.K r11 = new O4.K
            R4.m r0 = r2.f14735b
            O4.T r0 = r0.f16906s
            android.content.Context r1 = r2.f14734a
            r11.<init>(r1, r0)
            return r11
    }
}
