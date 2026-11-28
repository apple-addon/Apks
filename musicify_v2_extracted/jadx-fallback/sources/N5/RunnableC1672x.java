package N5;

/* JADX INFO: renamed from: N5.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1672x implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f13125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f13126c;

    public RunnableC1672x(Zf.q r1, Nj.C1709l r2, int r3) {
            r0 = this;
            r0.f13124a = r3
            switch(r3) {
                case 1: goto Ld;
                default: goto L5;
            }
        L5:
            r0.<init>()
            r0.f13125b = r1
            r0.f13126c = r2
            return
        Ld:
            if (r1 == 0) goto L17
            r0.<init>()
            r0.f13125b = r1
            r0.f13126c = r2
            return
        L17:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "futureToObserve"
            java.lang.String r1 = kotlin.jvm.internal.l.j(r1)
            r0.<init>(r1)
            java.lang.Class<kotlin.jvm.internal.l> r1 = kotlin.jvm.internal.l.class
            java.lang.String r1 = r1.getName()
            kotlin.jvm.internal.l.k(r0, r1)
            throw r0
    }

    public RunnableC1672x(p245le.h0 r2, p245le.C5413s r3) {
            r1 = this;
            r0 = 2
            r1.f13124a = r0
            r1.<init>()
            r1.f13125b = r3
            java.util.Objects.requireNonNull(r2)
            r1.f13126c = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f13124a
            switch(r0) {
                case 0: goto L72;
                case 1: goto L39;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f13126c
            le.h0 r0 = (p245le.h0) r0
            int r1 = r0.f64429b
            java.lang.Object r3 = r3.f13125b
            le.s r3 = (p245le.C5413s) r3
            if (r1 <= 0) goto L20
            android.os.Bundle r1 = r0.f64430c
            if (r1 == 0) goto L1c
            java.lang.String r2 = "ConnectionlessLifecycleHelper"
            android.os.Bundle r1 = r1.getBundle(r2)
            goto L1d
        L1c:
            r1 = 0
        L1d:
            r3.c(r1)
        L20:
            int r1 = r0.f64429b
            r2 = 2
            if (r1 < r2) goto L28
            r3.f()
        L28:
            int r1 = r0.f64429b
            r2 = 3
            if (r1 < r2) goto L30
            r3.d()
        L30:
            int r0 = r0.f64429b
            r1 = 4
            if (r0 < r1) goto L38
            r3.g()
        L38:
            return
        L39:
            java.lang.Object r0 = r3.f13125b
            Zf.q r0 = (Zf.q) r0
            boolean r1 = r0.isCancelled()
            java.lang.Object r3 = r3.f13126c
            Nj.l r3 = (Nj.C1709l) r3
            if (r1 == 0) goto L4c
            r0 = 0
            r3.q(r0)
            goto L62
        L4c:
            java.lang.Object r0 = T1.b.r(r0)     // Catch: java.util.concurrent.ExecutionException -> L54
            r3.resumeWith(r0)     // Catch: java.util.concurrent.ExecutionException -> L54
            goto L62
        L54:
            r0 = move-exception
            java.lang.Throwable r0 = r0.getCause()
            if (r0 == 0) goto L63
            ai.q$a r0 = p020ai.r.a(r0)
            r3.resumeWith(r0)
        L62:
            return
        L63:
            ai.i r3 = new ai.i
            r3.<init>()
            java.lang.Class<kotlin.jvm.internal.l> r0 = kotlin.jvm.internal.l.class
            java.lang.String r0 = r0.getName()
            kotlin.jvm.internal.l.k(r3, r0)
            throw r3
        L72:
            java.lang.Object r0 = r3.f13125b
            Zf.q r0 = (Zf.q) r0
            boolean r1 = r0.isCancelled()
            java.lang.Object r3 = r3.f13126c
            Nj.l r3 = (Nj.C1709l) r3
            if (r1 == 0) goto L85
            r0 = 0
            r3.q(r0)
            goto L9c
        L85:
            java.lang.Object r0 = N5.p0.b(r0)     // Catch: java.util.concurrent.ExecutionException -> L8d
            r3.resumeWith(r0)     // Catch: java.util.concurrent.ExecutionException -> L8d
            goto L9c
        L8d:
            r0 = move-exception
            java.lang.Throwable r0 = r0.getCause()
            kotlin.jvm.internal.l.d(r0)
            ai.q$a r0 = p020ai.r.a(r0)
            r3.resumeWith(r0)
        L9c:
            return
    }
}
