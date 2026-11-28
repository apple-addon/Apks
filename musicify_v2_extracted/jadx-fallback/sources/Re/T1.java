package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17640c;

    public /* synthetic */ T1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f17638a = r2
            r0.f17639b = r3
            r0.f17640c = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            int r0 = r5.f17638a
            switch(r0) {
                case 0: goto L6a;
                case 1: goto L25;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f17639b
            android.view.View r0 = (android.view.View) r0
            int r1 = r0.getLeft()
            java.lang.Object r5 = r5.f17640c
            androidx.appcompat.widget.b r5 = (androidx.appcompat.widget.b) r5
            int r2 = r5.getWidth()
            int r0 = r0.getWidth()
            int r2 = r2 - r0
            int r2 = r2 / 2
            int r1 = r1 - r2
            r0 = 0
            r5.smoothScrollTo(r1, r0)
            r0 = 0
            r5.f29812a = r0
            return
        L25:
            java.lang.Object r0 = r5.f17640c
            Re.n3 r0 = (Re.ServiceConnectionC1955n3) r0
            monitor-enter(r0)
            java.lang.Object r1 = r5.f17640c     // Catch: java.lang.Throwable -> L64
            Re.n3 r1 = (Re.ServiceConnectionC1955n3) r1     // Catch: java.lang.Throwable -> L64
            r2 = 0
            r1.f18014a = r2     // Catch: java.lang.Throwable -> L64
            java.lang.Object r1 = r5.f17640c     // Catch: java.lang.Throwable -> L64
            Re.n3 r1 = (Re.ServiceConnectionC1955n3) r1     // Catch: java.lang.Throwable -> L64
            Re.K2 r1 = r1.f18016c     // Catch: java.lang.Throwable -> L64
            boolean r1 = r1.w()     // Catch: java.lang.Throwable -> L64
            if (r1 != 0) goto L66
            java.lang.Object r1 = r5.f17640c     // Catch: java.lang.Throwable -> L64
            Re.n3 r1 = (Re.ServiceConnectionC1955n3) r1     // Catch: java.lang.Throwable -> L64
            Re.K2 r1 = r1.f18016c     // Catch: java.lang.Throwable -> L64
            Re.m0 r1 = r1.j()     // Catch: java.lang.Throwable -> L64
            Re.o0 r1 = r1.f17997y     // Catch: java.lang.Throwable -> L64
            java.lang.String r2 = "Connected to remote service"
            r1.b(r2)     // Catch: java.lang.Throwable -> L64
            java.lang.Object r1 = r5.f17640c     // Catch: java.lang.Throwable -> L64
            Re.n3 r1 = (Re.ServiceConnectionC1955n3) r1     // Catch: java.lang.Throwable -> L64
            Re.K2 r1 = r1.f18016c     // Catch: java.lang.Throwable -> L64
            java.lang.Object r5 = r5.f17639b     // Catch: java.lang.Throwable -> L64
            Re.U r5 = (Re.U) r5     // Catch: java.lang.Throwable -> L64
            r1.g()     // Catch: java.lang.Throwable -> L64
            r1.f17447d = r5     // Catch: java.lang.Throwable -> L64
            r1.A()     // Catch: java.lang.Throwable -> L64
            r1.z()     // Catch: java.lang.Throwable -> L64
            goto L66
        L64:
            r5 = move-exception
            goto L68
        L66:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L64
            return
        L68:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L64
            throw r5
        L6a:
            java.lang.Object r0 = r5.f17639b
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0
            monitor-enter(r0)
            java.lang.Object r1 = r5.f17639b     // Catch: java.lang.Throwable -> L9e
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r2 = r5.f17640c     // Catch: java.lang.Throwable -> L9e
            Re.I1 r2 = (Re.I1) r2     // Catch: java.lang.Throwable -> L9e
            Re.R0 r2 = r2.f18141a     // Catch: java.lang.Throwable -> L9e
            Re.j r3 = r2.f17595g     // Catch: java.lang.Throwable -> L9e
            Re.b0 r2 = r2.o()     // Catch: java.lang.Throwable -> L9e
            java.lang.String r2 = r2.p()     // Catch: java.lang.Throwable -> L9e
            r3.getClass()     // Catch: java.lang.Throwable -> L9e
            Re.S<java.lang.Boolean> r4 = Re.I.f17344Y     // Catch: java.lang.Throwable -> L9e
            boolean r2 = r3.r(r2, r4)     // Catch: java.lang.Throwable -> L9e
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L9e
            r1.set(r2)     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r5 = r5.f17639b     // Catch: java.lang.Throwable -> L9c
            java.util.concurrent.atomic.AtomicReference r5 = (java.util.concurrent.atomic.AtomicReference) r5     // Catch: java.lang.Throwable -> L9c
            r5.notify()     // Catch: java.lang.Throwable -> L9c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9c
            return
        L9c:
            r5 = move-exception
            goto La7
        L9e:
            r1 = move-exception
            java.lang.Object r5 = r5.f17639b     // Catch: java.lang.Throwable -> L9c
            java.util.concurrent.atomic.AtomicReference r5 = (java.util.concurrent.atomic.AtomicReference) r5     // Catch: java.lang.Throwable -> L9c
            r5.notify()     // Catch: java.lang.Throwable -> L9c
            throw r1     // Catch: java.lang.Throwable -> L9c
        La7:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9c
            throw r5
    }
}
