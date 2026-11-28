package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46723a;

    public Y(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46723a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r15) {
            r14 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r15 = r14.f46723a
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            r0 = 0
            r15.E2(r0)
            java.lang.Boolean r15 = java.lang.Boolean.TRUE
            p202ja.C5143u0.f60956A = r15
            ja.u0 r0 = p202ja.C5143u0.f60961a
            r0.getClass()
            ja.E0 r0 = p202ja.C5143u0.j()
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5143u0.f60976q
            r0.h(r1, r15)
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r15 = r14.f46723a
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r15.f46560f1
            if (r0 == 0) goto L36
            androidx.fragment.app.t r15 = r15.getActivity()
            boolean r15 = r15 instanceof com.apple.android.music.common.MainActivity
            if (r15 == 0) goto L36
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r14 = r14.f46723a
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r15 = r14.f46560f1
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r15 = r15.get()
            N8.e r14 = r14.r2(r15)
        L34:
            r3 = r14
            goto L47
        L36:
            N8.e r14 = new N8.e
            java.lang.Boolean r15 = java.lang.Boolean.FALSE
            N8.b r0 = new N8.b
            r0.<init>()
            java.lang.String r1 = "LyricsTimeSync"
            java.lang.String r2 = ""
            r14.<init>(r1, r2, r15, r0)
            goto L34
        L47:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.bubbleTip
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            java.lang.String r14 = "targetType"
            kotlin.jvm.internal.l.g(r4, r14)
            java.lang.String r14 = "actionType"
            kotlin.jvm.internal.l.g(r5, r14)
            r10 = 0
            r13 = 896(0x380, float:1.256E-42)
            java.lang.String r6 = "Close"
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            com.apple.android.music.metrics.c.h(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }
}
