package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends Rf.C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Rf.C2018d f18253b;

    public F(Rf.C2018d r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f18253b = r1
            r0.<init>()
            return
    }

    @Override // Rf.C
    public final void b() {
            r7 = this;
            Rf.d r7 = r7.f18253b
            java.lang.Object r0 = r7.f18264f
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicInteger r1 = r7.l     // Catch: java.lang.Throwable -> L21
            int r1 = r1.get()     // Catch: java.lang.Throwable -> L21
            r2 = 0
            if (r1 <= 0) goto L23
            java.util.concurrent.atomic.AtomicInteger r1 = r7.l     // Catch: java.lang.Throwable -> L21
            int r1 = r1.decrementAndGet()     // Catch: java.lang.Throwable -> L21
            if (r1 <= 0) goto L23
            Rf.B r7 = r7.f18260b     // Catch: java.lang.Throwable -> L21
            java.lang.String r1 = "Leaving the connection open for other ongoing calls."
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L21
            r7.b(r1, r2)     // Catch: java.lang.Throwable -> L21
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            return
        L21:
            r7 = move-exception
            goto L6a
        L23:
            Rf.y r1 = r7.f18271n     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L3e
            Rf.B r1 = r7.f18260b     // Catch: java.lang.Throwable -> L21
            java.lang.String r3 = "Unbind from service."
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L21
            r1.b(r3, r4)     // Catch: java.lang.Throwable -> L21
            android.content.Context r1 = r7.f18259a     // Catch: java.lang.Throwable -> L21
            Rf.c r3 = r7.f18270m     // Catch: java.lang.Throwable -> L21
            r1.unbindService(r3)     // Catch: java.lang.Throwable -> L21
            r7.f18265g = r2     // Catch: java.lang.Throwable -> L21
            r1 = 0
            r7.f18271n = r1     // Catch: java.lang.Throwable -> L21
            r7.f18270m = r1     // Catch: java.lang.Throwable -> L21
        L3e:
            java.util.HashSet r1 = r7.f18263e     // Catch: java.lang.Throwable -> L21
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Throwable -> L21
        L44:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L21
            if (r3 == 0) goto L65
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L21
            Ve.l r3 = (Ve.l) r3     // Catch: java.lang.Throwable -> L21
            java.lang.String r4 = r7.f18261c     // Catch: java.lang.Throwable -> L21
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L21
            android.os.RemoteException r5 = new android.os.RemoteException     // Catch: java.lang.Throwable -> L21
            java.lang.String r6 = " : Binder has died."
            java.lang.String r4 = r4.concat(r6)     // Catch: java.lang.Throwable -> L21
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L21
            r3.c(r5)     // Catch: java.lang.Throwable -> L21
            goto L44
        L65:
            r1.clear()     // Catch: java.lang.Throwable -> L21
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            return
        L6a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            throw r7
    }
}
