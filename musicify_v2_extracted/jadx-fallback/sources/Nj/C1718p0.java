package Nj;

/* JADX INFO: renamed from: Nj.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1718p0 extends Nj.AbstractC1731w0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f13649f = null;
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Nj.C1729v0 f13650e;

    static {
            java.lang.Class<Nj.p0> r0 = Nj.C1718p0.class
            java.lang.String r1 = "_invoked$volatile"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            Nj.C1718p0.f13649f = r0
            return
    }

    public C1718p0(Nj.C1729v0 r1) {
            r0 = this;
            r0.<init>()
            r0.f13650e = r1
            return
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
            r0 = 1
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Nj.C1718p0.f13649f
            r2 = 0
            boolean r0 = r1.compareAndSet(r3, r2, r0)
            if (r0 == 0) goto Lf
            Nj.v0 r3 = r3.f13650e
            r3.invoke(r4)
        Lf:
            return
    }
}
