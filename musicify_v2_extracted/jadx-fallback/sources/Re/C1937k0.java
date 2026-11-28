package Re;

/* JADX INFO: renamed from: Re.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1937k0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Re.C1937k0 f17914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.time.Duration f17915e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Re.R0 f17916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p324pe.c f17917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f17918c;

    static {
            r0 = 30
            java.time.Duration r0 = java.time.Duration.ofMinutes(r0)
            Re.C1937k0.f17915e = r0
            return
    }

    public C1937k0(android.content.Context r10, Re.R0 r11) {
            r9 = this;
            r9.<init>()
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r1 = -1
            r0.<init>(r1)
            r9.f17918c = r0
            ne.q r7 = new ne.q
            java.lang.String r0 = "measurement:api"
            r7.<init>(r0)
            pe.c r3 = new pe.c
            ke.f$a r8 = ke.f.a.f62878c
            r5 = 0
            ke.a r6 = p324pe.c.l
            r4 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            r9.f17917b = r3
            r9.f17916a = r11
            return
    }

    public static Re.C1937k0 a(Re.R0 r2) {
            Re.k0 r0 = Re.C1937k0.f17914d
            if (r0 != 0) goto Ld
            Re.k0 r0 = new Re.k0
            android.content.Context r1 = r2.f17583a
            r0.<init>(r1, r2)
            Re.C1937k0.f17914d = r0
        Ld:
            Re.k0 r2 = Re.C1937k0.f17914d
            return r2
    }

    public final synchronized void b(long r18, int r20, int r21, long r22) {
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            Re.R0 r0 = r1.f17916a     // Catch: java.lang.Throwable -> L63
            se.a r0 = r0.f17572H     // Catch: java.lang.Throwable -> L63
            r0.getClass()     // Catch: java.lang.Throwable -> L63
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L63
            java.util.concurrent.atomic.AtomicLong r0 = r1.f17918c     // Catch: java.lang.Throwable -> L63
            long r4 = r0.get()     // Catch: java.lang.Throwable -> L63
            r6 = -1
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L1b
            goto L2d
        L1b:
            java.util.concurrent.atomic.AtomicLong r0 = r1.f17918c     // Catch: java.lang.Throwable -> L63
            long r4 = r0.get()     // Catch: java.lang.Throwable -> L63
            long r4 = r2 - r4
            java.time.Duration r0 = Re.C1937k0.f17915e     // Catch: java.lang.Throwable -> L63
            long r6 = r0.toMillis()     // Catch: java.lang.Throwable -> L63
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 <= 0) goto L65
        L2d:
            pe.c r0 = r1.f17917b     // Catch: java.lang.Throwable -> L63
            ne.p r4 = new ne.p     // Catch: java.lang.Throwable -> L63
            ne.k r5 = new ne.k     // Catch: java.lang.Throwable -> L63
            r8 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r6 = 36301(0x8dcd, float:5.0869E-41)
            r9 = r18
            r7 = r20
            r16 = r21
            r11 = r22
            r5.<init>(r6, r7, r8, r9, r11, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L63
            ne.k[] r5 = new p283ne.C5536k[]{r5}     // Catch: java.lang.Throwable -> L63
            java.util.List r5 = java.util.Arrays.asList(r5)     // Catch: java.lang.Throwable -> L63
            r6 = 0
            r4.<init>(r6, r5)     // Catch: java.lang.Throwable -> L63
            Ve.F r0 = r0.e(r4)     // Catch: java.lang.Throwable -> L63
            Re.i0 r4 = new Re.i0     // Catch: java.lang.Throwable -> L63
            r4.<init>()     // Catch: java.lang.Throwable -> L63
            r4.f17876a = r1     // Catch: java.lang.Throwable -> L63
            r4.f17877b = r2     // Catch: java.lang.Throwable -> L63
            r0.d(r4)     // Catch: java.lang.Throwable -> L63
            monitor-exit(r17)
            return
        L63:
            r0 = move-exception
            goto L67
        L65:
            monitor-exit(r17)
            return
        L67:
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L63
            throw r0
    }
}
