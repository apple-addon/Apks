package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7011c;

    public /* synthetic */ Z(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f7009a = r2
            r0.f7010b = r1
            r0.f7011c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f7009a
            switch(r0) {
                case 0: goto L3b;
                case 1: goto L20;
                case 2: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f7010b
            com.google.android.exoplayer2.offline.DownloadHelper r0 = (com.google.android.exoplayer2.offline.DownloadHelper) r0
            java.lang.Object r4 = r4.f7011c
            java.io.IOException r4 = (java.io.IOException) r4
            com.google.android.exoplayer2.offline.DownloadHelper.a(r0, r4)
            return
        L11:
            java.lang.Object r0 = r4.f7010b
            O5.d r0 = (O5.d) r0
            N5.X r0 = r0.f14773b
            r1 = 3
            java.lang.Object r4 = r4.f7011c
            N5.v r4 = (N5.C1670v) r4
            r0.b(r4, r1)
            return
        L20:
            java.lang.Object r0 = r4.f7010b
            J4.i4 r0 = (J4.i4) r0
            r0.getClass()
            java.lang.Object r4 = r4.f7011c
            J4.q r4 = (J4.InterfaceC1449q) r4
            android.os.IBinder r4 = r4.asBinder()
            J4.k<android.os.IBinder> r0 = r0.f8626h
            J4.q2$e r4 = r0.g(r4)
            if (r4 == 0) goto L3a
            r0.o(r4)
        L3a:
            return
        L3b:
            java.lang.Object r0 = r4.f7011c
            androidx.media3.exoplayer.i r0 = (androidx.media3.exoplayer.i) r0
            java.lang.Object r4 = r4.f7010b
            androidx.media3.exoplayer.d r4 = (androidx.media3.exoplayer.d) r4
            r4.getClass()
            monitor-enter(r0)     // Catch: I3.C1290k -> L5b
            monitor-exit(r0)     // Catch: I3.C1290k -> L5b
            r4 = 1
            androidx.media3.exoplayer.i$b r1 = r0.f32055a     // Catch: java.lang.Throwable -> L56
            int r2 = r0.f32057c     // Catch: java.lang.Throwable -> L56
            java.lang.Object r3 = r0.f32058d     // Catch: java.lang.Throwable -> L56
            r1.handleMessage(r2, r3)     // Catch: java.lang.Throwable -> L56
            r0.a(r4)     // Catch: I3.C1290k -> L5b
            return
        L56:
            r1 = move-exception
            r0.a(r4)     // Catch: I3.C1290k -> L5b
            throw r1     // Catch: I3.C1290k -> L5b
        L5b:
            r4 = move-exception
            java.lang.String r0 = "Unexpected error delivering message on external thread."
            C3.C1005x.e(r0, r4)
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r4)
            throw r0
    }
}
