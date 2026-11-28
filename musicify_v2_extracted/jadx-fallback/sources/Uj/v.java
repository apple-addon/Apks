package Uj;

import Uj.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class v<S extends Uj.v<S>> extends Uj.AbstractC2504c<S> implements Nj.E0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f22961d = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22962c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    static {
            java.lang.Class<Uj.v> r0 = Uj.v.class
            java.lang.String r1 = "cleanedAndPointers$volatile"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            Uj.v.f22961d = r0
            return
    }

    public v(long r1, S r3, int r4) {
            r0 = this;
            r0.<init>(r3)
            r0.f22962c = r1
            int r1 = r4 << 16
            r0.cleanedAndPointers$volatile = r1
            return
    }

    @Override // Uj.AbstractC2504c
    public final boolean d() {
            r2 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Uj.v.f22961d
            int r0 = r0.get(r2)
            int r1 = r2.g()
            if (r0 != r1) goto L15
            Uj.c r2 = r2.c()
            if (r2 != 0) goto L13
            goto L15
        L13:
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    public final boolean f() {
            r2 = this;
            r0 = -65536(0xffffffffffff0000, float:NaN)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Uj.v.f22961d
            int r0 = r1.addAndGet(r2, r0)
            int r1 = r2.g()
            if (r0 != r1) goto L17
            Uj.c r2 = r2.c()
            if (r2 != 0) goto L15
            goto L17
        L15:
            r2 = 1
            return r2
        L17:
            r2 = 0
            return r2
    }

    public abstract int g();

    public abstract void h(int r1, p108ei.e r2);

    public final void i() {
            r2 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Uj.v.f22961d
            int r0 = r0.incrementAndGet(r2)
            int r1 = r2.g()
            if (r0 != r1) goto Lf
            r2.e()
        Lf:
            return
    }

    public final boolean j() {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Uj.v.f22961d
            int r1 = r0.get(r3)
            int r2 = r3.g()
            if (r1 != r2) goto L15
            Uj.c r2 = r3.c()
            if (r2 != 0) goto L13
            goto L15
        L13:
            r3 = 0
            return r3
        L15:
            r2 = 65536(0x10000, float:9.1835E-41)
            int r2 = r2 + r1
            boolean r0 = r0.compareAndSet(r3, r1, r2)
            if (r0 == 0) goto L0
            r3 = 1
            return r3
    }
}
