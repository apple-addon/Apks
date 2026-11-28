package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final wk.D f82387a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f82388b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReference<wk.D>[] f82389c = null;

    static {
            wk.D r0 = new wk.D
            r1 = 0
            byte[] r2 = new byte[r1]
            r0.<init>(r2, r1, r1, r1)
            wk.E.f82387a = r0
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            int r0 = r0.availableProcessors()
            int r0 = r0 * 2
            int r0 = r0 + (-1)
            int r0 = java.lang.Integer.highestOneBit(r0)
            wk.E.f82388b = r0
            java.util.concurrent.atomic.AtomicReference[] r2 = new java.util.concurrent.atomic.AtomicReference[r0]
        L1e:
            if (r1 >= r0) goto L2a
            java.util.concurrent.atomic.AtomicReference r3 = new java.util.concurrent.atomic.AtomicReference
            r3.<init>()
            r2[r1] = r3
            int r1 = r1 + 1
            goto L1e
        L2a:
            wk.E.f82389c = r2
            return
    }

    public static final void a(wk.D r6) {
            java.lang.String r0 = "segment"
            kotlin.jvm.internal.l.g(r6, r0)
            wk.D r0 = r6.f82385f
            if (r0 != 0) goto L4c
            wk.D r0 = r6.f82386g
            if (r0 != 0) goto L4c
            boolean r0 = r6.f82383d
            if (r0 == 0) goto L12
            goto L30
        L12:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            long r0 = r0.getId()
            int r2 = wk.E.f82388b
            long r2 = (long) r2
            r4 = 1
            long r2 = r2 - r4
            long r0 = r0 & r2
            int r0 = (int) r0
            java.util.concurrent.atomic.AtomicReference<wk.D>[] r1 = wk.E.f82389c
            r0 = r1[r0]
            wk.D r1 = wk.E.f82387a
            java.lang.Object r2 = r0.getAndSet(r1)
            wk.D r2 = (wk.D) r2
            if (r2 != r1) goto L31
        L30:
            return
        L31:
            r1 = 0
            if (r2 == 0) goto L37
            int r3 = r2.f82382c
            goto L38
        L37:
            r3 = r1
        L38:
            r4 = 65536(0x10000, float:9.1835E-41)
            if (r3 < r4) goto L40
            r0.set(r2)
            return
        L40:
            r6.f82385f = r2
            r6.f82381b = r1
            int r3 = r3 + 8192
            r6.f82382c = r3
            r0.set(r6)
            return
        L4c:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Failed requirement."
            r6.<init>(r0)
            throw r6
    }

    public static final wk.D b() {
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            long r0 = r0.getId()
            int r2 = wk.E.f82388b
            long r2 = (long) r2
            r4 = 1
            long r2 = r2 - r4
            long r0 = r0 & r2
            int r0 = (int) r0
            java.util.concurrent.atomic.AtomicReference<wk.D>[] r1 = wk.E.f82389c
            r0 = r1[r0]
            wk.D r1 = wk.E.f82387a
            java.lang.Object r2 = r0.getAndSet(r1)
            wk.D r2 = (wk.D) r2
            if (r2 != r1) goto L24
            wk.D r0 = new wk.D
            r0.<init>()
            return r0
        L24:
            r1 = 0
            if (r2 != 0) goto L30
            r0.set(r1)
            wk.D r0 = new wk.D
            r0.<init>()
            return r0
        L30:
            wk.D r3 = r2.f82385f
            r0.set(r3)
            r2.f82385f = r1
            r0 = 0
            r2.f82382c = r0
            return r2
    }
}
