package Th;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<E> extends java.util.concurrent.atomic.AtomicReferenceArray<E> implements Th.f<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.Integer f21537f = null;
    private static final long serialVersionUID = -1296597691183856449L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f21539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f21540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f21541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21542e;

    static {
            java.lang.String r0 = "jctools.spsc.max.lookahead.step"
            r1 = 4096(0x1000, float:5.74E-42)
            java.lang.Integer r0 = java.lang.Integer.getInteger(r0, r1)
            Th.h.f21537f = r0
            return
    }

    public h(int r3) {
            r2 = this;
            int r0 = r3 + (-1)
            int r0 = java.lang.Integer.numberOfLeadingZeros(r0)
            int r0 = 32 - r0
            r1 = 1
            int r0 = r1 << r0
            r2.<init>(r0)
            int r0 = r2.length()
            int r0 = r0 - r1
            r2.f21538a = r0
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>()
            r2.f21539b = r0
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>()
            r2.f21541d = r0
            int r3 = r3 / 4
            java.lang.Integer r0 = Th.h.f21537f
            int r0 = r0.intValue()
            int r3 = java.lang.Math.min(r3, r0)
            r2.f21542e = r3
            return
    }

    @Override // Th.g
    public final void clear() {
            r1 = this;
        L0:
            java.lang.Object r0 = r1.poll()
            if (r0 != 0) goto L0
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Ld
            goto L0
        Ld:
            return
    }

    @Override // Th.g
    public final boolean isEmpty() {
            r4 = this;
            java.util.concurrent.atomic.AtomicLong r0 = r4.f21539b
            long r0 = r0.get()
            java.util.concurrent.atomic.AtomicLong r4 = r4.f21541d
            long r2 = r4.get()
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L12
            r4 = 1
            return r4
        L12:
            r4 = 0
            return r4
    }

    @Override // Th.g
    public final boolean offer(E r9) {
            r8 = this;
            if (r9 == 0) goto L34
            java.util.concurrent.atomic.AtomicLong r0 = r8.f21539b
            long r1 = r0.get()
            int r3 = (int) r1
            int r4 = r8.f21538a
            r3 = r3 & r4
            long r5 = r8.f21540c
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 < 0) goto L29
            int r5 = r8.f21542e
            long r5 = (long) r5
            long r5 = r5 + r1
            int r7 = (int) r5
            r4 = r4 & r7
            java.lang.Object r4 = r8.get(r4)
            if (r4 != 0) goto L21
            r8.f21540c = r5
            goto L29
        L21:
            java.lang.Object r4 = r8.get(r3)
            if (r4 == 0) goto L29
            r8 = 0
            return r8
        L29:
            r8.lazySet(r3, r9)
            r8 = 1
            long r1 = r1 + r8
            r0.lazySet(r1)
            r8 = 1
            return r8
        L34:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = "Null is not a valid element"
            r8.<init>(r9)
            throw r8
    }

    @Override // Th.g
    public final E poll() {
            r8 = this;
            java.util.concurrent.atomic.AtomicLong r0 = r8.f21541d
            long r1 = r0.get()
            int r3 = (int) r1
            int r4 = r8.f21538a
            r3 = r3 & r4
            java.lang.Object r4 = r8.get(r3)
            r5 = 0
            if (r4 != 0) goto L12
            return r5
        L12:
            r6 = 1
            long r1 = r1 + r6
            r0.lazySet(r1)
            r8.lazySet(r3, r5)
            return r4
    }
}
