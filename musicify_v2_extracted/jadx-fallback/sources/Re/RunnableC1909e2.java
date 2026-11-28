package Re;

/* JADX INFO: renamed from: Re.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1909e2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReference f17816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f17817b;

    public RunnableC1909e2(Re.I1 r1, java.util.concurrent.atomic.AtomicReference r2) {
            r0 = this;
            r0.<init>()
            r0.f17816a = r2
            r0.f17817b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r5.f17816a
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicReference r1 = r5.f17816a     // Catch: java.lang.Throwable -> L28
            Re.I1 r2 = r5.f17817b     // Catch: java.lang.Throwable -> L28
            Re.R0 r2 = r2.f18141a     // Catch: java.lang.Throwable -> L28
            Re.j r3 = r2.f17595g     // Catch: java.lang.Throwable -> L28
            Re.b0 r2 = r2.o()     // Catch: java.lang.Throwable -> L28
            java.lang.String r2 = r2.p()     // Catch: java.lang.Throwable -> L28
            r3.getClass()     // Catch: java.lang.Throwable -> L28
            Re.S<java.lang.String> r4 = Re.I.f17346Z     // Catch: java.lang.Throwable -> L28
            java.lang.String r2 = r3.p(r2, r4)     // Catch: java.lang.Throwable -> L28
            r1.set(r2)     // Catch: java.lang.Throwable -> L28
            java.util.concurrent.atomic.AtomicReference r5 = r5.f17816a     // Catch: java.lang.Throwable -> L26
            r5.notify()     // Catch: java.lang.Throwable -> L26
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            return
        L26:
            r5 = move-exception
            goto L2f
        L28:
            r1 = move-exception
            java.util.concurrent.atomic.AtomicReference r5 = r5.f17816a     // Catch: java.lang.Throwable -> L26
            r5.notify()     // Catch: java.lang.Throwable -> L26
            throw r1     // Catch: java.lang.Throwable -> L26
        L2f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            throw r5
    }
}
