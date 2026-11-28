package Th;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<T> implements Th.f<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f21543j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.lang.Object f21544k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f21545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f21547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> f21549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> f21551g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f21552h;

    static {
            java.lang.String r0 = "jctools.spsc.max.lookahead.step"
            r1 = 4096(0x1000, float:5.74E-42)
            java.lang.Integer r0 = java.lang.Integer.getInteger(r0, r1)
            int r0 = r0.intValue()
            Th.i.f21543j = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Th.i.f21544k = r0
            return
    }

    public i(int r6) {
            r5 = this;
            r5.<init>()
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>()
            r5.f21545a = r0
            java.util.concurrent.atomic.AtomicLong r1 = new java.util.concurrent.atomic.AtomicLong
            r1.<init>()
            r5.f21552h = r1
            r1 = 8
            int r6 = java.lang.Math.max(r1, r6)
            r1 = 1
            int r6 = r6 - r1
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = 32 - r6
            int r6 = r1 << r6
            int r1 = r6 + (-1)
            java.util.concurrent.atomic.AtomicReferenceArray r2 = new java.util.concurrent.atomic.AtomicReferenceArray
            int r3 = r6 + 1
            r2.<init>(r3)
            r5.f21549e = r2
            r5.f21548d = r1
            int r3 = r6 / 4
            int r4 = Th.i.f21543j
            int r3 = java.lang.Math.min(r3, r4)
            r5.f21546b = r3
            r5.f21551g = r2
            r5.f21550f = r1
            int r6 = r6 + (-2)
            long r1 = (long) r6
            r5.f21547c = r1
            r5 = 0
            r0.lazySet(r5)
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
            java.util.concurrent.atomic.AtomicLong r0 = r4.f21545a
            long r0 = r0.get()
            java.util.concurrent.atomic.AtomicLong r4 = r4.f21552h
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
    public final boolean offer(T r15) {
            r14 = this;
            if (r15 == 0) goto L6b
            java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r0 = r14.f21549e
            java.util.concurrent.atomic.AtomicLong r1 = r14.f21545a
            long r2 = r1.get()
            int r4 = (int) r2
            int r5 = r14.f21548d
            r4 = r4 & r5
            long r6 = r14.f21547c
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            r7 = 1
            r9 = 1
            if (r6 >= 0) goto L1f
            r0.lazySet(r4, r15)
            long r2 = r2 + r7
            r1.lazySet(r2)
            return r9
        L1f:
            int r6 = r14.f21546b
            long r10 = (long) r6
            long r10 = r10 + r2
            int r6 = (int) r10
            r6 = r6 & r5
            java.lang.Object r6 = r0.get(r6)
            if (r6 != 0) goto L36
            long r10 = r10 - r7
            r14.f21547c = r10
            r0.lazySet(r4, r15)
            long r2 = r2 + r7
            r1.lazySet(r2)
            return r9
        L36:
            long r10 = r2 + r7
            int r6 = (int) r10
            r6 = r6 & r5
            java.lang.Object r6 = r0.get(r6)
            if (r6 != 0) goto L47
            r0.lazySet(r4, r15)
            r1.lazySet(r10)
            return r9
        L47:
            long r5 = (long) r5
            int r12 = r0.length()
            java.util.concurrent.atomic.AtomicReferenceArray r13 = new java.util.concurrent.atomic.AtomicReferenceArray
            r13.<init>(r12)
            r14.f21549e = r13
            long r2 = r2 + r5
            long r2 = r2 - r7
            r14.f21547c = r2
            r13.lazySet(r4, r15)
            int r14 = r0.length()
            int r14 = r14 - r9
            r0.lazySet(r14, r13)
            java.lang.Object r14 = Th.i.f21544k
            r0.lazySet(r4, r14)
            r1.lazySet(r10)
            return r9
        L6b:
            java.lang.NullPointerException r14 = new java.lang.NullPointerException
            java.lang.String r15 = "Null is not a valid element"
            r14.<init>(r15)
            throw r14
    }

    @Override // Th.g
    public final T poll() {
            r12 = this;
            java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r0 = r12.f21551g
            java.util.concurrent.atomic.AtomicLong r1 = r12.f21552h
            long r2 = r1.get()
            int r4 = (int) r2
            int r5 = r12.f21550f
            r4 = r4 & r5
            java.lang.Object r6 = r0.get(r4)
            java.lang.Object r7 = Th.i.f21544k
            r8 = 1
            if (r6 != r7) goto L17
            r7 = r8
            goto L18
        L17:
            r7 = 0
        L18:
            r9 = 1
            r11 = 0
            if (r6 == 0) goto L27
            if (r7 != 0) goto L27
            r0.lazySet(r4, r11)
            long r2 = r2 + r9
            r1.lazySet(r2)
            return r6
        L27:
            if (r7 == 0) goto L43
            int r5 = r5 + r8
            java.lang.Object r6 = r0.get(r5)
            java.util.concurrent.atomic.AtomicReferenceArray r6 = (java.util.concurrent.atomic.AtomicReferenceArray) r6
            r0.lazySet(r5, r11)
            r12.f21551g = r6
            java.lang.Object r12 = r6.get(r4)
            if (r12 == 0) goto L42
            r6.lazySet(r4, r11)
            long r2 = r2 + r9
            r1.lazySet(r2)
        L42:
            return r12
        L43:
            return r11
    }
}
