package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends java.util.concurrent.atomic.AtomicReference<java.util.concurrent.Future<?>> implements Ah.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.concurrent.FutureTask<java.lang.Void> f15066d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.concurrent.FutureTask<java.lang.Void> f15067e = null;
    private static final long serialVersionUID = 1811839108042568751L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Runnable f15068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Thread f15070c;

    static {
            java.util.concurrent.FutureTask r0 = new java.util.concurrent.FutureTask
            Fh.a$g r1 = Fh.a.f4429b
            r2 = 0
            r0.<init>(r1, r2)
            Oh.a.f15066d = r0
            java.util.concurrent.FutureTask r0 = new java.util.concurrent.FutureTask
            r0.<init>(r1, r2)
            Oh.a.f15067e = r0
            return
    }

    public a(java.lang.Runnable r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f15068a = r1
            r0.f15069b = r2
            return
    }

    public final void a(java.util.concurrent.Future<?> r3) {
            r2 = this;
        L0:
            java.lang.Object r0 = r2.get()
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            java.util.concurrent.FutureTask<java.lang.Void> r1 = Oh.a.f15066d
            if (r0 != r1) goto Lb
            goto L28
        Lb:
            java.util.concurrent.FutureTask<java.lang.Void> r1 = Oh.a.f15067e
            if (r0 != r1) goto L22
            java.lang.Thread r0 = r2.f15070c
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            if (r0 != r1) goto L1c
            r2 = 0
            r3.cancel(r2)
            goto L21
        L1c:
            boolean r2 = r2.f15069b
            r3.cancel(r2)
        L21:
            return
        L22:
            boolean r0 = r2.compareAndSet(r0, r3)
            if (r0 == 0) goto L0
        L28:
            return
    }

    @Override // Ah.b
    public final void dispose() {
            r3 = this;
            java.lang.Object r0 = r3.get()
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            java.util.concurrent.FutureTask<java.lang.Void> r1 = Oh.a.f15066d
            if (r0 == r1) goto L28
            java.util.concurrent.FutureTask<java.lang.Void> r1 = Oh.a.f15067e
            if (r0 == r1) goto L28
            boolean r1 = r3.compareAndSet(r0, r1)
            if (r1 == 0) goto L28
            if (r0 == 0) goto L28
            java.lang.Thread r1 = r3.f15070c
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            if (r1 != r2) goto L23
            r3 = 0
            r0.cancel(r3)
            return
        L23:
            boolean r3 = r3.f15069b
            r0.cancel(r3)
        L28:
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r1 = this;
            java.lang.Object r1 = r1.get()
            java.util.concurrent.Future r1 = (java.util.concurrent.Future) r1
            java.util.concurrent.FutureTask<java.lang.Void> r0 = Oh.a.f15066d
            if (r1 == r0) goto L11
            java.util.concurrent.FutureTask<java.lang.Void> r0 = Oh.a.f15067e
            if (r1 != r0) goto Lf
            goto L11
        Lf:
            r1 = 0
            return r1
        L11:
            r1 = 1
            return r1
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final java.lang.String toString() {
            r2 = this;
            java.lang.Object r0 = r2.get()
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0
            java.util.concurrent.FutureTask<java.lang.Void> r1 = Oh.a.f15066d
            if (r0 != r1) goto Ld
            java.lang.String r0 = "Finished"
            goto L2b
        Ld:
            java.util.concurrent.FutureTask<java.lang.Void> r1 = Oh.a.f15067e
            if (r0 != r1) goto L14
            java.lang.String r0 = "Disposed"
            goto L2b
        L14:
            java.lang.Thread r0 = r2.f15070c
            if (r0 == 0) goto L29
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Running on "
            r0.<init>(r1)
            java.lang.Thread r1 = r2.f15070c
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto L2b
        L29:
            java.lang.String r0 = "Waiting"
        L2b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r1.append(r2)
            java.lang.String r2 = "["
            r1.append(r2)
            r1.append(r0)
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            return r2
    }
}
