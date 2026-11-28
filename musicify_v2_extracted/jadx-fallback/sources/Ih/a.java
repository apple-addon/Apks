package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T, R> extends java.util.concurrent.atomic.AtomicInteger implements p522zh.f<T>, zk.c {
    private static final long serialVersionUID = -5050301752721603566L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.f f7633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zk.c f7634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f7635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Throwable f7636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f7637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicLong f7638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<R> f7639g;

    public a(p522zh.f r2) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r0.<init>()
            r1.f7638f = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r1.f7639g = r0
            r1.f7633a = r2
            return
    }

    public final boolean a(boolean r4, boolean r5, p522zh.f r6, java.util.concurrent.atomic.AtomicReference r7) {
            r3 = this;
            boolean r0 = r3.f7637e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto La
            r7.lazySet(r1)
            return r2
        La:
            if (r4 == 0) goto L1d
            java.lang.Throwable r3 = r3.f7636d
            if (r3 == 0) goto L17
            r7.lazySet(r1)
            r6.onError(r3)
            return r2
        L17:
            if (r5 == 0) goto L1d
            r6.b()
            return r2
        L1d:
            r3 = 0
            return r3
    }

    @Override // zk.b
    public final void b() {
            r1 = this;
            r0 = 1
            r1.f7635c = r0
            r1.e()
            return
    }

    @Override // zk.c
    public final void cancel() {
            r1 = this;
            boolean r0 = r1.f7637e
            if (r0 != 0) goto L18
            r0 = 1
            r1.f7637e = r0
            zk.c r0 = r1.f7634b
            r0.cancel()
            int r0 = r1.getAndIncrement()
            if (r0 != 0) goto L18
            java.util.concurrent.atomic.AtomicReference<R> r1 = r1.f7639g
            r0 = 0
            r1.lazySet(r0)
        L18:
            return
    }

    @Override // zk.b
    public final void d(zk.c r3) {
            r2 = this;
            zk.c r0 = r2.f7634b
            boolean r0 = Qh.g.n(r0, r3)
            if (r0 == 0) goto L17
            r2.f7634b = r3
            zh.f r0 = r2.f7633a
            r0.d(r2)
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3.s(r0)
        L17:
            return
    }

    public final void e() {
            r13 = this;
            int r0 = r13.getAndIncrement()
            if (r0 == 0) goto L7
            goto L5e
        L7:
            zh.f r0 = r13.f7633a
            java.util.concurrent.atomic.AtomicLong r1 = r13.f7638f
            java.util.concurrent.atomic.AtomicReference<R> r2 = r13.f7639g
            r3 = 1
            r4 = r3
        Lf:
            r5 = 0
            r7 = r5
        L12:
            long r9 = r1.get()
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L38
            boolean r9 = r13.f7635c
            r11 = 0
            java.lang.Object r11 = r2.getAndSet(r11)
            if (r11 != 0) goto L26
            r12 = r3
            goto L27
        L26:
            r12 = r10
        L27:
            boolean r9 = r13.a(r9, r12, r0, r2)
            if (r9 == 0) goto L2e
            goto L5e
        L2e:
            if (r12 == 0) goto L31
            goto L38
        L31:
            r0.c(r11)
            r9 = 1
            long r7 = r7 + r9
            goto L12
        L38:
            long r11 = r1.get()
            int r9 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r9 != 0) goto L50
            boolean r9 = r13.f7635c
            java.lang.Object r11 = r2.get()
            if (r11 != 0) goto L49
            r10 = r3
        L49:
            boolean r9 = r13.a(r9, r10, r0, r2)
            if (r9 == 0) goto L50
            goto L5e
        L50:
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 == 0) goto L57
            com.apple.android.music.library3.librarypin.q.m(r1, r7)
        L57:
            int r4 = -r4
            int r4 = r13.addAndGet(r4)
            if (r4 != 0) goto Lf
        L5e:
            return
    }

    @Override // zk.b
    public final void onError(java.lang.Throwable r1) {
            r0 = this;
            r0.f7636d = r1
            r1 = 1
            r0.f7635c = r1
            r0.e()
            return
    }

    @Override // zk.c
    public final void s(long r2) {
            r1 = this;
            boolean r0 = Qh.g.g(r2)
            if (r0 == 0) goto Le
            java.util.concurrent.atomic.AtomicLong r0 = r1.f7638f
            com.apple.android.music.library3.librarypin.q.d(r0, r2)
            r1.e()
        Le:
            return
    }
}
