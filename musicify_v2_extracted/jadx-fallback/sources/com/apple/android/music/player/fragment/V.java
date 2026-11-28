package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V implements com.apple.android.music.common.views.VocalAttenuationControl.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46721a;

    public V(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46721a = r1
            return
    }

    public final void a(com.apple.android.music.common.views.VocalAttenuationControl.d r2) {
            r1 = this;
            com.apple.android.music.common.views.VocalAttenuationControl$d r0 = com.apple.android.music.common.views.VocalAttenuationControl.d.DRAGGING
            if (r2 == r0) goto L9
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1 = r1.f46721a
            r1.a2()
        L9:
            return
    }

    public final void b(com.apple.android.music.common.views.VocalAttenuationControl.d r2, com.apple.android.music.common.views.VocalAttenuationControl.d r3) {
            r1 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1 = r1.f46721a
            r1.O1()
            com.apple.android.music.common.views.VocalAttenuationControl$d r1 = com.apple.android.music.common.views.VocalAttenuationControl.d.ON
            if (r2 != r1) goto L9a
            com.apple.android.music.common.views.VocalAttenuationControl$d r1 = com.apple.android.music.common.views.VocalAttenuationControl.d.OFF
            if (r3 != r1) goto L9a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            p202ja.C5143u0.f60957B = r1
            ja.u0 r2 = p202ja.C5143u0.f60961a
            r2.getClass()
            ja.E0 r3 = p202ja.C5143u0.j()
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5143u0.f60977r
            r3.h(r0, r1)
            com.apple.android.music.player.L0 r1 = com.apple.android.music.player.L0.f45981a
            java.lang.String r1 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_MODE"
            r3 = 1
            android.os.Bundle r1 = F9.f.b(r3, r1)
            J4.r4 r3 = new J4.r4
            java.lang.String r0 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION"
            r3.<init>(r0, r1)
            J4.x r0 = p182ia.a.f59746f
            if (r0 == 0) goto L3a
            Zf.q r1 = r0.q0(r3, r1)
            kotlin.jvm.internal.l.d(r1)
        L3a:
            java.lang.Float r1 = p202ja.C5143u0.f60958C
            if (r1 == 0) goto L43
            float r1 = r1.floatValue()
            goto L6e
        L43:
            monitor-enter(r2)
            java.lang.Float r1 = p202ja.C5143u0.f60958C     // Catch: java.lang.Throwable -> L4e
            if (r1 == 0) goto L50
            float r1 = r1.floatValue()     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r2)
            goto L6e
        L4e:
            r1 = move-exception
            goto L98
        L50:
            ja.E0 r1 = p202ja.C5143u0.j()     // Catch: java.lang.Throwable -> L4e
            O2.e$a<java.lang.Float> r3 = p202ja.C5143u0.f60978s     // Catch: java.lang.Throwable -> L4e
            r0 = 1036831949(0x3dcccccd, float:0.1)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r1 = r1.d(r3, r0)     // Catch: java.lang.Throwable -> L4e
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L4e
            float r1 = r1.floatValue()     // Catch: java.lang.Throwable -> L4e
            java.lang.Float r3 = java.lang.Float.valueOf(r1)     // Catch: java.lang.Throwable -> L4e
            p202ja.C5143u0.f60958C = r3     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r2)
        L6e:
            r2 = 1065353216(0x3f800000, float:1.0)
            float r1 = java.lang.Math.min(r2, r1)
            r2 = 0
            float r1 = java.lang.Math.max(r2, r1)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_LEVEL"
            r2.putFloat(r3, r1)
            J4.r4 r1 = new J4.r4
            java.lang.String r3 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL"
            r1.<init>(r3, r2)
            J4.x r3 = p182ia.a.f59746f
            if (r3 == 0) goto L95
            Zf.q r1 = r3.q0(r1, r2)
            kotlin.jvm.internal.l.d(r1)
        L95:
            java.lang.String r1 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            return
        L98:
            monitor-exit(r2)
            throw r1
        L9a:
            com.apple.android.music.common.views.VocalAttenuationControl$d r1 = com.apple.android.music.common.views.VocalAttenuationControl.d.OFF
            if (r2 != r1) goto Lcb
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            p202ja.C5143u0.f60957B = r1
            ja.u0 r2 = p202ja.C5143u0.f60961a
            r2.getClass()
            ja.E0 r2 = p202ja.C5143u0.j()
            O2.e$a<java.lang.Boolean> r3 = p202ja.C5143u0.f60977r
            r2.h(r3, r1)
            com.apple.android.music.player.L0 r1 = com.apple.android.music.player.L0.f45981a
            java.lang.String r1 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_MODE"
            r2 = 0
            android.os.Bundle r1 = F9.f.b(r2, r1)
            J4.r4 r2 = new J4.r4
            java.lang.String r3 = "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION"
            r2.<init>(r3, r1)
            J4.x r3 = p182ia.a.f59746f
            if (r3 == 0) goto Lcb
            Zf.q r1 = r3.q0(r2, r1)
            kotlin.jvm.internal.l.d(r1)
        Lcb:
            return
    }
}
