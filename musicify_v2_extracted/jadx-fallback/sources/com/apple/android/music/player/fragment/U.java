package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U implements com.apple.android.music.common.views.VocalAttenuationControl.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46720a;

    public U(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46720a = r1
            return
    }

    public final void a(com.apple.android.music.common.views.VocalAttenuationControl.d r11) {
            r10 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r10 = r10.f46720a
            N8.e r0 = r10.q1()
            int[] r1 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.q.f46618a
            int r11 = r11.ordinal()
            r11 = r1[r11]
            r1 = 1
            java.lang.String r2 = "NowPlaying"
            if (r11 == r1) goto L37
            r1 = 2
            if (r11 == r1) goto L17
            return
        L17:
            com.apple.android.music.common.views.VocalAttenuationControl$d r11 = com.apple.android.music.common.views.VocalAttenuationControl.d.OFF
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment.h2(r10, r11)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            r11 = r2
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.TOGGLE
            com.apple.android.music.player.Y0 r10 = r10.f46817b
            boolean r10 = r10.f46303Z
            java.lang.String r10 = r0.f13258d
            java.util.HashMap r9 = N8.e.a(r11, r10)
            r7 = 0
            java.lang.String r8 = "vocalAttenuation"
            java.lang.String r3 = "disableVocalAttenuation"
            r4 = 0
            r5 = 0
            r6 = 0
            com.apple.android.music.metrics.c.g(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
        L37:
            r11 = r2
            com.apple.android.music.common.views.VocalAttenuationControl$d r1 = com.apple.android.music.common.views.VocalAttenuationControl.d.ON
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment.h2(r10, r1)
            q8.X4 r1 = r10.f46566l0
            q8.T0 r1 = r1.f71516p0
            android.widget.ImageView r1 = r1.f71145Y
            r1.performClick()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.TOGGLE
            com.apple.android.music.player.Y0 r10 = r10.f46817b
            boolean r10 = r10.f46303Z
            java.lang.String r10 = r0.f13258d
            java.util.HashMap r9 = N8.e.a(r11, r10)
            r7 = 0
            java.lang.String r8 = "vocalAttenuation"
            java.lang.String r3 = "enableVocalAttenuation"
            r4 = 0
            r5 = 0
            r6 = 0
            com.apple.android.music.metrics.c.g(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public final void b(com.apple.android.music.common.views.VocalAttenuationControl.d r11) {
            r10 = this;
            com.apple.android.music.common.views.VocalAttenuationControl$d r0 = com.apple.android.music.common.views.VocalAttenuationControl.d.DRAGGING
            if (r11 != r0) goto L38
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r10 = r10.f46720a
            N8.e r0 = r10.q1()
            q8.X4 r11 = r10.f46566l0
            com.apple.android.music.common.views.VocalAttenuationControl r11 = r11.f71518r0
            float r11 = r11.getSliderValue()
            r1 = 1120403456(0x42c80000, float:100.0)
            float r11 = r11 * r1
            int r11 = java.lang.Math.round(r11)
            java.lang.String r3 = java.lang.Integer.toString(r11)
            java.lang.String r11 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.slider
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADJUST
            com.apple.android.music.player.Y0 r10 = r10.f46817b
            boolean r10 = r10.f46303Z
            java.lang.String r10 = r0.f13258d
            java.lang.String r11 = "NowPlaying"
            java.util.HashMap r9 = N8.e.a(r11, r10)
            r7 = 0
            java.lang.String r8 = "vocalAttenuation"
            r4 = 0
            r5 = 0
            r6 = 0
            com.apple.android.music.metrics.c.g(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L38:
            return
    }
}
