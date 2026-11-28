package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P0 extends Nj.AbstractC1731w0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f13576g = null;
    private volatile /* synthetic */ int _state$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Thread f13577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Nj.InterfaceC1688a0 f13578f;

    static {
            java.lang.Class<Nj.P0> r0 = Nj.P0.class
            java.lang.String r1 = "_state$volatile"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            Nj.P0.f13576g = r0
            return
    }

    public P0() {
            r1 = this;
            r1.<init>()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r1.f13577e = r0
            return
    }

    public static void l(int r3) {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal state "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    @Override // Nj.AbstractC1731w0
    public final boolean i() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Nj.AbstractC1731w0
    public final void j(java.lang.Throwable r4) {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = Nj.P0.f13576g
            int r0 = r4.get(r3)
            r1 = 3
            r2 = 2
            if (r0 == 0) goto L18
            r3 = 1
            if (r0 == r3) goto L17
            if (r0 == r2) goto L17
            if (r0 != r1) goto L12
            goto L17
        L12:
            l(r0)
            r3 = 0
            throw r3
        L17:
            return
        L18:
            boolean r0 = r4.compareAndSet(r3, r0, r2)
            if (r0 == 0) goto L0
            java.lang.Thread r0 = r3.f13577e
            r0.interrupt()
            r4.set(r3, r1)
            return
    }

    public final void k() {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Nj.P0.f13576g
            int r1 = r0.get(r3)
            if (r1 == 0) goto L17
            r0 = 2
            if (r1 == r0) goto L0
            r3 = 3
            if (r1 != r3) goto L12
            java.lang.Thread.interrupted()
            return
        L12:
            l(r1)
            r3 = 0
            throw r3
        L17:
            r2 = 1
            boolean r0 = r0.compareAndSet(r3, r1, r2)
            if (r0 == 0) goto L0
            Nj.a0 r3 = r3.f13578f
            if (r3 == 0) goto L25
            r3.dispose()
        L25:
            return
    }
}
