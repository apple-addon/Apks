package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3323u implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39296b;

    public /* synthetic */ ViewOnClickListenerC3323u(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39295a = r2
            r0.f39296b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r0.f39295a
            switch(r2) {
                case 0: goto Le5;
                case 1: goto L1e;
                default: goto L9;
            }
        L9:
            java.lang.Object r0 = r0.f39296b
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r0 = (com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment) r0
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r1 = r0.f49131g
            if (r1 == 0) goto L1d
            androidx.fragment.app.t r0 = r0.requireActivity()
            java.lang.String r2 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            r1.onCancelSubClicked(r0)
        L1d:
            return
        L1e:
            java.lang.Object r0 = r0.f39296b
            com.apple.android.music.player.A r0 = (com.apple.android.music.player.A) r0
            r0.w()
            r2 = 2131363637(0x7f0a0735, float:1.8347088E38)
            java.lang.Object r2 = r1.getTag(r2)
            java.lang.String r3 = "null cannot be cast to non-null type com.apple.android.music.player.KaraokeLyricsAdapter.BindingViewHolder"
            kotlin.jvm.internal.l.e(r2, r3)
            com.apple.android.music.player.A$a r2 = (com.apple.android.music.player.A.a) r2
            int r3 = r2.c()
            r4 = -1
            if (r3 != r4) goto L3c
            goto Le4
        L3c:
            r4 = 1
            int r3 = r0.F(r3, r4)
            com.apple.android.music.ttml.j r5 = r0.f45849p
            r6 = 0
            if (r5 == 0) goto L51
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r5 = r5.a(r3)
            if (r5 == 0) goto L51
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r5 = r5.get()
            goto L52
        L51:
            r5 = r6
        L52:
            com.apple.android.music.player.fragment.K r7 = r0.f45857y
            if (r7 == 0) goto L59
            r7.a(r3)
        L59:
            if (r5 == 0) goto Le4
            int r3 = r5.getLineId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.f45854u = r3
            java.util.LinkedHashSet r3 = r0.f45853t
            r3.clear()
            java.util.TreeSet<java.lang.Integer> r7 = r0.f45851r
            r3.addAll(r7)
            r5.getBegin()
            int r3 = r5.getBegin()
            long r7 = (long) r3
            com.apple.android.music.player.e1 r3 = r0.l
            r3.H0(r7, r4)
            boolean r4 = com.apple.android.music.player.A.q0()
            if (r4 != 0) goto L89
            int r4 = r5.getLineId()
            r0.u0(r2, r4)
        L89:
            android.content.Context r1 = r1.getContext()
            boolean r2 = r1 instanceof N8.q
            if (r2 == 0) goto Le4
            r2 = r1
            N8.q r2 = (N8.q) r2
            boolean r4 = r1 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r4 == 0) goto La5
            com.apple.android.music.common.activity.TopNavigationActivity r1 = (com.apple.android.music.common.activity.TopNavigationActivity) r1
            com.apple.android.music.common.BaseActivityFragment r2 = r1.Y0()
            if (r2 != 0) goto La5
            N8.b r2 = new N8.b
            r2.<init>()
        La5:
            N8.e r7 = new N8.e
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r0.f45848o
            if (r0 == 0) goto Lb5
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r0.get()
            if (r0 == 0) goto Lb5
            java.lang.String r6 = r0.getLanguage()
        Lb5:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.String r1 = "LyricsSyllable"
            r7.<init>(r1, r6, r0, r2)
            java.lang.String r0 = "kind"
            java.lang.String r1 = "song"
            java.util.Map r13 = F9.d.a(r0, r1)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.lyricLine
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r9 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SEEK
            int r0 = r5.getLineId()
            java.lang.String r10 = java.lang.String.valueOf(r0)
            com.apple.android.music.player.Y0 r0 = r3.f46401V
            boolean r0 = r0.f46303Z
            java.lang.String r0 = r7.f13258d
            java.lang.String r1 = "NowPlaying"
            java.util.HashMap r16 = N8.e.a(r1, r0)
            r14 = 0
            java.lang.String r15 = "button"
            r11 = 0
            r12 = 0
            com.apple.android.music.metrics.c.g(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        Le4:
            return
        Le5:
            java.lang.Object r0 = r0.f39296b
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r0 = (com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController) r0
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController.h(r0, r1)
            return
    }
}
