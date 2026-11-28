package p312p1;

/* JADX INFO: renamed from: p1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5668l implements java.lang.Runnable {
    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            F.H<androidx.compose.ui.platform.a> r4 = androidx.compose.ui.platform.a.f29998n1
            monitor-enter(r4)
            java.lang.Object[] r0 = r4.f3526a     // Catch: java.lang.Throwable -> L18
            int r1 = r4.f3527b     // Catch: java.lang.Throwable -> L18
            r2 = 0
        L8:
            if (r2 >= r1) goto L1a
            r3 = r0[r2]     // Catch: java.lang.Throwable -> L18
            androidx.compose.ui.platform.a r3 = (androidx.compose.ui.platform.a) r3     // Catch: java.lang.Throwable -> L18
            o1.E r3 = r3.getRoot()     // Catch: java.lang.Throwable -> L18
            androidx.compose.ui.platform.a.q(r3)     // Catch: java.lang.Throwable -> L18
            int r2 = r2 + 1
            goto L8
        L18:
            r0 = move-exception
            goto L1e
        L1a:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)
            return
        L1e:
            monitor-exit(r4)
            throw r0
    }
}
