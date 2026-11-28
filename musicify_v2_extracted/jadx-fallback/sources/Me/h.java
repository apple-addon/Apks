package Me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends Me.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ve.l f12463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Me.e f12464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Me.n f12465d;

    public h(Me.n r1, Ve.l r2, Ve.l r3, Me.e r4) {
            r0 = this;
            r0.f12463b = r3
            r0.f12464c = r4
            java.util.Objects.requireNonNull(r1)
            r0.f12465d = r1
            r0.<init>(r2)
            return
    }

    @Override // Me.e
    public final void b() {
            r5 = this;
            Me.n r0 = r5.f12465d
            java.lang.Object r1 = r0.f12477f
            monitor-enter(r1)
            Ve.l r2 = r5.f12463b     // Catch: java.lang.Throwable -> L29
            java.util.HashSet r3 = r0.f12476e     // Catch: java.lang.Throwable -> L29
            r3.add(r2)     // Catch: java.lang.Throwable -> L29
            Ve.F r3 = r2.f24187a     // Catch: java.lang.Throwable -> L29
            Me.g r4 = new Me.g     // Catch: java.lang.Throwable -> L29
            r4.<init>(r0, r2)     // Catch: java.lang.Throwable -> L29
            r3.b(r4)     // Catch: java.lang.Throwable -> L29
            java.util.concurrent.atomic.AtomicInteger r2 = r0.f12482k     // Catch: java.lang.Throwable -> L29
            int r2 = r2.getAndIncrement()     // Catch: java.lang.Throwable -> L29
            if (r2 <= 0) goto L2b
            Me.d r2 = r0.f12473b     // Catch: java.lang.Throwable -> L29
            java.lang.String r3 = "Already connected to the service."
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L29
            r2.c(r3, r4)     // Catch: java.lang.Throwable -> L29
            goto L2b
        L29:
            r5 = move-exception
            goto L32
        L2b:
            Me.e r5 = r5.f12464c     // Catch: java.lang.Throwable -> L29
            Me.n.b(r0, r5)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L29
            return
        L32:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L29
            throw r5
    }
}
