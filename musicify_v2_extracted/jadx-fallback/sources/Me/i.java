package Me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends Me.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Me.n f12466b;

    public i(Me.n r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f12466b = r1
            r0.<init>()
            return
    }

    @Override // Me.e
    public final void b() {
            r7 = this;
            Me.n r7 = r7.f12466b
            java.lang.Object r0 = r7.f12477f
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicInteger r1 = r7.f12482k     // Catch: java.lang.Throwable -> L21
            int r1 = r1.get()     // Catch: java.lang.Throwable -> L21
            r2 = 0
            if (r1 <= 0) goto L23
            java.util.concurrent.atomic.AtomicInteger r1 = r7.f12482k     // Catch: java.lang.Throwable -> L21
            int r1 = r1.decrementAndGet()     // Catch: java.lang.Throwable -> L21
            if (r1 <= 0) goto L23
            Me.d r7 = r7.f12473b     // Catch: java.lang.Throwable -> L21
            java.lang.String r1 = "Leaving the connection open for other ongoing calls."
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L21
            r7.c(r1, r2)     // Catch: java.lang.Throwable -> L21
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            return
        L21:
            r7 = move-exception
            goto L6a
        L23:
            Lf.b r1 = r7.f12483m     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L3e
            Me.d r1 = r7.f12473b     // Catch: java.lang.Throwable -> L21
            java.lang.String r3 = "Unbind from service."
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L21
            r1.c(r3, r4)     // Catch: java.lang.Throwable -> L21
            android.content.Context r1 = r7.f12472a     // Catch: java.lang.Throwable -> L21
            Me.m r3 = r7.l     // Catch: java.lang.Throwable -> L21
            r1.unbindService(r3)     // Catch: java.lang.Throwable -> L21
            r7.f12478g = r2     // Catch: java.lang.Throwable -> L21
            r1 = 0
            r7.f12483m = r1     // Catch: java.lang.Throwable -> L21
            r7.l = r1     // Catch: java.lang.Throwable -> L21
        L3e:
            java.util.HashSet r1 = r7.f12476e     // Catch: java.lang.Throwable -> L21
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Throwable -> L21
        L44:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L21
            if (r3 == 0) goto L65
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L21
            Ve.l r3 = (Ve.l) r3     // Catch: java.lang.Throwable -> L21
            java.lang.String r4 = r7.f12474c     // Catch: java.lang.Throwable -> L21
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
