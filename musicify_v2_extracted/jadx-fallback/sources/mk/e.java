package mk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mk.d f65645a;

    public e(mk.d r1) {
            r0 = this;
            r0.<init>()
            r0.f65645a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
        L0:
            mk.d r0 = r7.f65645a
            monitor-enter(r0)
            mk.a r1 = r0.c()     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r0)
            if (r1 != 0) goto Lb
            return
        Lb:
            mk.c r0 = r1.f65626c
            kotlin.jvm.internal.l.d(r0)
            mk.d r2 = r7.f65645a
            java.util.logging.Logger r3 = mk.d.f65636i
            java.util.logging.Level r4 = java.util.logging.Level.FINE
            boolean r3 = r3.isLoggable(r4)
            if (r3 == 0) goto L2a
            mk.d r4 = r0.f65629a
            mk.d$a r4 = r4.f65637a
            long r4 = java.lang.System.nanoTime()
            java.lang.String r6 = "starting"
            G.b.c(r1, r0, r6)
            goto L2c
        L2a:
            r4 = -1
        L2c:
            mk.d.a(r2, r1)     // Catch: java.lang.Throwable -> L4c
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4a
            if (r3 == 0) goto L0
            mk.d r2 = r0.f65629a
            mk.d$a r2 = r2.f65637a
            long r2 = java.lang.System.nanoTime()
            long r2 = r2 - r4
            java.lang.String r2 = G.b.k(r2)
            java.lang.String r3 = "finished run in "
            java.lang.String r2 = r3.concat(r2)
            G.b.c(r1, r0, r2)
            goto L0
        L4a:
            r7 = move-exception
            goto L53
        L4c:
            r6 = move-exception
            mk.d$a r2 = r2.f65637a     // Catch: java.lang.Throwable -> L4a
            r2.a(r7)     // Catch: java.lang.Throwable -> L4a
            throw r6     // Catch: java.lang.Throwable -> L4a
        L53:
            if (r3 == 0) goto L6b
            mk.d r2 = r0.f65629a
            mk.d$a r2 = r2.f65637a
            long r2 = java.lang.System.nanoTime()
            long r2 = r2 - r4
            java.lang.String r2 = G.b.k(r2)
            java.lang.String r3 = "failed a run in "
            java.lang.String r2 = r3.concat(r2)
            G.b.c(r1, r0, r2)
        L6b:
            throw r7
        L6c:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
    }
}
