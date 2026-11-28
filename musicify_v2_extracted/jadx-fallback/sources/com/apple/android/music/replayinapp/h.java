package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h extends kotlin.jvm.internal.C5267k implements p308oi.p<java.lang.String, java.lang.String, kotlin.Unit> {
    @Override // p308oi.p
    public final kotlin.Unit invoke(java.lang.String r12, java.lang.String r13) {
            r11 = this;
            java.lang.String r12 = (java.lang.String) r12
            r4 = r13
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r13 = "p0"
            kotlin.jvm.internal.l.g(r12, r13)
            java.lang.Object r11 = r11.receiver
            com.apple.android.music.replayinapp.ReplayInAppFragment r11 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r11
            int r13 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            r11.getClass()
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            java.lang.String r13 = "intent_key_media_playback_requires_user_gesture"
            r0 = 0
            r7.putBoolean(r13, r0)
            java.lang.String r13 = "intent_key_disable_screen_timeout"
            r0 = 1
            r7.putBoolean(r13, r0)
            java.lang.String r13 = "metrics_page_url"
            r7.putString(r13, r12)
            O4.w r5 = E1.M.g(r11)
            r6 = 2131364159(0x7f0a093f, float:1.8348147E38)
            r10 = 12
            r8 = 0
            r9 = 0
            M9.p.p(r5, r6, r7, r8, r9, r10)
            android.content.Context r12 = r11.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r13 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.posterItem
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            android.content.Context r0 = r11.getContext()
            if (r0 == 0) goto L4e
            r1 = 2132019348(0x7f140894, float:1.9677028E38)
            java.lang.String r0 = r0.getString(r1)
        L4c:
            r7 = r0
            goto L50
        L4e:
            r0 = 0
            goto L4c
        L50:
            com.apple.android.music.common.t0 r0 = r11.getViewController()
            java.lang.String r3 = "button"
            r2 = 0
            r1 = 0
            r5 = 0
            java.util.List r11 = r0.y0(r1, r2, r3, r4, r5)
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            com.apple.android.music.metrics.b.v(r12, r13, r6, r7, r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
