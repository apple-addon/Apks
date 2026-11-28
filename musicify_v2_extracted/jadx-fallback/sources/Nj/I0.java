package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f13569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f13570c;

    public I0(Nj.C1706j0 r2, Nj.C1709l r3) {
            r1 = this;
            r0 = 0
            r1.f13568a = r0
            r1.<init>()
            r1.f13569b = r2
            r1.f13570c = r3
            return
    }

    public I0(Re.I1 r2, java.util.concurrent.atomic.AtomicReference r3) {
            r1 = this;
            r0 = 1
            r1.f13568a = r0
            r1.<init>()
            r1.f13569b = r3
            r1.f13570c = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            int r0 = r5.f13568a
            switch(r0) {
                case 0: goto L41;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f13569b
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0
            monitor-enter(r0)
            java.lang.Object r1 = r5.f13569b     // Catch: java.lang.Throwable -> L36
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1     // Catch: java.lang.Throwable -> L36
            java.lang.Object r2 = r5.f13570c     // Catch: java.lang.Throwable -> L36
            Re.I1 r2 = (Re.I1) r2     // Catch: java.lang.Throwable -> L36
            Re.R0 r2 = r2.f18141a     // Catch: java.lang.Throwable -> L36
            Re.j r3 = r2.f17595g     // Catch: java.lang.Throwable -> L36
            Re.b0 r2 = r2.o()     // Catch: java.lang.Throwable -> L36
            java.lang.String r2 = r2.p()     // Catch: java.lang.Throwable -> L36
            Re.S<java.lang.Double> r4 = Re.I.f17355c0     // Catch: java.lang.Throwable -> L36
            double r2 = r3.h(r2, r4)     // Catch: java.lang.Throwable -> L36
            java.lang.Double r2 = java.lang.Double.valueOf(r2)     // Catch: java.lang.Throwable -> L36
            r1.set(r2)     // Catch: java.lang.Throwable -> L36
            java.lang.Object r5 = r5.f13569b     // Catch: java.lang.Throwable -> L34
            java.util.concurrent.atomic.AtomicReference r5 = (java.util.concurrent.atomic.AtomicReference) r5     // Catch: java.lang.Throwable -> L34
            r5.notify()     // Catch: java.lang.Throwable -> L34
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
            return
        L34:
            r5 = move-exception
            goto L3f
        L36:
            r1 = move-exception
            java.lang.Object r5 = r5.f13569b     // Catch: java.lang.Throwable -> L34
            java.util.concurrent.atomic.AtomicReference r5 = (java.util.concurrent.atomic.AtomicReference) r5     // Catch: java.lang.Throwable -> L34
            r5.notify()     // Catch: java.lang.Throwable -> L34
            throw r1     // Catch: java.lang.Throwable -> L34
        L3f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
            throw r5
        L41:
            java.lang.Object r0 = r5.f13569b
            Nj.j0 r0 = (Nj.C1706j0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r5 = r5.f13570c
            Nj.l r5 = (Nj.C1709l) r5
            r5.C(r0, r1)
            return
    }
}
