package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7113c;

    public /* synthetic */ n0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f7111a = r2
            r0.f7112b = r1
            r0.f7113c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f7111a
            switch(r0) {
                case 0: goto L1d;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f7112b
            qg.a r0 = (p345qg.a) r0
            int r1 = r0.f74330c
            android.os.Process.setThreadPriority(r1)
            android.os.StrictMode$ThreadPolicy r0 = r0.f74331d
            if (r0 == 0) goto L15
            android.os.StrictMode.setThreadPolicy(r0)
        L15:
            java.lang.Object r2 = r2.f7113c
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            return
        L1d:
            java.lang.Object r0 = r2.f7112b
            androidx.media3.exoplayer.h$a r0 = (androidx.media3.exoplayer.h.a) r0
            androidx.media3.exoplayer.h r0 = r0.f32020b
            J3.a r0 = r0.f32015h
            java.lang.Object r2 = r2.f7113c
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r1 = r2.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            java.lang.Object r2 = r2.second
            R3.v$b r2 = (R3.InterfaceC1871v.b) r2
            r0.onDrmKeysRestored(r1, r2)
            return
    }
}
