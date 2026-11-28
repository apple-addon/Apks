package p032b8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements z3.F.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p032b8.c f35386a;

    public a(p032b8.c r1) {
            r0 = this;
            r0.<init>()
            r0.f35386a = r1
            return
    }

    @Override // z3.F.c
    public final void onPlaybackStateChanged(int r4) {
            r3 = this;
            r0 = 3
            if (r4 == r0) goto Ld
            r0 = 4
            if (r4 == r0) goto L7
            goto L33
        L7:
            b8.c r3 = r3.f35386a
            r3.c()
            return
        Ld:
            b8.c r4 = r3.f35386a
            r4.getClass()
            J4.x r0 = p182ia.a.f59746f
            if (r0 == 0) goto L22
            boolean r1 = r0.getPlayWhenReady()
            r2 = 1
            if (r1 != r2) goto L22
            r0.pause()
            r4.f35393e = r2
        L22:
            b8.c r3 = r3.f35386a
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r4 = r3.f35390b
            r4.play()
            b8.c$a r4 = r3.f35389a
            if (r4 == 0) goto L33
            b8.b r3 = r3.f35392d
            r4 = 0
            r3.sendEmptyMessage(r4)
        L33:
            return
    }

    @Override // z3.F.c
    public final void onPlayerError(p509z3.D r1) {
            r0 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }
}
