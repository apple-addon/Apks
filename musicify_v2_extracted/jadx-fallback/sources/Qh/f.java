package Qh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f extends java.util.concurrent.atomic.AtomicInteger implements zk.c {
    private static final long serialVersionUID = -2189523197179400958L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zk.c f15862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f15863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<zk.c> f15864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f15865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f15866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f15867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15868g;

    public f() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r1.f15864c = r0
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>()
            r1.f15865d = r0
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>()
            r1.f15866e = r0
            return
    }

    public final void a() {
            r1 = this;
            int r0 = r1.getAndIncrement()
            if (r0 == 0) goto L7
            return
        L7:
            r1.e()
            return
    }

    @Override // zk.c
    public final void cancel() {
            r1 = this;
            boolean r0 = r1.f15867f
            if (r0 != 0) goto La
            r0 = 1
            r1.f15867f = r0
            r1.a()
        La:
            return
    }

    public final void e() {
            r19 = this;
            r0 = r19
            r1 = 1
            r2 = 0
            r4 = 0
            r5 = r2
            r7 = r4
        L8:
            java.util.concurrent.atomic.AtomicReference<zk.c> r8 = r0.f15864c
            java.lang.Object r8 = r8.get()
            zk.c r8 = (zk.c) r8
            if (r8 == 0) goto L1a
            java.util.concurrent.atomic.AtomicReference<zk.c> r8 = r0.f15864c
            java.lang.Object r8 = r8.getAndSet(r4)
            zk.c r8 = (zk.c) r8
        L1a:
            java.util.concurrent.atomic.AtomicLong r9 = r0.f15865d
            long r9 = r9.get()
            int r11 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r11 == 0) goto L2a
            java.util.concurrent.atomic.AtomicLong r9 = r0.f15865d
            long r9 = r9.getAndSet(r2)
        L2a:
            java.util.concurrent.atomic.AtomicLong r11 = r0.f15866e
            long r11 = r11.get()
            int r13 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r13 == 0) goto L3a
            java.util.concurrent.atomic.AtomicLong r11 = r0.f15866e
            long r11 = r11.getAndSet(r2)
        L3a:
            zk.c r13 = r0.f15862a
            boolean r14 = r0.f15867f
            if (r14 == 0) goto L4d
            if (r13 == 0) goto L47
            r13.cancel()
            r0.f15862a = r4
        L47:
            if (r8 == 0) goto L8f
            r8.cancel()
            goto L8f
        L4d:
            long r14 = r0.f15863b
            r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r18 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r18 == 0) goto L76
            long r14 = com.apple.android.music.library3.librarypin.q.e(r14, r9)
            int r16 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r16 == 0) goto L74
            long r14 = r14 - r11
            int r11 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r11 >= 0) goto L74
            Bh.e r11 = new Bh.e
            java.lang.String r12 = "More produced than requested: "
            java.lang.String r12 = C3.J.b(r14, r12)
            r11.<init>(r12)
            Vh.a.a(r11)
            r14 = r2
        L74:
            r0.f15863b = r14
        L76:
            if (r8 == 0) goto L84
            r0.f15862a = r8
            int r9 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r9 == 0) goto L8f
            long r5 = com.apple.android.music.library3.librarypin.q.e(r5, r14)
            r7 = r8
            goto L8f
        L84:
            if (r13 == 0) goto L8f
            int r8 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r8 == 0) goto L8f
            long r5 = com.apple.android.music.library3.librarypin.q.e(r5, r9)
            r7 = r13
        L8f:
            int r1 = -r1
            int r1 = r0.addAndGet(r1)
            if (r1 != 0) goto L8
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto L9d
            r7.s(r5)
        L9d:
            return
    }

    @Override // zk.c
    public final void s(long r7) {
            r6 = this;
            boolean r0 = Qh.g.g(r7)
            if (r0 == 0) goto L49
            boolean r0 = r6.f15868g
            if (r0 == 0) goto Lb
            goto L49
        Lb:
            int r0 = r6.get()
            if (r0 != 0) goto L41
            r0 = 0
            r1 = 1
            boolean r0 = r6.compareAndSet(r0, r1)
            if (r0 == 0) goto L41
            long r2 = r6.f15863b
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L30
            long r2 = com.apple.android.music.library3.librarypin.q.e(r2, r7)
            r6.f15863b = r2
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L30
            r6.f15868g = r1
        L30:
            zk.c r0 = r6.f15862a
            int r1 = r6.decrementAndGet()
            if (r1 == 0) goto L3b
            r6.e()
        L3b:
            if (r0 == 0) goto L49
            r0.s(r7)
            return
        L41:
            java.util.concurrent.atomic.AtomicLong r0 = r6.f15865d
            com.apple.android.music.library3.librarypin.q.d(r0, r7)
            r6.a()
        L49:
            return
    }
}
