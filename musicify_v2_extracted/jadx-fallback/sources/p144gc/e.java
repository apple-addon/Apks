package p144gc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f58719a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r2, android.content.Intent r3) {
            r1 = this;
            gc.d r1 = p144gc.d.d()
            java.util.concurrent.atomic.AtomicReference<gc.d$c> r3 = r1.f58714e
            r0 = 0
            r3.set(r0)
            java.util.concurrent.atomic.AtomicReference<gc.d$c> r1 = r1.f58715f
            r1.set(r0)
            gc.d r1 = p144gc.d.d()
            r1.getClass()
            boolean r1 = p144gc.d.f(r2)
            if (r1 == 0) goto L96
            gc.d r1 = p144gc.d.d()     // Catch: java.lang.IllegalMonitorStateException -> L2d
            java.lang.Object r3 = r1.f58713d     // Catch: java.lang.IllegalMonitorStateException -> L2d
            monitor-enter(r3)     // Catch: java.lang.IllegalMonitorStateException -> L2d
            java.lang.Object r1 = r1.f58713d     // Catch: java.lang.Throwable -> L2a
            r1.notifyAll()     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2a
            goto L2d
        L2a:
            r1 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2a
            throw r1     // Catch: java.lang.IllegalMonitorStateException -> L2d
        L2d:
            P9.a r1 = new P9.a
            com.apple.android.music.viewmodel.e r3 = com.apple.android.music.viewmodel.e.NETWORK_AVAILABILITY_CHANGE
            r1.<init>(r3)
            P9.f.a(r1)
            gc.d r1 = p144gc.d.d()     // Catch: java.lang.IllegalMonitorStateException -> L66
            r1.getClass()     // Catch: java.lang.IllegalMonitorStateException -> L66
            boolean r1 = p144gc.d.g()     // Catch: java.lang.IllegalMonitorStateException -> L66
            if (r1 == 0) goto L66
            gc.d r1 = p144gc.d.d()     // Catch: java.lang.IllegalMonitorStateException -> L66
            java.lang.Object r3 = r1.f58711b     // Catch: java.lang.IllegalMonitorStateException -> L66
            monitor-enter(r3)     // Catch: java.lang.IllegalMonitorStateException -> L66
            java.lang.Object r1 = r1.f58711b     // Catch: java.lang.Throwable -> L63
            r1.notifyAll()     // Catch: java.lang.Throwable -> L63
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L63
            lh.b r1 = p248lh.b.b()     // Catch: java.lang.IllegalMonitorStateException -> L66
            com.apple.android.music.events.ConnectedToWifiEvent r3 = new com.apple.android.music.events.ConnectedToWifiEvent     // Catch: java.lang.IllegalMonitorStateException -> L66
            r3.<init>()     // Catch: java.lang.IllegalMonitorStateException -> L66
            r1.f(r3)     // Catch: java.lang.IllegalMonitorStateException -> L66
            ec.b r1 = p102ec.b.INSTANCE     // Catch: java.lang.IllegalMonitorStateException -> L66
            r1.t()     // Catch: java.lang.IllegalMonitorStateException -> L66
            goto L66
        L63:
            r1 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L63
            throw r1     // Catch: java.lang.IllegalMonitorStateException -> L66
        L66:
            gc.d r1 = p144gc.d.d()     // Catch: java.lang.IllegalMonitorStateException -> L95
            r1.getClass()     // Catch: java.lang.IllegalMonitorStateException -> L95
            boolean r1 = p144gc.d.e(r2)     // Catch: java.lang.IllegalMonitorStateException -> L95
            if (r1 == 0) goto L95
            gc.d r1 = p144gc.d.d()     // Catch: java.lang.IllegalMonitorStateException -> L95
            java.lang.Object r2 = r1.f58712c     // Catch: java.lang.IllegalMonitorStateException -> L95
            monitor-enter(r2)     // Catch: java.lang.IllegalMonitorStateException -> L95
            java.lang.Object r1 = r1.f58712c     // Catch: java.lang.Throwable -> L92
            r1.notifyAll()     // Catch: java.lang.Throwable -> L92
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L92
            lh.b r1 = p248lh.b.b()     // Catch: java.lang.IllegalMonitorStateException -> L95
            com.apple.android.music.events.ConnectedToCellularEvent r2 = new com.apple.android.music.events.ConnectedToCellularEvent     // Catch: java.lang.IllegalMonitorStateException -> L95
            r2.<init>()     // Catch: java.lang.IllegalMonitorStateException -> L95
            r1.f(r2)     // Catch: java.lang.IllegalMonitorStateException -> L95
            ec.b r1 = p102ec.b.INSTANCE     // Catch: java.lang.IllegalMonitorStateException -> L95
            r1.s()     // Catch: java.lang.IllegalMonitorStateException -> L95
            goto L95
        L92:
            r1 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L92
            throw r1     // Catch: java.lang.IllegalMonitorStateException -> L95
        L95:
            return
        L96:
            P9.a r1 = new P9.a
            com.apple.android.music.viewmodel.e r2 = com.apple.android.music.viewmodel.e.NETWORK_AVAILABILITY_CHANGE
            r1.<init>(r2)
            P9.f.a(r1)
            ec.b r1 = p102ec.b.INSTANCE
            r1.t()
            return
    }
}
