package Y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements z3.F.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y7.d f26790a;

    public c(Y7.d r1) {
            r0 = this;
            r0.<init>()
            r0.f26790a = r1
            return
    }

    @Override // z3.F.c
    public final void onPlaybackStateChanged(int r3) {
            r2 = this;
            Y7.d r2 = r2.f26790a
            java.lang.String r0 = r2.f26795d
            r0 = 3
            if (r3 != r0) goto L30
            boolean r3 = r2.f26798g
            if (r3 != 0) goto L30
            r3 = 1
            r2.f26798g = r3
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r3 = r2.f26800j
            r3.play()
            boolean r0 = r2.f26799h
            if (r0 == 0) goto L1b
            r3 = 0
            r2.f26799h = r3
            goto L1e
        L1b:
            r3.pause()
        L1e:
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r3 = r2.f26794c
            if (r3 == 0) goto L29
            long r0 = java.lang.System.currentTimeMillis()
            r3.setComponentEndTime(r0)
        L29:
            oi.a<kotlin.Unit> r2 = r2.f26796e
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
            Y7.d r1 = r1.f26790a
            java.lang.String r2 = r1.f26795d
            Rb.g r1 = r1.f26797f
            if (r1 == 0) goto L11
            java.lang.String r1 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L11:
            return
    }
}
