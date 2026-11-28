package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f52562d;

    public /* synthetic */ d(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f52559a = r4
            r0.f52560b = r1
            r0.f52561c = r2
            r0.f52562d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f52559a
            switch(r0) {
                case 0: goto L1d;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f52560b
            qg.i r0 = (p345qg.i) r0
            J4.E2 r1 = new J4.E2
            java.lang.Object r2 = r4.f52562d
            qg.j$a r2 = (qg.j.a) r2
            java.lang.Object r4 = r4.f52561c
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r3 = 2
            r1.<init>(r4, r3, r2)
            java.util.concurrent.ExecutorService r4 = r0.f74358a
            r4.execute(r1)
            return
        L1d:
            java.lang.Object r0 = r4.f52560b
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r0 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher) r0
            java.lang.Object r1 = r4.f52561c
            com.google.android.exoplayer2.source.MediaSourceEventListener r1 = (com.google.android.exoplayer2.source.MediaSourceEventListener) r1
            java.lang.Object r4 = r4.f52562d
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r4 = (com.google.android.exoplayer2.source.MediaSource.MediaPeriodId) r4
            com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.a(r0, r1, r4)
            return
    }
}
