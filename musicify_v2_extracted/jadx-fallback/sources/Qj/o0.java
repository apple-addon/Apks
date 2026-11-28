package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class o0<T> extends Rj.AbstractC2044b<Qj.r0> implements Qj.i0<T>, Qj.InterfaceC1832g, Rj.r<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Pj.a f16145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.Object[] f16146h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f16147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f16148k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f16149x;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Nj.InterfaceC1688a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Qj.o0<?> f16150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f16151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.Object f16152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Nj.C1709l f16153d;

        public a(Qj.o0 r1, long r2, java.lang.Object r4, Nj.C1709l r5) {
                r0 = this;
                r0.<init>()
                r0.f16150a = r1
                r0.f16151b = r2
                r0.f16152c = r4
                r0.f16153d = r5
                return
        }

        @Override // Nj.InterfaceC1688a0
        public final void dispose() {
                r6 = this;
                Qj.o0<?> r0 = r6.f16150a
                monitor-enter(r0)
                long r1 = r6.f16151b     // Catch: java.lang.Throwable -> L2d
                long r3 = r0.p()     // Catch: java.lang.Throwable -> L2d
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 >= 0) goto Lf
                monitor-exit(r0)
                return
            Lf:
                java.lang.Object[] r1 = r0.f16146h     // Catch: java.lang.Throwable -> L2d
                kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L2d
                long r2 = r6.f16151b     // Catch: java.lang.Throwable -> L2d
                int r4 = (int) r2     // Catch: java.lang.Throwable -> L2d
                int r5 = r1.length     // Catch: java.lang.Throwable -> L2d
                int r5 = r5 + (-1)
                r4 = r4 & r5
                r4 = r1[r4]     // Catch: java.lang.Throwable -> L2d
                if (r4 == r6) goto L21
                monitor-exit(r0)
                return
            L21:
                Uj.y r6 = Qj.q0.f16186a     // Catch: java.lang.Throwable -> L2d
                Qj.q0.c(r1, r2, r6)     // Catch: java.lang.Throwable -> L2d
                r0.k()     // Catch: java.lang.Throwable -> L2d
                kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2d
                monitor-exit(r0)
                return
            L2d:
                r6 = move-exception
                monitor-exit(r0)
                throw r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16154a = null;

        static {
                Pj.a[] r0 = Pj.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Pj.a r1 = Pj.a.SUSPEND     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Pj.a r1 = Pj.a.DROP_LATEST     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Pj.a r1 = Pj.a.DROP_OLDEST     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Qj.o0.b.f16154a = r0
                return
        }
    }

    public o0(int r1, int r2, Pj.a r3) {
            r0 = this;
            r0.<init>()
            r0.f16143e = r1
            r0.f16144f = r2
            r0.f16145g = r3
            return
    }

    public static p129fi.a l(Qj.o0 r8, Qj.InterfaceC1833h r9, kotlin.coroutines.Continuation r10) {
            boolean r0 = r10 instanceof Qj.p0
            if (r0 == 0) goto L13
            r0 = r10
            Qj.p0 r0 = (Qj.p0) r0
            int r1 = r0.f16183g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16183g = r1
            goto L18
        L13:
            Qj.p0 r0 = new Qj.p0
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f16181e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16183g
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L5d
            if (r2 == r5) goto L4d
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            Nj.r0 r8 = r0.f16180d
            Qj.r0 r9 = r0.f16179c
            Qj.h r2 = r0.f16178b
            Qj.o0 r5 = r0.f16177a
        L31:
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L35
            goto L49
        L35:
            r8 = move-exception
            goto Lce
        L38:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L40:
            Nj.r0 r8 = r0.f16180d
            Qj.r0 r9 = r0.f16179c
            Qj.h r2 = r0.f16178b
            Qj.o0 r5 = r0.f16177a
            goto L31
        L49:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L91
        L4d:
            Qj.r0 r9 = r0.f16179c
            Qj.h r8 = r0.f16178b
            Qj.o0 r2 = r0.f16177a
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L59
            r10 = r8
            r8 = r2
            goto L85
        L59:
            r8 = move-exception
            r5 = r2
            goto Lce
        L5d:
            p020ai.r.b(r10)
            Rj.d r10 = r8.e()
            Qj.r0 r10 = (Qj.r0) r10
            boolean r2 = r9 instanceof Qj.C0     // Catch: java.lang.Throwable -> L80
            if (r2 == 0) goto L82
            r2 = r9
            Qj.C0 r2 = (Qj.C0) r2     // Catch: java.lang.Throwable -> L80
            r0.f16177a = r8     // Catch: java.lang.Throwable -> L80
            r0.f16178b = r9     // Catch: java.lang.Throwable -> L80
            r0.f16179c = r10     // Catch: java.lang.Throwable -> L80
            r0.f16183g = r5     // Catch: java.lang.Throwable -> L80
            java.lang.Object r2 = r2.c(r0)     // Catch: java.lang.Throwable -> L80
            if (r2 != r1) goto L82
            goto Lcd
        L7c:
            r5 = r8
            r8 = r9
            r9 = r10
            goto Lce
        L80:
            r9 = move-exception
            goto L7c
        L82:
            r7 = r10
            r10 = r9
            r9 = r7
        L85:
            ei.e r2 = r0.getContext()     // Catch: java.lang.Throwable -> Lad
            Nj.r0$a r5 = Nj.InterfaceC1721r0.a.f13653a     // Catch: java.lang.Throwable -> Lad
            ei.e$a r2 = r2.get(r5)     // Catch: java.lang.Throwable -> Lad
            Nj.r0 r2 = (Nj.InterfaceC1721r0) r2     // Catch: java.lang.Throwable -> Lad
        L91:
            java.lang.Object r5 = r8.t(r9)     // Catch: java.lang.Throwable -> Lad
            Uj.y r6 = Qj.q0.f16186a     // Catch: java.lang.Throwable -> Lad
            if (r5 != r6) goto Laf
            r0.f16177a = r8     // Catch: java.lang.Throwable -> Lad
            r0.f16178b = r10     // Catch: java.lang.Throwable -> Lad
            r0.f16179c = r9     // Catch: java.lang.Throwable -> Lad
            r0.f16180d = r2     // Catch: java.lang.Throwable -> Lad
            r0.f16183g = r4     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r5 = r8.j(r9, r0)     // Catch: java.lang.Throwable -> Lad
            if (r5 != r1) goto L91
            goto Lcd
        Laa:
            r5 = r8
            r8 = r10
            goto Lce
        Lad:
            r10 = move-exception
            goto Laa
        Laf:
            if (r2 == 0) goto Lbd
            boolean r6 = r2.isActive()     // Catch: java.lang.Throwable -> Lad
            if (r6 == 0) goto Lb8
            goto Lbd
        Lb8:
            java.util.concurrent.CancellationException r10 = r2.i()     // Catch: java.lang.Throwable -> Lad
            throw r10     // Catch: java.lang.Throwable -> Lad
        Lbd:
            r0.f16177a = r8     // Catch: java.lang.Throwable -> Lad
            r0.f16178b = r10     // Catch: java.lang.Throwable -> Lad
            r0.f16179c = r9     // Catch: java.lang.Throwable -> Lad
            r0.f16180d = r2     // Catch: java.lang.Throwable -> Lad
            r0.f16183g = r3     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r5 = r10.emit(r5, r0)     // Catch: java.lang.Throwable -> Lad
            if (r5 != r1) goto L91
        Lcd:
            return r1
        Lce:
            r5.i(r9)
            throw r8
    }

    @Override // Qj.i0
    public final boolean a(T r5) {
            r4 = this;
            kotlin.coroutines.Continuation<kotlin.Unit>[] r0 = Rj.c.f18466a
            monitor-enter(r4)
            boolean r5 = r4.r(r5)     // Catch: java.lang.Throwable -> L10
            r1 = 0
            if (r5 == 0) goto L12
            kotlin.coroutines.Continuation[] r0 = r4.o(r0)     // Catch: java.lang.Throwable -> L10
            r5 = 1
            goto L13
        L10:
            r5 = move-exception
            goto L24
        L12:
            r5 = r1
        L13:
            monitor-exit(r4)
            int r4 = r0.length
        L15:
            if (r1 >= r4) goto L23
            r2 = r0[r1]
            if (r2 == 0) goto L20
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r2.resumeWith(r3)
        L20:
            int r1 = r1 + 1
            goto L15
        L23:
            return r5
        L24:
            monitor-exit(r4)
            throw r5
    }

    @Override // Rj.r
    public final Qj.InterfaceC1832g<T> c(p108ei.e r1, int r2, Pj.a r3) {
            r0 = this;
            Qj.g r0 = Qj.q0.d(r0, r1, r2, r3)
            return r0
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super T> r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            fi.a r0 = l(r0, r1, r2)
            return r0
    }

    @Override // Qj.n0
    public final java.util.List<T> d() {
            r8 = this;
            monitor-enter(r8)
            long r0 = r8.p()     // Catch: java.lang.Throwable -> L31
            int r2 = r8.l     // Catch: java.lang.Throwable -> L31
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L31
            long r0 = r0 + r2
            long r2 = r8.f16147j     // Catch: java.lang.Throwable -> L31
            long r0 = r0 - r2
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L31
            if (r0 != 0) goto L13
            bi.x r0 = p042bi.x.f36258a     // Catch: java.lang.Throwable -> L31
            monitor-exit(r8)
            return r0
        L13:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L31
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L31
            java.lang.Object[] r2 = r8.f16146h     // Catch: java.lang.Throwable -> L31
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Throwable -> L31
            r3 = 0
        L1e:
            if (r3 >= r0) goto L33
            long r4 = r8.f16147j     // Catch: java.lang.Throwable -> L31
            long r6 = (long) r3     // Catch: java.lang.Throwable -> L31
            long r4 = r4 + r6
            int r4 = (int) r4     // Catch: java.lang.Throwable -> L31
            int r5 = r2.length     // Catch: java.lang.Throwable -> L31
            int r5 = r5 + (-1)
            r4 = r4 & r5
            r4 = r2[r4]     // Catch: java.lang.Throwable -> L31
            r1.add(r4)     // Catch: java.lang.Throwable -> L31
            int r3 = r3 + 1
            goto L1e
        L31:
            r0 = move-exception
            goto L35
        L33:
            monitor-exit(r8)
            return r1
        L35:
            monitor-exit(r8)
            throw r0
    }

    @Override // Qj.i0, Qj.InterfaceC1833h
    public final java.lang.Object emit(T r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r7 = this;
            boolean r0 = r7.a(r8)
            if (r0 == 0) goto L9
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L9:
            Nj.l r5 = new Nj.l
            kotlin.coroutines.Continuation r9 = com.apple.android.music.library3.W.c(r9)
            r6 = 1
            r5.<init>(r6, r9)
            r5.s()
            kotlin.coroutines.Continuation<kotlin.Unit>[] r9 = Rj.c.f18466a
            monitor-enter(r7)
            boolean r0 = r7.r(r8)     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto L31
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2e
            r5.resumeWith(r8)     // Catch: java.lang.Throwable -> L2e
            kotlin.coroutines.Continuation[] r8 = r7.o(r9)     // Catch: java.lang.Throwable -> L2e
            r9 = 0
            r1 = r7
            goto L59
        L2b:
            r1 = r7
            goto L8e
        L2e:
            r0 = move-exception
            r8 = r0
            goto L2b
        L31:
            Qj.o0$a r0 = new Qj.o0$a     // Catch: java.lang.Throwable -> L8b
            long r1 = r7.p()     // Catch: java.lang.Throwable -> L8b
            int r3 = r7.l     // Catch: java.lang.Throwable -> L87
            int r4 = r7.f16149x     // Catch: java.lang.Throwable -> L87
            int r3 = r3 + r4
            long r3 = (long) r3
            long r2 = r1 + r3
            r1 = r7
            r4 = r8
            r0.<init>(r1, r2, r4, r5)     // Catch: java.lang.Throwable -> L55
            r1.n(r0)     // Catch: java.lang.Throwable -> L55
            int r7 = r1.f16149x     // Catch: java.lang.Throwable -> L55
            int r7 = r7 + r6
            r1.f16149x = r7     // Catch: java.lang.Throwable -> L55
            int r7 = r1.f16144f     // Catch: java.lang.Throwable -> L55
            if (r7 != 0) goto L57
            kotlin.coroutines.Continuation[] r9 = r1.o(r9)     // Catch: java.lang.Throwable -> L55
            goto L57
        L55:
            r0 = move-exception
            goto L8d
        L57:
            r8 = r9
            r9 = r0
        L59:
            monitor-exit(r1)
            if (r9 == 0) goto L64
            Nj.b0 r7 = new Nj.b0
            r7.<init>(r9)
            r5.v(r7)
        L64:
            int r7 = r8.length
            r9 = 0
        L66:
            if (r9 >= r7) goto L74
            r0 = r8[r9]
            if (r0 == 0) goto L71
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r0.resumeWith(r1)
        L71:
            int r9 = r9 + 1
            goto L66
        L74:
            java.lang.Object r7 = r5.r()
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            if (r7 != r8) goto L7d
            goto L7f
        L7d:
            kotlin.Unit r7 = kotlin.Unit.f62964a
        L7f:
            if (r7 != r8) goto L82
            return r7
        L82:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L85:
            r8 = r7
            goto L8e
        L87:
            r0 = move-exception
            r1 = r7
            r7 = r0
            goto L85
        L8b:
            r0 = move-exception
            r1 = r7
        L8d:
            r8 = r0
        L8e:
            monitor-exit(r1)
            throw r8
    }

    @Override // Rj.AbstractC2044b
    public final Rj.d f() {
            r0 = this;
            Qj.r0 r0 = new Qj.r0
            r0.<init>()
            return r0
    }

    @Override // Rj.AbstractC2044b
    public final Rj.d[] g() {
            r0 = this;
            r0 = 2
            Qj.r0[] r0 = new Qj.r0[r0]
            return r0
    }

    @Override // Qj.i0
    public final void h() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.p()     // Catch: java.lang.Throwable -> L2d
            int r2 = r13.l     // Catch: java.lang.Throwable -> L2d
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L2d
            long r5 = r0 + r2
            long r7 = r13.f16148k     // Catch: java.lang.Throwable -> L2d
            long r0 = r13.p()     // Catch: java.lang.Throwable -> L2d
            int r2 = r13.l     // Catch: java.lang.Throwable -> L2d
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L2d
            long r9 = r0 + r2
            long r0 = r13.p()     // Catch: java.lang.Throwable -> L2d
            int r2 = r13.l     // Catch: java.lang.Throwable -> L2d
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L2d
            long r0 = r0 + r2
            int r2 = r13.f16149x     // Catch: java.lang.Throwable -> L2d
            long r2 = (long) r2
            long r11 = r0 + r2
            r4 = r13
            r4.u(r5, r7, r9, r11)     // Catch: java.lang.Throwable -> L2a
            kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r4)
            return
        L2a:
            r0 = move-exception
        L2b:
            r13 = r0
            goto L30
        L2d:
            r0 = move-exception
            r4 = r13
            goto L2b
        L30:
            monitor-exit(r4)
            throw r13
    }

    public final java.lang.Object j(Qj.r0 r6, Qj.p0 r7) {
            r5 = this;
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r7 = com.apple.android.music.library3.W.c(r7)
            r1 = 1
            r0.<init>(r1, r7)
            r0.s()
            monitor-enter(r5)
            long r1 = r5.s(r6)     // Catch: java.lang.Throwable -> L2f
            r3 = 0
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 >= 0) goto L1b
            r6.f16207b = r0     // Catch: java.lang.Throwable -> L2f
            goto L20
        L1b:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2f
            r0.resumeWith(r6)     // Catch: java.lang.Throwable -> L2f
        L20:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r5)
            java.lang.Object r5 = r0.r()
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            if (r5 != r6) goto L2c
            return r5
        L2c:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L2f:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
    }

    public final void k() {
            r8 = this;
            int r0 = r8.f16144f
            r1 = 1
            if (r0 != 0) goto La
            int r0 = r8.f16149x
            if (r0 > r1) goto La
            goto L3f
        La:
            java.lang.Object[] r0 = r8.f16146h
            kotlin.jvm.internal.l.d(r0)
        Lf:
            int r2 = r8.f16149x
            if (r2 <= 0) goto L3f
            long r2 = r8.p()
            int r4 = r8.l
            int r5 = r8.f16149x
            int r4 = r4 + r5
            long r6 = (long) r4
            long r2 = r2 + r6
            r6 = 1
            long r2 = r2 - r6
            int r2 = (int) r2
            int r3 = r0.length
            int r3 = r3 - r1
            r2 = r2 & r3
            r2 = r0[r2]
            Uj.y r3 = Qj.q0.f16186a
            if (r2 != r3) goto L3f
            int r5 = r5 + (-1)
            r8.f16149x = r5
            long r2 = r8.p()
            int r4 = r8.l
            int r5 = r8.f16149x
            int r4 = r4 + r5
            long r4 = (long) r4
            long r2 = r2 + r4
            r4 = 0
            Qj.q0.c(r0, r2, r4)
            goto Lf
        L3f:
            return
    }

    public final void m() {
            r10 = this;
            java.lang.Object[] r0 = r10.f16146h
            kotlin.jvm.internal.l.d(r0)
            long r1 = r10.p()
            r3 = 0
            Qj.q0.c(r0, r1, r3)
            int r0 = r10.l
            int r0 = r0 + (-1)
            r10.l = r0
            long r0 = r10.p()
            r2 = 1
            long r0 = r0 + r2
            long r2 = r10.f16147j
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto L22
            r10.f16147j = r0
        L22:
            long r2 = r10.f16148k
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto L4d
            int r2 = r10.f18463b
            if (r2 == 0) goto L4b
            S extends Rj.d<?>[] r2 = r10.f18462a
            if (r2 == 0) goto L4b
            int r3 = r2.length
            r4 = 0
        L32:
            if (r4 >= r3) goto L4b
            r5 = r2[r4]
            if (r5 == 0) goto L48
            Qj.r0 r5 = (Qj.r0) r5
            long r6 = r5.f16206a
            r8 = 0
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 < 0) goto L48
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 >= 0) goto L48
            r5.f16206a = r0
        L48:
            int r4 = r4 + 1
            goto L32
        L4b:
            r10.f16148k = r0
        L4d:
            return
    }

    public final void n(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.l
            int r1 = r6.f16149x
            int r0 = r0 + r1
            java.lang.Object[] r1 = r6.f16146h
            r2 = 2
            if (r1 != 0) goto L11
            r1 = 0
            r3 = 0
            java.lang.Object[] r1 = r6.q(r1, r3, r2)
            goto L1a
        L11:
            int r3 = r1.length
            if (r0 < r3) goto L1a
            int r3 = r1.length
            int r3 = r3 * r2
            java.lang.Object[] r1 = r6.q(r1, r0, r3)
        L1a:
            long r2 = r6.p()
            long r4 = (long) r0
            long r2 = r2 + r4
            Qj.q0.c(r1, r2, r7)
            return
    }

    public final kotlin.coroutines.Continuation<kotlin.Unit>[] o(kotlin.coroutines.Continuation<kotlin.Unit>[] r11) {
            r10 = this;
            int r0 = r11.length
            int r1 = r10.f18463b
            if (r1 == 0) goto L43
            S extends Rj.d<?>[] r1 = r10.f18462a
            if (r1 == 0) goto L43
            int r2 = r1.length
            r3 = 0
        Lb:
            if (r3 >= r2) goto L43
            r4 = r1[r3]
            if (r4 == 0) goto L40
            Qj.r0 r4 = (Qj.r0) r4
            Nj.l r5 = r4.f16207b
            if (r5 != 0) goto L18
            goto L40
        L18:
            long r6 = r10.s(r4)
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 < 0) goto L40
            int r6 = r11.length
            if (r0 < r6) goto L35
            int r6 = r11.length
            r7 = 2
            int r6 = r6 * r7
            int r6 = java.lang.Math.max(r7, r6)
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r6)
            java.lang.String r6 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r11, r6)
        L35:
            r6 = r11
            kotlin.coroutines.Continuation[] r6 = (kotlin.coroutines.Continuation[]) r6
            int r7 = r0 + 1
            r6[r0] = r5
            r0 = 0
            r4.f16207b = r0
            r0 = r7
        L40:
            int r3 = r3 + 1
            goto Lb
        L43:
            kotlin.coroutines.Continuation[] r11 = (kotlin.coroutines.Continuation[]) r11
            return r11
    }

    public final long p() {
            r4 = this;
            long r0 = r4.f16148k
            long r2 = r4.f16147j
            long r0 = java.lang.Math.min(r0, r2)
            return r0
    }

    public final java.lang.Object[] q(java.lang.Object[] r7, int r8, int r9) {
            r6 = this;
            if (r9 <= 0) goto L20
            java.lang.Object[] r9 = new java.lang.Object[r9]
            r6.f16146h = r9
            if (r7 != 0) goto L9
            goto L1f
        L9:
            long r0 = r6.p()
            r6 = 0
        Le:
            if (r6 >= r8) goto L1f
            long r2 = (long) r6
            long r2 = r2 + r0
            int r4 = (int) r2
            int r5 = r7.length
            int r5 = r5 + (-1)
            r4 = r4 & r5
            r4 = r7[r4]
            Qj.q0.c(r9, r2, r4)
            int r6 = r6 + 1
            goto Le
        L1f:
            return r9
        L20:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Buffer size overflow"
            r6.<init>(r7)
            throw r6
    }

    public final boolean r(T r13) {
            r12 = this;
            int r1 = r12.f18463b
            int r2 = r12.f16143e
            r9 = 1
            if (r1 != 0) goto L23
            if (r2 != 0) goto Lb
            goto L84
        Lb:
            r12.n(r13)
            int r1 = r12.l
            int r1 = r1 + r9
            r12.l = r1
            if (r1 <= r2) goto L18
            r12.m()
        L18:
            long r1 = r12.p()
            int r3 = r12.l
            long r3 = (long) r3
            long r1 = r1 + r3
            r12.f16148k = r1
            return r9
        L23:
            int r1 = r12.l
            int r3 = r12.f16144f
            if (r1 < r3) goto L4c
            long r4 = r12.f16148k
            long r6 = r12.f16147j
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 > 0) goto L4c
            int[] r1 = Qj.o0.b.f16154a
            Pj.a r4 = r12.f16145g
            int r4 = r4.ordinal()
            r1 = r1[r4]
            if (r1 == r9) goto L4a
            r4 = 2
            if (r1 == r4) goto L84
            r4 = 3
            if (r1 != r4) goto L44
            goto L4c
        L44:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L4a:
            r0 = 0
            return r0
        L4c:
            r12.n(r13)
            int r1 = r12.l
            int r1 = r1 + r9
            r12.l = r1
            if (r1 <= r3) goto L59
            r12.m()
        L59:
            long r3 = r12.p()
            int r1 = r12.l
            long r5 = (long) r1
            long r3 = r3 + r5
            long r5 = r12.f16147j
            long r3 = r3 - r5
            int r1 = (int) r3
            if (r1 <= r2) goto L84
            r1 = 1
            long r1 = r1 + r5
            long r3 = r12.f16148k
            long r5 = r12.p()
            int r7 = r12.l
            long r7 = (long) r7
            long r5 = r5 + r7
            long r7 = r12.p()
            int r10 = r12.l
            long r10 = (long) r10
            long r7 = r7 + r10
            int r10 = r12.f16149x
            long r10 = (long) r10
            long r7 = r7 + r10
            r0 = r12
            r0.u(r1, r3, r5, r7)
        L84:
            return r9
    }

    public final long s(Qj.r0 r7) {
            r6 = this;
            long r0 = r7.f16206a
            long r2 = r6.p()
            int r7 = r6.l
            long r4 = (long) r7
            long r2 = r2 + r4
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 >= 0) goto Lf
            goto L24
        Lf:
            int r7 = r6.f16144f
            if (r7 <= 0) goto L14
            goto L21
        L14:
            long r2 = r6.p()
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 <= 0) goto L1d
            goto L21
        L1d:
            int r6 = r6.f16149x
            if (r6 != 0) goto L24
        L21:
            r6 = -1
            return r6
        L24:
            return r0
    }

    public final java.lang.Object t(Qj.r0 r9) {
            r8 = this;
            kotlin.coroutines.Continuation<kotlin.Unit>[] r0 = Rj.c.f18466a
            monitor-enter(r8)
            long r1 = r8.s(r9)     // Catch: java.lang.Throwable -> L10
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 >= 0) goto L12
            Uj.y r9 = Qj.q0.f16186a     // Catch: java.lang.Throwable -> L10
            goto L34
        L10:
            r9 = move-exception
            goto L46
        L12:
            long r3 = r9.f16206a     // Catch: java.lang.Throwable -> L10
            java.lang.Object[] r0 = r8.f16146h     // Catch: java.lang.Throwable -> L10
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L10
            int r5 = (int) r1     // Catch: java.lang.Throwable -> L10
            int r6 = r0.length     // Catch: java.lang.Throwable -> L10
            int r6 = r6 + (-1)
            r5 = r5 & r6
            r0 = r0[r5]     // Catch: java.lang.Throwable -> L10
            boolean r5 = r0 instanceof Qj.o0.a     // Catch: java.lang.Throwable -> L10
            if (r5 == 0) goto L28
            Qj.o0$a r0 = (Qj.o0.a) r0     // Catch: java.lang.Throwable -> L10
            java.lang.Object r0 = r0.f16152c     // Catch: java.lang.Throwable -> L10
        L28:
            r5 = 1
            long r1 = r1 + r5
            r9.f16206a = r1     // Catch: java.lang.Throwable -> L10
            kotlin.coroutines.Continuation[] r9 = r8.v(r3)     // Catch: java.lang.Throwable -> L10
            r7 = r0
            r0 = r9
            r9 = r7
        L34:
            monitor-exit(r8)
            int r8 = r0.length
            r1 = 0
        L37:
            if (r1 >= r8) goto L45
            r2 = r0[r1]
            if (r2 == 0) goto L42
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r2.resumeWith(r3)
        L42:
            int r1 = r1 + 1
            goto L37
        L45:
            return r9
        L46:
            monitor-exit(r8)
            throw r9
    }

    public final void u(long r7, long r9, long r11, long r13) {
            r6 = this;
            long r0 = java.lang.Math.min(r9, r7)
            long r2 = r6.p()
        L8:
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 >= 0) goto L19
            java.lang.Object[] r4 = r6.f16146h
            kotlin.jvm.internal.l.d(r4)
            r5 = 0
            Qj.q0.c(r4, r2, r5)
            r4 = 1
            long r2 = r2 + r4
            goto L8
        L19:
            r6.f16147j = r7
            r6.f16148k = r9
            long r7 = r11 - r0
            int r7 = (int) r7
            r6.l = r7
            long r13 = r13 - r11
            int r7 = (int) r13
            r6.f16149x = r7
            return
    }

    public final kotlin.coroutines.Continuation<kotlin.Unit>[] v(long r22) {
            r21 = this;
            r0 = r21
            long r1 = r0.f16148k
            int r1 = (r22 > r1 ? 1 : (r22 == r1 ? 0 : -1))
            kotlin.coroutines.Continuation<kotlin.Unit>[] r2 = Rj.c.f18466a
            if (r1 <= 0) goto Lb
            goto L47
        Lb:
            long r3 = r0.p()
            int r1 = r0.l
            long r5 = (long) r1
            long r5 = r5 + r3
            int r1 = r0.f16144f
            r7 = 1
            if (r1 != 0) goto L1e
            int r9 = r0.f16149x
            if (r9 <= 0) goto L1e
            long r5 = r5 + r7
        L1e:
            int r9 = r0.f18463b
            r10 = 0
            if (r9 == 0) goto L41
            S extends Rj.d<?>[] r9 = r0.f18462a
            if (r9 == 0) goto L41
            int r11 = r9.length
            r12 = r10
        L29:
            if (r12 >= r11) goto L41
            r13 = r9[r12]
            if (r13 == 0) goto L3e
            Qj.r0 r13 = (Qj.r0) r13
            long r13 = r13.f16206a
            r15 = 0
            int r15 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r15 < 0) goto L3e
            int r15 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r15 >= 0) goto L3e
            r5 = r13
        L3e:
            int r12 = r12 + 1
            goto L29
        L41:
            long r11 = r0.f16148k
            int r9 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r9 > 0) goto L48
        L47:
            return r2
        L48:
            long r11 = r0.p()
            int r9 = r0.l
            long r13 = (long) r9
            long r11 = r11 + r13
            int r9 = r0.f18463b
            if (r9 <= 0) goto L60
            long r13 = r11 - r5
            int r9 = (int) r13
            int r13 = r0.f16149x
            int r9 = r1 - r9
            int r9 = java.lang.Math.min(r13, r9)
            goto L62
        L60:
            int r9 = r0.f16149x
        L62:
            int r13 = r0.f16149x
            long r13 = (long) r13
            long r13 = r13 + r11
            Uj.y r15 = Qj.q0.f16186a
            if (r9 <= 0) goto Lb5
            kotlin.coroutines.Continuation[] r2 = new kotlin.coroutines.Continuation[r9]
            r22 = r7
            java.lang.Object[] r7 = r0.f16146h
            kotlin.jvm.internal.l.d(r7)
            r8 = r1
            r16 = r2
            r1 = r11
        L77:
            int r17 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r17 >= 0) goto Lb0
            r17 = r3
            int r3 = (int) r11
            int r4 = r7.length
            int r4 = r4 + (-1)
            r3 = r3 & r4
            r3 = r7[r3]
            if (r3 == r15) goto La7
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter"
            kotlin.jvm.internal.l.e(r3, r4)
            Qj.o0$a r3 = (Qj.o0.a) r3
            int r4 = r10 + 1
            r19 = r5
            Nj.l r5 = r3.f16153d
            r16[r10] = r5
            Qj.q0.c(r7, r11, r15)
            java.lang.Object r3 = r3.f16152c
            Qj.q0.c(r7, r1, r3)
            long r1 = r1 + r22
            if (r4 >= r9) goto La3
            r10 = r4
            goto La9
        La3:
            r11 = r1
            r9 = r16
            goto Lbd
        La7:
            r19 = r5
        La9:
            long r11 = r11 + r22
            r3 = r17
            r5 = r19
            goto L77
        Lb0:
            r17 = r3
            r19 = r5
            goto La3
        Lb5:
            r17 = r3
            r19 = r5
            r22 = r7
            r8 = r1
            r9 = r2
        Lbd:
            long r1 = r11 - r17
            int r1 = (int) r1
            int r2 = r0.f18463b
            if (r2 != 0) goto Lc6
            r3 = r11
            goto Lc8
        Lc6:
            r3 = r19
        Lc8:
            long r5 = r0.f16147j
            int r2 = r0.f16143e
            int r1 = java.lang.Math.min(r2, r1)
            long r1 = (long) r1
            long r1 = r11 - r1
            long r1 = java.lang.Math.max(r5, r1)
            if (r8 != 0) goto Lf3
            int r5 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r5 >= 0) goto Lf3
            java.lang.Object[] r5 = r0.f16146h
            kotlin.jvm.internal.l.d(r5)
            int r6 = (int) r1
            int r7 = r5.length
            int r7 = r7 + (-1)
            r6 = r6 & r7
            r5 = r5[r6]
            boolean r5 = kotlin.jvm.internal.l.c(r5, r15)
            if (r5 == 0) goto Lf3
            long r11 = r11 + r22
            long r1 = r1 + r22
        Lf3:
            r5 = r11
            r7 = r13
            r0.u(r1, r3, r5, r7)
            r0.k()
            int r1 = r9.length
            if (r1 != 0) goto Lff
            return r9
        Lff:
            kotlin.coroutines.Continuation[] r0 = r0.o(r9)
            return r0
    }
}
