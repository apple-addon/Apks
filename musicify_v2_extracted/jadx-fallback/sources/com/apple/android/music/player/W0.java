package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W0 implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.V0 f46287a;

    public W0(com.apple.android.music.player.V0 r1) {
            r0 = this;
            r0.<init>()
            r0.f46287a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r14) {
            r13 = this;
            com.apple.android.music.player.V0 r13 = r13.f46287a
            r13.w()
            com.apple.android.music.ttml.j r0 = r13.f46252m
            if (r0 != 0) goto Lc
            int r13 = com.apple.android.music.player.V0.f46246D
            return
        Lc:
            r0 = 2131363637(0x7f0a0735, float:1.8347088E38)
            java.lang.Object r0 = r14.getTag(r0)
            com.apple.android.music.player.V0$j r0 = (com.apple.android.music.player.V0.j) r0
            int r0 = r0.c()
            r1 = -1
            if (r0 != r1) goto L1f
            int r13 = com.apple.android.music.player.V0.f46246D
            return
        L1f:
            r1 = 1
            int r0 = r13.F(r0, r1)
            com.apple.android.music.ttml.j r2 = r13.f46252m
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r2 = r2.a(r0)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r2 = r2.get()
            com.apple.android.music.player.fragment.K r3 = r13.f46255p
            if (r3 == 0) goto L35
            r3.a(r0)
        L35:
            int r0 = com.apple.android.music.player.V0.f46246D
            r2.getBegin()
            int r0 = r2.getBegin()
            long r3 = (long) r0
            com.apple.android.music.player.e1 r0 = r13.f46251k
            r0.H0(r3, r1)
            android.content.Context r14 = r14.getContext()
            boolean r1 = r14 instanceof N8.q
            if (r1 == 0) goto L9b
            r1 = r14
            N8.q r1 = (N8.q) r1
            boolean r3 = r14 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r3 == 0) goto L60
            com.apple.android.music.common.activity.TopNavigationActivity r14 = (com.apple.android.music.common.activity.TopNavigationActivity) r14
            com.apple.android.music.common.BaseActivityFragment r1 = r14.Y0()
            if (r1 != 0) goto L60
            N8.b r1 = new N8.b
            r1.<init>()
        L60:
            N8.e r3 = new N8.e
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r13 = r13.l
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r13 = r13.get()
            java.lang.String r13 = r13.getLanguage()
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            java.lang.String r4 = "LyricsTimeSync"
            r3.<init>(r4, r13, r14, r1)
            java.lang.String r13 = "kind"
            java.lang.String r14 = "song"
            java.util.HashMap r9 = J3.B.b(r13, r14)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.lyricLine
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SEEK
            int r13 = r2.getLineId()
            java.lang.String r6 = java.lang.Integer.toString(r13)
            com.apple.android.music.player.Y0 r13 = r0.f46401V
            boolean r13 = r13.f46303Z
            java.lang.String r13 = r3.f13258d
            java.lang.String r14 = "NowPlaying"
            java.util.HashMap r12 = N8.e.a(r14, r13)
            r10 = 0
            java.lang.String r11 = "button"
            r7 = 0
            r8 = 0
            com.apple.android.music.metrics.c.g(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L9b:
            return
    }
}
