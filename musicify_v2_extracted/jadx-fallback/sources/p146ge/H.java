package p146ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p146ge.J f58736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f58737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f58738c;

    public H(p146ge.I r1, p146ge.J r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f58736a = r2
            r0.f58737b = r3
            r0.f58738c = r4
            java.util.Objects.requireNonNull(r1)
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            ge.J r0 = r3.f58736a
            java.util.HashMap r1 = r0.f58747i0
            monitor-enter(r1)
            java.util.HashMap r0 = r0.f58747i0     // Catch: java.lang.Throwable -> L2c
            java.lang.String r2 = r3.f58737b     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L2c
            be.e$d r0 = (p038be.C3116e.d) r0     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L1e
            ge.J r1 = r3.f58736a
            java.lang.String r2 = r3.f58737b
            java.lang.String r3 = r3.f58738c
            com.google.android.gms.cast.CastDevice r1 = r1.f58745g0
            r0.onMessageReceived(r1, r2, r3)
            return
        L1e:
            java.lang.String r3 = r3.f58737b
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            ge.b r0 = p146ge.J.f58742y0
            java.lang.String r1 = "Discarded message for unknown namespace '%s'"
            r0.a(r1, r3)
            return
        L2c:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2c
            throw r3
    }
}
