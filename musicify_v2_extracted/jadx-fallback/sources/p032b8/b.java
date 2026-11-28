package p032b8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends android.os.Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p032b8.c f35387a;

    public b(p032b8.c r1, android.os.Looper r2) {
            r0 = this;
            r0.f35387a = r1
            r0.<init>(r2)
            return
    }

    @Override // android.os.Handler
    public final void handleMessage(android.os.Message r5) {
            r4 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.l.g(r5, r0)
            int r5 = r5.what
            b8.c r0 = r4.f35387a
            r0.getClass()
            if (r5 != 0) goto L31
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r5 = r0.f35390b
            long r1 = r5.getDuration()
            float r1 = (float) r1
            b8.c$a r0 = r0.f35389a
            if (r0 == 0) goto L25
            long r2 = r5.getCurrentPosition()
            float r2 = (float) r2
            float r2 = r2 / r1
            r1 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 * r1
            r0.a(r2)
        L25:
            boolean r5 = r5.isPlaying()
            if (r5 == 0) goto L31
            r5 = 0
            r0 = 2000(0x7d0, double:9.88E-321)
            r4.sendEmptyMessageDelayed(r5, r0)
        L31:
            return
    }
}
