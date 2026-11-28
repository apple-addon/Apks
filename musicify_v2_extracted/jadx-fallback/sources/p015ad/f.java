package p015ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f<R> implements java.util.concurrent.Future, p037bd.i, p015ad.g<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public R f29013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p015ad.d f29014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Kc.q f29018f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    static {
            return
    }

    @Override // Xc.f
    public final void a() {
            r0 = this;
            return
    }

    @Override // p037bd.i
    public final synchronized void b(p015ad.d r1) {
            r0 = this;
            monitor-enter(r0)
            r0.f29014b = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    @Override // p015ad.g
    public final synchronized void c(java.lang.Object r1, java.lang.Object r2, Ic.a r3, boolean r4) {
            r0 = this;
            monitor-enter(r0)
            r2 = 1
            r0.f29016d = r2     // Catch: java.lang.Throwable -> Lb
            r0.f29013a = r1     // Catch: java.lang.Throwable -> Lb
            r0.notifyAll()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)
            return
        Lb:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r3) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.isDone()     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto Lc
            r3 = 0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            return r3
        La:
            r3 = move-exception
            goto L21
        Lc:
            r0 = 1
            r2.f29015c = r0     // Catch: java.lang.Throwable -> La
            r2.notifyAll()     // Catch: java.lang.Throwable -> La
            r1 = 0
            if (r3 == 0) goto L1a
            ad.d r3 = r2.f29014b     // Catch: java.lang.Throwable -> La
            r2.f29014b = r1     // Catch: java.lang.Throwable -> La
            r1 = r3
        L1a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            if (r1 == 0) goto L20
            r1.clear()
        L20:
            return r0
        L21:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r3
    }

    @Override // p037bd.i
    public final synchronized void d(java.lang.Object r1) {
            r0 = this;
            monitor-enter(r0)
            monitor-exit(r0)
            return
    }

    @Override // p037bd.i
    public final void e(p015ad.i r1) {
            r0 = this;
            return
    }

    @Override // p037bd.i
    public final void f(android.graphics.drawable.Drawable r1) {
            r0 = this;
            return
    }

    @Override // p037bd.i
    public final void g(android.graphics.drawable.Drawable r1) {
            r0 = this;
            return
    }

    @Override // java.util.concurrent.Future
    public final R get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
            r1 = this;
            r0 = 0
            java.lang.Object r1 = r1.l(r0)     // Catch: java.util.concurrent.TimeoutException -> L6
            return r1
        L6:
            r1 = move-exception
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.concurrent.Future
    public final R get(long r1, java.util.concurrent.TimeUnit r3) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
            r0 = this;
            long r1 = r3.toMillis(r1)
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Object r0 = r0.l(r1)
            return r0
    }

    @Override // p037bd.i
    public final synchronized p015ad.d getRequest() {
            r1 = this;
            monitor-enter(r1)
            ad.d r0 = r1.f29014b     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    @Override // p037bd.i
    public final void h(p015ad.i r1) {
            r0 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1.c(r0, r0)
            return
    }

    @Override // p037bd.i
    public final synchronized void i(android.graphics.drawable.Drawable r1) {
            r0 = this;
            monitor-enter(r0)
            monitor-exit(r0)
            return
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isCancelled() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f29015c     // Catch: java.lang.Throwable -> L5
            monitor-exit(r1)
            return r0
        L5:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5
            throw r0
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isDone() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f29015c     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            boolean r0 = r1.f29016d     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            boolean r0 = r1.f29017e     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Le
            goto L12
        Le:
            r0 = 0
            goto L13
        L10:
            r0 = move-exception
            goto L15
        L12:
            r0 = 1
        L13:
            monitor-exit(r1)
            return r0
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
    }

    @Override // p015ad.g
    public final synchronized void j(Kc.q r1, java.lang.Object r2, p037bd.i r3) {
            r0 = this;
            monitor-enter(r0)
            r2 = 1
            r0.f29017e = r2     // Catch: java.lang.Throwable -> Lb
            r0.f29018f = r1     // Catch: java.lang.Throwable -> Lb
            r0.notifyAll()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)
            return
        Lb:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
    }

    @Override // Xc.f
    public final void k() {
            r0 = this;
            return
    }

    public final synchronized R l(java.lang.Long r5) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.isDone()     // Catch: java.lang.Throwable -> L31
            if (r0 != 0) goto L21
            char[] r0 = p103ed.l.f57242a     // Catch: java.lang.Throwable -> L31
            android.os.Looper r0 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L31
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L31
            if (r0 != r1) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 != 0) goto L19
            goto L21
        L19:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = "You must call this method on a background thread"
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L31
            throw r5     // Catch: java.lang.Throwable -> L31
        L21:
            boolean r0 = r4.f29015c     // Catch: java.lang.Throwable -> L31
            if (r0 != 0) goto L98
            boolean r0 = r4.f29017e     // Catch: java.lang.Throwable -> L31
            if (r0 != 0) goto L90
            boolean r0 = r4.f29016d     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L33
            R r5 = r4.f29013a     // Catch: java.lang.Throwable -> L31
            monitor-exit(r4)
            return r5
        L31:
            r5 = move-exception
            goto L9e
        L33:
            r0 = 0
            if (r5 != 0) goto L3b
            r4.wait(r0)     // Catch: java.lang.Throwable -> L31
            goto L60
        L3b:
            long r2 = r5.longValue()     // Catch: java.lang.Throwable -> L31
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L60
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L31
            long r2 = r5.longValue()     // Catch: java.lang.Throwable -> L31
            long r2 = r2 + r0
        L4c:
            boolean r5 = r4.isDone()     // Catch: java.lang.Throwable -> L31
            if (r5 != 0) goto L60
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 >= 0) goto L60
            long r0 = r2 - r0
            r4.wait(r0)     // Catch: java.lang.Throwable -> L31
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L31
            goto L4c
        L60:
            boolean r5 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L31
            if (r5 != 0) goto L8a
            boolean r5 = r4.f29017e     // Catch: java.lang.Throwable -> L31
            if (r5 != 0) goto L82
            boolean r5 = r4.f29015c     // Catch: java.lang.Throwable -> L31
            if (r5 != 0) goto L7c
            boolean r5 = r4.f29016d     // Catch: java.lang.Throwable -> L31
            if (r5 == 0) goto L76
            R r5 = r4.f29013a     // Catch: java.lang.Throwable -> L31
            monitor-exit(r4)
            return r5
        L76:
            java.util.concurrent.TimeoutException r5 = new java.util.concurrent.TimeoutException     // Catch: java.lang.Throwable -> L31
            r5.<init>()     // Catch: java.lang.Throwable -> L31
            throw r5     // Catch: java.lang.Throwable -> L31
        L7c:
            java.util.concurrent.CancellationException r5 = new java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L31
            r5.<init>()     // Catch: java.lang.Throwable -> L31
            throw r5     // Catch: java.lang.Throwable -> L31
        L82:
            java.util.concurrent.ExecutionException r5 = new java.util.concurrent.ExecutionException     // Catch: java.lang.Throwable -> L31
            Kc.q r0 = r4.f29018f     // Catch: java.lang.Throwable -> L31
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L31
            throw r5     // Catch: java.lang.Throwable -> L31
        L8a:
            java.lang.InterruptedException r5 = new java.lang.InterruptedException     // Catch: java.lang.Throwable -> L31
            r5.<init>()     // Catch: java.lang.Throwable -> L31
            throw r5     // Catch: java.lang.Throwable -> L31
        L90:
            java.util.concurrent.ExecutionException r5 = new java.util.concurrent.ExecutionException     // Catch: java.lang.Throwable -> L31
            Kc.q r0 = r4.f29018f     // Catch: java.lang.Throwable -> L31
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L31
            throw r5     // Catch: java.lang.Throwable -> L31
        L98:
            java.util.concurrent.CancellationException r5 = new java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L31
            r5.<init>()     // Catch: java.lang.Throwable -> L31
            throw r5     // Catch: java.lang.Throwable -> L31
        L9e:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L31
            throw r5
    }

    @Override // Xc.f
    public final void onDestroy() {
            r0 = this;
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            java.lang.String r2 = "[status="
            java.lang.String r0 = J3.B.a(r0, r1, r2)
            monitor-enter(r3)
            boolean r1 = r3.f29015c     // Catch: java.lang.Throwable -> L18
            r2 = 0
            if (r1 == 0) goto L1a
            java.lang.String r1 = "CANCELLED"
            goto L2c
        L18:
            r0 = move-exception
            goto L53
        L1a:
            boolean r1 = r3.f29017e     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L21
            java.lang.String r1 = "FAILURE"
            goto L2c
        L21:
            boolean r1 = r3.f29016d     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L28
            java.lang.String r1 = "SUCCESS"
            goto L2c
        L28:
            java.lang.String r1 = "PENDING"
            ad.d r2 = r3.f29014b     // Catch: java.lang.Throwable -> L18
        L2c:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L18
            if (r2 == 0) goto L4c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", request=["
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = "]]"
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            return r3
        L4c:
            java.lang.String r3 = "]"
            java.lang.String r3 = J3.C1334e.a(r0, r1, r3)
            return r3
        L53:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L18
            throw r0
    }
}
