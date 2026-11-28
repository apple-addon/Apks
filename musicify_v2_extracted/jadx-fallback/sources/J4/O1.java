package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8212c;

    public /* synthetic */ O1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f8210a = r2
            r0.f8211b = r1
            r0.f8212c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f8210a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f8211b
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher) r0
            java.lang.Object r2 = r2.f8212c
            com.google.android.exoplayer2.decoder.DecoderCounters r2 = (com.google.android.exoplayer2.decoder.DecoderCounters) r2
            com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher.e(r0, r2)
            return
        L11:
            java.lang.Object r0 = r2.f8211b
            Zf.v r0 = (Zf.v) r0
            java.lang.Object r2 = r2.f8212c
            K4.g$g r2 = (K4.g.C0092g) r2
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L23
            K4.d$h r0 = (K4.C1624d.h) r0     // Catch: java.lang.Throwable -> L23
            r2.f(r0)     // Catch: java.lang.Throwable -> L23
            goto L2d
        L23:
            r0 = move-exception
            java.lang.String r1 = "Library operation failed"
            C3.C1005x.h(r1, r0)
            r0 = 0
            r2.f(r0)
        L2d:
            return
    }
}
