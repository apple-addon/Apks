package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends Rf.C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ve.l f18250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Mf.o f18251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Rf.C2018d f18252d;

    public E(Rf.C2018d r1, Ve.l r2, Ve.l r3, Mf.o r4) {
            r0 = this;
            r0.f18250b = r3
            r0.f18251c = r4
            java.util.Objects.requireNonNull(r1)
            r0.f18252d = r1
            r0.<init>(r2)
            return
    }

    @Override // Rf.C
    public final void b() {
            r5 = this;
            Rf.d r0 = r5.f18252d
            java.lang.Object r1 = r0.f18264f
            monitor-enter(r1)
            Ve.l r2 = r5.f18250b     // Catch: java.lang.Throwable -> L29
            java.util.HashSet r3 = r0.f18263e     // Catch: java.lang.Throwable -> L29
            r3.add(r2)     // Catch: java.lang.Throwable -> L29
            Ve.F r3 = r2.f24187a     // Catch: java.lang.Throwable -> L29
            E8.h r4 = new E8.h     // Catch: java.lang.Throwable -> L29
            r4.<init>(r0, r2)     // Catch: java.lang.Throwable -> L29
            r3.b(r4)     // Catch: java.lang.Throwable -> L29
            java.util.concurrent.atomic.AtomicInteger r2 = r0.l     // Catch: java.lang.Throwable -> L29
            int r2 = r2.getAndIncrement()     // Catch: java.lang.Throwable -> L29
            if (r2 <= 0) goto L2b
            Rf.B r2 = r0.f18260b     // Catch: java.lang.Throwable -> L29
            java.lang.String r3 = "Already connected to the service."
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L29
            r2.b(r3, r4)     // Catch: java.lang.Throwable -> L29
            goto L2b
        L29:
            r5 = move-exception
            goto L32
        L2b:
            Mf.o r5 = r5.f18251c     // Catch: java.lang.Throwable -> L29
            Rf.C2018d.b(r0, r5)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L29
            return
        L32:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L29
            throw r5
    }
}
