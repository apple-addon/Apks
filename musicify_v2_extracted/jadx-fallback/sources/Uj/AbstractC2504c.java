package Uj;

import Uj.AbstractC2504c;

/* JADX INFO: renamed from: Uj.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2504c<N extends Uj.AbstractC2504c<N>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f22921a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f22922b = null;
    private volatile /* synthetic */ java.lang.Object _next$volatile;
    private volatile /* synthetic */ java.lang.Object _prev$volatile;

    static {
            java.lang.String r0 = "_next$volatile"
            java.lang.Class<Uj.c> r1 = Uj.AbstractC2504c.class
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Uj.AbstractC2504c.f22921a = r0
            java.lang.String r0 = "_prev$volatile"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Uj.AbstractC2504c.f22922b = r0
            return
    }

    public AbstractC2504c(Uj.v r1) {
            r0 = this;
            r0.<init>()
            r0._prev$volatile = r1
            return
    }

    public final void b() {
            r2 = this;
            r0 = 0
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Uj.AbstractC2504c.f22922b
            r1.set(r2, r0)
            return
    }

    public final N c() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.AbstractC2504c.f22921a
            java.lang.Object r1 = r0.get(r1)
            Uj.y r0 = Uj.C2503b.f22920a
            if (r1 != r0) goto Lc
            r1 = 0
            return r1
        Lc:
            Uj.c r1 = (Uj.AbstractC2504c) r1
            return r1
    }

    public abstract boolean d();

    public final void e() {
            r6 = this;
            Uj.c r0 = r6.c()
            if (r0 != 0) goto L7
            return
        L7:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.AbstractC2504c.f22922b
            java.lang.Object r1 = r0.get(r6)
            Uj.c r1 = (Uj.AbstractC2504c) r1
        Lf:
            if (r1 == 0) goto L1e
            boolean r2 = r1.d()
            if (r2 == 0) goto L1e
            java.lang.Object r1 = r0.get(r1)
            Uj.c r1 = (Uj.AbstractC2504c) r1
            goto Lf
        L1e:
            Uj.c r2 = r6.c()
            kotlin.jvm.internal.l.d(r2)
        L25:
            boolean r3 = r2.d()
            if (r3 == 0) goto L34
            Uj.c r3 = r2.c()
            if (r3 != 0) goto L32
            goto L34
        L32:
            r2 = r3
            goto L25
        L34:
            java.lang.Object r3 = r0.get(r2)
            r4 = r3
            Uj.c r4 = (Uj.AbstractC2504c) r4
            if (r4 != 0) goto L3f
            r4 = 0
            goto L40
        L3f:
            r4 = r1
        L40:
            boolean r5 = r0.compareAndSet(r2, r3, r4)
            if (r5 == 0) goto L62
            if (r1 == 0) goto L4d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.AbstractC2504c.f22921a
            r0.set(r1, r2)
        L4d:
            boolean r0 = r2.d()
            if (r0 == 0) goto L59
            Uj.c r0 = r2.c()
            if (r0 != 0) goto L7
        L59:
            if (r1 == 0) goto L61
            boolean r0 = r1.d()
            if (r0 != 0) goto L7
        L61:
            return
        L62:
            java.lang.Object r5 = r0.get(r2)
            if (r5 == r3) goto L40
            goto L34
    }
}
