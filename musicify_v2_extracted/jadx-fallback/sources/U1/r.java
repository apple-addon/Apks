package U1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f21829b;

    public /* synthetic */ r(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f21828a = r2
            r0.f21829b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            java.lang.Object r0 = r2.f21829b
            int r2 = r2.f21828a
            switch(r2) {
                case 0: goto L32;
                default: goto L7;
            }
        L7:
            androidx.compose.ui.platform.b r0 = (androidx.compose.ui.platform.b) r0
            java.lang.String r2 = "measureAndLayout"
            android.os.Trace.beginSection(r2)
            androidx.compose.ui.platform.a r2 = r0.f30121d     // Catch: java.lang.Throwable -> L2d
            r1 = 1
            r2.x(r1)     // Catch: java.lang.Throwable -> L2d
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2d
            android.os.Trace.endSection()
            java.lang.String r2 = "checkForSemanticsChanges"
            android.os.Trace.beginSection(r2)
            r0.n()     // Catch: java.lang.Throwable -> L28
            android.os.Trace.endSection()
            r2 = 0
            r0.f30136l0 = r2
            return
        L28:
            r2 = move-exception
            android.os.Trace.endSection()
            throw r2
        L2d:
            r2 = move-exception
            android.os.Trace.endSection()
            throw r2
        L32:
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            return
    }
}
