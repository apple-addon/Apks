package Tj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> implements Zf.q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nj.N f21554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zf.v<java.lang.Object> f21555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21556c;

    public b(Nj.N r1) {
            r0 = this;
            r0.<init>()
            r0.f21554a = r1
            Zf.v r1 = new Zf.v
            r1.<init>()
            r0.f21555b = r1
            return
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r2) {
            r1 = this;
            Zf.v<java.lang.Object> r0 = r1.f21555b
            boolean r2 = r0.cancel(r2)
            if (r2 == 0) goto L10
            Nj.N r1 = r1.f21554a
            r2 = 0
            r1.a(r2)
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // java.util.concurrent.Future
    public final T get() {
            r1 = this;
            Zf.v<java.lang.Object> r1 = r1.f21555b
            java.lang.Object r1 = r1.get()
            boolean r0 = r1 instanceof Tj.a
            if (r0 != 0) goto Lb
            return r1
        Lb:
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            r0.<init>()
            Tj.a r1 = (Tj.a) r1
            java.util.concurrent.CancellationException r1 = r1.f21553a
            java.lang.Throwable r1 = r0.initCause(r1)
            throw r1
    }

    @Override // java.util.concurrent.Future
    public final T get(long r1, java.util.concurrent.TimeUnit r3) {
            r0 = this;
            Zf.v<java.lang.Object> r0 = r0.f21555b
            java.lang.Object r0 = r0.get(r1, r3)
            boolean r1 = r0 instanceof Tj.a
            if (r1 != 0) goto Lb
            return r0
        Lb:
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            r1.<init>()
            Tj.a r0 = (Tj.a) r0
            java.util.concurrent.CancellationException r0 = r0.f21553a
            java.lang.Throwable r0 = r1.initCause(r0)
            throw r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
            r3 = this;
            Zf.v<java.lang.Object> r0 = r3.f21555b
            java.lang.Object r0 = r0.f28391a
            boolean r0 = r0 instanceof Zf.b.C0323b
            r1 = 1
            if (r0 != 0) goto L28
            Zf.v<java.lang.Object> r0 = r3.f21555b
            boolean r0 = r0.isDone()
            r2 = 0
            if (r0 == 0) goto L27
            boolean r0 = r3.f21556c
            if (r0 != 0) goto L27
            Zf.v<java.lang.Object> r0 = r3.f21555b     // Catch: java.util.concurrent.ExecutionException -> L1f java.util.concurrent.CancellationException -> L23
            java.lang.Object r0 = Zf.x.a(r0)     // Catch: java.util.concurrent.ExecutionException -> L1f java.util.concurrent.CancellationException -> L23
            boolean r3 = r0 instanceof Tj.a     // Catch: java.util.concurrent.ExecutionException -> L1f java.util.concurrent.CancellationException -> L23
            goto L24
        L1f:
            r3.f21556c = r1
            r3 = r2
            goto L24
        L23:
            r3 = r1
        L24:
            if (r3 == 0) goto L27
            goto L28
        L27:
            r1 = r2
        L28:
            return r1
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
            r0 = this;
            Zf.v<java.lang.Object> r0 = r0.f21555b
            boolean r0 = r0.isDone()
            return r0
    }

    @Override // Zf.q
    public final void o(java.lang.Runnable r1, java.util.concurrent.Executor r2) {
            r0 = this;
            Zf.v<java.lang.Object> r0 = r0.f21555b
            r0.o(r1, r2)
            return
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.String r0 = "SUCCESS, result=["
            java.lang.String r1 = "CANCELLED, cause=["
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = super.toString()
            r2.append(r3)
            java.lang.String r3 = "[status="
            r2.append(r3)
            Zf.v<java.lang.Object> r5 = r5.f21555b
            boolean r3 = r5.isDone()
            r4 = 93
            if (r3 == 0) goto L8f
            java.lang.Object r5 = Zf.x.a(r5)     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            boolean r3 = r5 instanceof Tj.a     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            if (r3 == 0) goto L42
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            Tj.a r5 = (Tj.a) r5     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            java.util.concurrent.CancellationException r5 = r5.f21553a     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            r0.append(r5)     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            r0.append(r4)     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            r2.append(r5)     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            goto La3
        L3e:
            r5 = move-exception
            goto L55
        L40:
            r5 = move-exception
            goto L70
        L42:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            r1.append(r5)     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            r1.append(r4)     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            r2.append(r5)     // Catch: java.lang.Throwable -> L3e java.util.concurrent.ExecutionException -> L40 java.util.concurrent.CancellationException -> L89
            goto La3
        L55:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UNKNOWN, cause=["
            r0.<init>(r1)
            java.lang.Class r5 = r5.getClass()
            r0.append(r5)
            java.lang.String r5 = " thrown from get()]"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r2.append(r5)
            goto La3
        L70:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FAILURE, cause=["
            r0.<init>(r1)
            java.lang.Throwable r5 = r5.getCause()
            r0.append(r5)
            r0.append(r4)
            java.lang.String r5 = r0.toString()
            r2.append(r5)
            goto La3
        L89:
            java.lang.String r5 = "CANCELLED"
            r2.append(r5)
            goto La3
        L8f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PENDING, delegate=["
            r0.<init>(r1)
            r0.append(r5)
            r0.append(r4)
            java.lang.String r5 = r0.toString()
            r2.append(r5)
        La3:
            r2.append(r4)
            java.lang.String r5 = r2.toString()
            return r5
    }
}
