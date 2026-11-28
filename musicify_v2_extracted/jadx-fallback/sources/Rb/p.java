package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p implements z3.F.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Rb.q f17020a;

    public p(Rb.q r1) {
            r0 = this;
            r0.<init>()
            r0.f17020a = r1
            return
    }

    @Override // z3.F.c
    public final void onPlaybackStateChanged(int r3) {
            r2 = this;
            Rb.q r2 = r2.f17020a
            java.lang.String r0 = r2.f17026e
            r0 = 3
            if (r3 != r0) goto L30
            boolean r3 = r2.f17028g
            if (r3 != 0) goto L30
            r3 = 1
            r2.f17028g = r3
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r3 = r2.f17022a
            r3.play()
            boolean r0 = r2.f17029h
            if (r0 == 0) goto L1b
            r3 = 0
            r2.f17029h = r3
            goto L1e
        L1b:
            r3.pause()
        L1e:
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r3 = r2.f17025d
            if (r3 == 0) goto L29
            long r0 = java.lang.System.currentTimeMillis()
            r3.setComponentEndTime(r0)
        L29:
            oi.a<kotlin.Unit> r2 = r2.f17027f
            if (r2 == 0) goto L30
            r2.invoke()
        L30:
            return
    }

    @Override // z3.F.c
    public final void onPlayerError(p509z3.D r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            Rb.q r1 = r1.f17020a
            java.lang.String r1 = r1.f17026e
            return
    }
}
