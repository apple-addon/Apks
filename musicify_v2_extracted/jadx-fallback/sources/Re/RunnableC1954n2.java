package Re;

/* JADX INFO: renamed from: Re.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1954n2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18013c;

    public RunnableC1954n2(Re.I1 r2, java.util.concurrent.atomic.AtomicReference r3) {
            r1 = this;
            r0 = 0
            r1.f18011a = r0
            r1.<init>()
            r1.f18012b = r3
            r1.f18013c = r2
            return
    }

    public /* synthetic */ RunnableC1954n2(p186ie.t r2, p186ie.w r3) {
            r1 = this;
            r0 = 1
            r1.f18011a = r0
            r1.<init>()
            r1.f18012b = r2
            r1.f18013c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            int r0 = r5.f18011a
            switch(r0) {
                case 0: goto L34;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f18012b
            ie.t r0 = (p186ie.t) r0
            java.lang.Object r5 = r5.f18013c
            ie.w r5 = (p186ie.w) r5
            int r5 = r5.f59831a
            monitor-enter(r0)
            android.util.SparseArray r1 = r0.f59827e     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L2f
            ie.w r1 = (p186ie.w) r1     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto L2d
            android.util.SparseArray r2 = r0.f59827e     // Catch: java.lang.Throwable -> L2f
            r2.remove(r5)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r5 = "Timed out waiting for response"
            ie.x r2 = new ie.x     // Catch: java.lang.Throwable -> L2f
            r3 = 0
            r2.<init>(r5, r3)     // Catch: java.lang.Throwable -> L2f
            r1.c(r2)     // Catch: java.lang.Throwable -> L2f
            r0.c()     // Catch: java.lang.Throwable -> L2f
        L2d:
            monitor-exit(r0)
            goto L31
        L2f:
            r5 = move-exception
            goto L32
        L31:
            return
        L32:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2f
            throw r5
        L34:
            java.lang.Object r0 = r5.f18012b
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0
            monitor-enter(r0)
            java.lang.Object r1 = r5.f18012b     // Catch: java.lang.Throwable -> L65
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1     // Catch: java.lang.Throwable -> L65
            java.lang.Object r2 = r5.f18013c     // Catch: java.lang.Throwable -> L65
            Re.I1 r2 = (Re.I1) r2     // Catch: java.lang.Throwable -> L65
            Re.R0 r2 = r2.f18141a     // Catch: java.lang.Throwable -> L65
            Re.j r3 = r2.f17595g     // Catch: java.lang.Throwable -> L65
            Re.b0 r2 = r2.o()     // Catch: java.lang.Throwable -> L65
            java.lang.String r2 = r2.p()     // Catch: java.lang.Throwable -> L65
            Re.S<java.lang.Integer> r4 = Re.I.f17352b0     // Catch: java.lang.Throwable -> L65
            int r2 = r3.m(r2, r4)     // Catch: java.lang.Throwable -> L65
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L65
            r1.set(r2)     // Catch: java.lang.Throwable -> L65
            java.lang.Object r5 = r5.f18012b     // Catch: java.lang.Throwable -> L63
            java.util.concurrent.atomic.AtomicReference r5 = (java.util.concurrent.atomic.AtomicReference) r5     // Catch: java.lang.Throwable -> L63
            r5.notify()     // Catch: java.lang.Throwable -> L63
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L63
            return
        L63:
            r5 = move-exception
            goto L6e
        L65:
            r1 = move-exception
            java.lang.Object r5 = r5.f18012b     // Catch: java.lang.Throwable -> L63
            java.util.concurrent.atomic.AtomicReference r5 = (java.util.concurrent.atomic.AtomicReference) r5     // Catch: java.lang.Throwable -> L63
            r5.notify()     // Catch: java.lang.Throwable -> L63
            throw r1     // Catch: java.lang.Throwable -> L63
        L6e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L63
            throw r5
    }
}
