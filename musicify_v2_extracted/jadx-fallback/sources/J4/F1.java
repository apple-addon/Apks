package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8055d;

    public /* synthetic */ F1(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f8052a = r4
            r0.f8053b = r1
            r0.f8054c = r2
            r0.f8055d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f8052a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f8053b
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher) r0
            java.lang.Object r1 = r2.f8054c
            com.google.android.exoplayer2.source.MediaSourceEventListener r1 = (com.google.android.exoplayer2.source.MediaSourceEventListener) r1
            java.lang.Object r2 = r2.f8055d
            com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r2 = (com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData) r2
            com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.c(r0, r1, r2)
            return
        L15:
            java.lang.Object r0 = r2.f8053b
            Zf.q r0 = (Zf.q) r0
            java.lang.Object r0 = Zf.m.i1(r0)     // Catch: java.lang.Throwable -> L20
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch: java.lang.Throwable -> L20
            goto L27
        L20:
            r0 = move-exception
            java.lang.String r1 = "failed to get bitmap"
            C3.C1005x.c(r1, r0)
            r0 = 0
        L27:
            java.lang.Object r1 = r2.f8055d
            z3.w r1 = (p509z3.C7059w) r1
            K4.d$h r0 = J4.C1463t.a(r1, r0)
            java.lang.Object r2 = r2.f8054c
            Zf.v r2 = (Zf.v) r2
            r2.l(r0)
            return
    }
}
