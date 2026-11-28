package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f22947e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater f22948f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Uj.y f22949g = null;
    private volatile /* synthetic */ java.lang.Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceArray f22953d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f22954a;

        public a(int r1) {
                r0 = this;
                r0.<init>()
                r0.f22954a = r1
                return
        }
    }

    static {
            java.lang.Class<Uj.o> r0 = Uj.o.class
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            java.lang.String r2 = "_next$volatile"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r0, r1, r2)
            Uj.o.f22947e = r1
            java.lang.String r1 = "_state$volatile"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r0, r1)
            Uj.o.f22948f = r0
            Uj.y r0 = new Uj.y
            java.lang.String r1 = "REMOVE_FROZEN"
            r0.<init>(r1)
            Uj.o.f22949g = r0
            return
    }

    public o(int r2, boolean r3) {
            r1 = this;
            r1.<init>()
            r1.f22950a = r2
            r1.f22951b = r3
            int r3 = r2 + (-1)
            r1.f22952c = r3
            java.util.concurrent.atomic.AtomicReferenceArray r0 = new java.util.concurrent.atomic.AtomicReferenceArray
            r0.<init>(r2)
            r1.f22953d = r0
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            java.lang.String r0 = "Check failed."
            if (r3 > r1) goto L24
            r1 = r2 & r3
            if (r1 != 0) goto L1e
            return
        L1e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L24:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
    }

    public final int a(java.lang.Runnable r15) {
            r14 = this;
        L0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Uj.o.f22948f
            long r2 = r0.get(r14)
            r4 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r4 = r4 & r2
            r6 = 0
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 == 0) goto L18
            r14 = 2305843009213693952(0x2000000000000000, double:1.4916681462400413E-154)
            long r14 = r14 & r2
            int r14 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r14 == 0) goto L4f
            r14 = 2
            return r14
        L18:
            r4 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r4 = r4 & r2
            int r1 = (int) r4
            r4 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r4 = r4 & r2
            r8 = 30
            long r4 = r4 >> r8
            int r9 = (int) r4
            int r4 = r9 + 2
            int r10 = r14.f22952c
            r4 = r4 & r10
            r5 = r1 & r10
            if (r4 != r5) goto L31
            goto L4f
        L31:
            java.util.concurrent.atomic.AtomicReferenceArray r11 = r14.f22953d
            boolean r4 = r14.f22951b
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            if (r4 != 0) goto L51
            r4 = r9 & r10
            java.lang.Object r4 = r11.get(r4)
            if (r4 == 0) goto L51
            r0 = 1024(0x400, float:1.435E-42)
            int r2 = r14.f22950a
            if (r2 < r0) goto L4f
            int r9 = r9 - r1
            r0 = r9 & r5
            int r1 = r2 >> 1
            if (r0 <= r1) goto L0
        L4f:
            r14 = 1
            return r14
        L51:
            int r1 = r9 + 1
            r1 = r1 & r5
            r4 = -1152921503533105153(0xf00000003fffffff, double:-3.1050369248997324E231)
            long r4 = r4 & r2
            long r12 = (long) r1
            long r12 = r12 << r8
            long r4 = r4 | r12
            r1 = r14
            boolean r14 = r0.compareAndSet(r1, r2, r4)
            if (r14 == 0) goto L95
            r14 = r9 & r10
            r11.set(r14, r15)
            r14 = r1
        L6a:
            long r1 = r0.get(r14)
            r3 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 == 0) goto L93
            Uj.o r14 = r14.c()
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r14.f22953d
            int r2 = r14.f22952c
            r2 = r2 & r9
            java.lang.Object r3 = r1.get(r2)
            boolean r4 = r3 instanceof Uj.o.a
            if (r4 == 0) goto L90
            Uj.o$a r3 = (Uj.o.a) r3
            int r3 = r3.f22954a
            if (r3 != r9) goto L90
            r1.set(r2, r15)
            goto L91
        L90:
            r14 = 0
        L91:
            if (r14 != 0) goto L6a
        L93:
            r14 = 0
            return r14
        L95:
            r14 = r1
            goto L0
    }

    public final boolean b() {
            r12 = this;
        L0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Uj.o.f22948f
            long r2 = r0.get(r12)
            r4 = 2305843009213693952(0x2000000000000000, double:1.4916681462400413E-154)
            long r6 = r2 & r4
            r8 = 0
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            r6 = 1
            if (r1 == 0) goto L12
            return r6
        L12:
            r10 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r10 = r10 & r2
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 == 0) goto L1b
            r12 = 0
            return r12
        L1b:
            long r4 = r4 | r2
            r1 = r12
            boolean r12 = r0.compareAndSet(r1, r2, r4)
            if (r12 == 0) goto L24
            return r6
        L24:
            r12 = r1
            goto L0
    }

    public final Uj.o<E> c() {
            r10 = this;
        L0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Uj.o.f22948f
            long r2 = r0.get(r10)
            r4 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r6 = r2 & r4
            r8 = 0
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 == 0) goto L12
            r1 = r10
            goto L1b
        L12:
            long r4 = r4 | r2
            r1 = r10
            boolean r10 = r0.compareAndSet(r1, r2, r4)
            if (r10 == 0) goto L77
            r2 = r4
        L1b:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = Uj.o.f22947e
            java.lang.Object r4 = r10.get(r1)
            Uj.o r4 = (Uj.o) r4
            if (r4 == 0) goto L26
            return r4
        L26:
            Uj.o r4 = new Uj.o
            int r5 = r1.f22950a
            int r5 = r5 * 2
            boolean r6 = r1.f22951b
            r4.<init>(r5, r6)
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r2
            int r5 = (int) r5
            r6 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r6 = r6 & r2
            r8 = 30
            long r6 = r6 >> r8
            int r6 = (int) r6
        L40:
            int r7 = r1.f22952c
            r8 = r5 & r7
            r7 = r7 & r6
            if (r8 == r7) goto L5f
            java.util.concurrent.atomic.AtomicReferenceArray r7 = r1.f22953d
            java.lang.Object r7 = r7.get(r8)
            if (r7 != 0) goto L54
            Uj.o$a r7 = new Uj.o$a
            r7.<init>(r5)
        L54:
            java.util.concurrent.atomic.AtomicReferenceArray r8 = r4.f22953d
            int r9 = r4.f22952c
            r9 = r9 & r5
            r8.set(r9, r7)
            int r5 = r5 + 1
            goto L40
        L5f:
            r5 = -1152921504606846977(0xefffffffffffffff, double:-3.1050361846014175E231)
            long r5 = r5 & r2
            r0.set(r4, r5)
        L68:
            r5 = 0
            boolean r5 = r10.compareAndSet(r1, r5, r4)
            if (r5 == 0) goto L70
            goto L1b
        L70:
            java.lang.Object r5 = r10.get(r1)
            if (r5 == 0) goto L68
            goto L1b
        L77:
            r10 = r1
            goto L0
    }

    public final java.lang.Object d() {
            r30 = this;
            r1 = r30
        L2:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Uj.o.f22948f
            long r2 = r0.get(r1)
            r6 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r4 = r2 & r6
            r8 = 0
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 == 0) goto L15
            Uj.y r0 = Uj.o.f22949g
            return r0
        L15:
            r10 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r4 = r2 & r10
            int r4 = (int) r4
            r12 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r12 = r12 & r2
            r5 = 30
            long r12 = r12 >> r5
            int r5 = (int) r12
            int r12 = r1.f22952c
            r5 = r5 & r12
            r12 = r12 & r4
            r13 = 0
            if (r5 != r12) goto L2d
            goto L40
        L2d:
            java.util.concurrent.atomic.AtomicReferenceArray r14 = r1.f22953d
            java.lang.Object r15 = r14.get(r12)
            boolean r5 = r1.f22951b
            if (r15 != 0) goto L3a
            if (r5 == 0) goto L2
            goto L40
        L3a:
            r16 = r6
            boolean r6 = r15 instanceof Uj.o.a
            if (r6 == 0) goto L41
        L40:
            return r13
        L41:
            int r4 = r4 + 1
            r6 = 1073741823(0x3fffffff, float:1.9999999)
            r4 = r4 & r6
            r6 = -1073741824(0xffffffffc0000000, double:NaN)
            long r18 = r2 & r6
            r20 = r6
            long r6 = (long) r4
            long r18 = r18 | r6
            r28 = r18
            r18 = r5
            r4 = r28
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L61
            r14.set(r12, r13)
            return r15
        L61:
            r1 = r30
            if (r18 == 0) goto L2
        L65:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Uj.o.f22948f
            long r24 = r0.get(r1)
            long r2 = r24 & r10
            int r2 = (int) r2
            long r3 = r24 & r16
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 == 0) goto L7a
            Uj.o r0 = r1.c()
            r1 = r0
            goto L93
        L7a:
            long r3 = r24 & r20
            long r26 = r3 | r6
            r22 = r0
            r23 = r1
            boolean r0 = r22.compareAndSet(r23, r24, r26)
            r1 = r23
            if (r0 == 0) goto L65
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r1.f22953d
            int r1 = r1.f22952c
            r1 = r1 & r2
            r0.set(r1, r13)
            r1 = r13
        L93:
            if (r1 != 0) goto L65
            return r15
    }
}
