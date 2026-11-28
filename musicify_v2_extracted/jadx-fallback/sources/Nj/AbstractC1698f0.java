package Nj;

/* JADX INFO: renamed from: Nj.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1698f0 extends Nj.AbstractC1700g0 implements Nj.P {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f13621f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater f13622g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f13623h = null;
    private volatile /* synthetic */ java.lang.Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ java.lang.Object _queue$volatile;

    /* JADX INFO: renamed from: Nj.f0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends Nj.AbstractC1698f0.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Nj.C1709l f13624c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Nj.AbstractC1698f0 f13625d;

        public a(Nj.AbstractC1698f0 r1, long r2, Nj.C1709l r4) {
                r0 = this;
                r0.f13625d = r1
                r0.<init>(r2)
                r0.f13624c = r4
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                kotlin.Unit r0 = kotlin.Unit.f62964a
                Nj.l r1 = r2.f13624c
                Nj.f0 r2 = r2.f13625d
                r1.C(r2, r0)
                return
        }

        @Override // Nj.AbstractC1698f0.c
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = super.toString()
                r0.append(r1)
                Nj.l r2 = r2.f13624c
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: Nj.f0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Nj.AbstractC1698f0.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.Runnable f13626c;

        public b(java.lang.Runnable r1, long r2) {
                r0 = this;
                r0.<init>(r2)
                r0.f13626c = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                java.lang.Runnable r0 = r0.f13626c
                r0.run()
                return
        }

        @Override // Nj.AbstractC1698f0.c
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = super.toString()
                r0.append(r1)
                java.lang.Runnable r2 = r2.f13626c
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: Nj.f0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c implements java.lang.Runnable, java.lang.Comparable<Nj.AbstractC1698f0.c>, Nj.InterfaceC1688a0, Uj.G {
        private volatile java.lang.Object _heap;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f13627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13628b;

        public c(long r1) {
                r0 = this;
                r0.<init>()
                r0.f13627a = r1
                r1 = -1
                r0.f13628b = r1
                return
        }

        @Override // java.lang.Comparable
        public final int compareTo(Nj.AbstractC1698f0.c r3) {
                r2 = this;
                Nj.f0$c r3 = (Nj.AbstractC1698f0.c) r3
                long r0 = r2.f13627a
                long r2 = r3.f13627a
                long r0 = r0 - r2
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 <= 0) goto Lf
                r2 = 1
                return r2
            Lf:
                if (r2 >= 0) goto L13
                r2 = -1
                return r2
            L13:
                r2 = 0
                return r2
        }

        @Override // Nj.InterfaceC1688a0
        public final void dispose() {
                r5 = this;
                monitor-enter(r5)
                java.lang.Object r0 = r5._heap     // Catch: java.lang.Throwable -> L11
                Uj.y r1 = Nj.C1702h0.f13631a     // Catch: java.lang.Throwable -> L11
                if (r0 != r1) goto L9
                monitor-exit(r5)
                return
            L9:
                boolean r2 = r0 instanceof Nj.AbstractC1698f0.d     // Catch: java.lang.Throwable -> L11
                r3 = 0
                if (r2 == 0) goto L13
                Nj.f0$d r0 = (Nj.AbstractC1698f0.d) r0     // Catch: java.lang.Throwable -> L11
                goto L14
            L11:
                r0 = move-exception
                goto L33
            L13:
                r0 = r3
            L14:
                if (r0 == 0) goto L2d
                monitor-enter(r0)     // Catch: java.lang.Throwable -> L11
                java.lang.Object r2 = r5._heap     // Catch: java.lang.Throwable -> L2a
                boolean r4 = r2 instanceof Uj.F     // Catch: java.lang.Throwable -> L2a
                if (r4 == 0) goto L20
                r3 = r2
                Uj.F r3 = (Uj.F) r3     // Catch: java.lang.Throwable -> L2a
            L20:
                if (r3 != 0) goto L23
                goto L28
            L23:
                int r2 = r5.f13628b     // Catch: java.lang.Throwable -> L2a
                r0.b(r2)     // Catch: java.lang.Throwable -> L2a
            L28:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
                goto L2d
            L2a:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
                throw r1     // Catch: java.lang.Throwable -> L11
            L2d:
                r5._heap = r1     // Catch: java.lang.Throwable -> L11
                kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L11
                monitor-exit(r5)
                return
            L33:
                monitor-exit(r5)
                throw r0
        }

        @Override // Uj.G
        public final void e(Nj.AbstractC1698f0.d r3) {
                r2 = this;
                java.lang.Object r0 = r2._heap
                Uj.y r1 = Nj.C1702h0.f13631a
                if (r0 == r1) goto L9
                r2._heap = r3
                return
            L9:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Failed requirement."
                r2.<init>(r3)
                throw r2
        }

        public final int g(long r9, Nj.AbstractC1698f0.d r11, Nj.AbstractC1698f0 r12) {
                r8 = this;
                monitor-enter(r8)
                java.lang.Object r0 = r8._heap     // Catch: java.lang.Throwable -> L2c
                Uj.y r1 = Nj.C1702h0.f13631a     // Catch: java.lang.Throwable -> L2c
                if (r0 != r1) goto La
                monitor-exit(r8)
                r8 = 2
                return r8
            La:
                monitor-enter(r11)     // Catch: java.lang.Throwable -> L2c
                T extends Uj.G & java.lang.Comparable<? super T>[] r0 = r11.f22914a     // Catch: java.lang.Throwable -> L35
                r1 = 0
                if (r0 == 0) goto L13
                r0 = r0[r1]     // Catch: java.lang.Throwable -> L35
                goto L14
            L13:
                r0 = 0
            L14:
                Nj.f0$c r0 = (Nj.AbstractC1698f0.c) r0     // Catch: java.lang.Throwable -> L35
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = Nj.AbstractC1698f0.f13621f     // Catch: java.lang.Throwable -> L35
                r12.getClass()     // Catch: java.lang.Throwable -> L35
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = Nj.AbstractC1698f0.f13623h     // Catch: java.lang.Throwable -> L35
                int r12 = r2.get(r12)     // Catch: java.lang.Throwable -> L35
                r2 = 1
                if (r12 != r2) goto L26
                r12 = r2
                goto L27
            L26:
                r12 = r1
            L27:
                if (r12 == 0) goto L2e
                monitor-exit(r11)     // Catch: java.lang.Throwable -> L2c
                monitor-exit(r8)
                return r2
            L2c:
                r9 = move-exception
                goto L5e
            L2e:
                r2 = 0
                if (r0 != 0) goto L37
                r11.f13629c = r9     // Catch: java.lang.Throwable -> L35
                goto L4b
            L35:
                r9 = move-exception
                goto L5c
            L37:
                long r4 = r0.f13627a     // Catch: java.lang.Throwable -> L35
                long r6 = r4 - r9
                int r12 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r12 < 0) goto L40
                goto L41
            L40:
                r9 = r4
            L41:
                long r4 = r11.f13629c     // Catch: java.lang.Throwable -> L35
                long r4 = r9 - r4
                int r12 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r12 <= 0) goto L4b
                r11.f13629c = r9     // Catch: java.lang.Throwable -> L35
            L4b:
                long r9 = r8.f13627a     // Catch: java.lang.Throwable -> L35
                long r4 = r11.f13629c     // Catch: java.lang.Throwable -> L35
                long r9 = r9 - r4
                int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
                if (r9 >= 0) goto L56
                r8.f13627a = r4     // Catch: java.lang.Throwable -> L35
            L56:
                r11.a(r8)     // Catch: java.lang.Throwable -> L35
                monitor-exit(r11)     // Catch: java.lang.Throwable -> L2c
                monitor-exit(r8)
                return r1
            L5c:
                monitor-exit(r11)     // Catch: java.lang.Throwable -> L2c
                throw r9     // Catch: java.lang.Throwable -> L2c
            L5e:
                monitor-exit(r8)
                throw r9
        }

        @Override // Uj.G
        public final void setIndex(int r1) {
                r0 = this;
                r0.f13628b = r1
                return
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Delayed[nanos="
                r0.<init>(r1)
                long r1 = r3.f13627a
                r0.append(r1)
                r3 = 93
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: renamed from: Nj.f0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends Uj.F<Nj.AbstractC1698f0.c> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f13629c;
    }

    static {
            java.lang.String r0 = "_queue$volatile"
            java.lang.Class<Nj.f0> r1 = Nj.AbstractC1698f0.class
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Nj.AbstractC1698f0.f13621f = r0
            java.lang.String r0 = "_delayed$volatile"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            Nj.AbstractC1698f0.f13622g = r0
            java.lang.String r0 = "_isCompleted$volatile"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r1, r0)
            Nj.AbstractC1698f0.f13623h = r0
            return
    }

    public AbstractC1698f0() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // Nj.AbstractC1696e0
    public final long L0() {
            r10 = this;
            boolean r0 = r10.M0()
            r1 = 0
            if (r0 == 0) goto La
            goto Lb3
        La:
            r10.Q0()
        Ld:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.AbstractC1698f0.f13621f
            java.lang.Object r3 = r0.get(r10)
            Uj.y r4 = Nj.C1702h0.f13632b
            r5 = 0
            if (r3 != 0) goto L1a
        L18:
            r7 = r5
            goto L4a
        L1a:
            boolean r6 = r3 instanceof Uj.o
            if (r6 == 0) goto L3e
            r6 = r3
            Uj.o r6 = (Uj.o) r6
            java.lang.Object r7 = r6.d()
            Uj.y r8 = Uj.o.f22949g
            if (r7 == r8) goto L2c
            java.lang.Runnable r7 = (java.lang.Runnable) r7
            goto L4a
        L2c:
            Uj.o r6 = r6.c()
        L30:
            boolean r4 = r0.compareAndSet(r10, r3, r6)
            if (r4 == 0) goto L37
            goto Ld
        L37:
            java.lang.Object r4 = r0.get(r10)
            if (r4 == r3) goto L30
            goto Ld
        L3e:
            if (r3 != r4) goto L41
            goto L18
        L41:
            boolean r6 = r0.compareAndSet(r10, r3, r5)
            if (r6 == 0) goto Lb9
            r7 = r3
            java.lang.Runnable r7 = (java.lang.Runnable) r7
        L4a:
            if (r7 == 0) goto L50
            r7.run()
            return r1
        L50:
            bi.l<Nj.W<?>> r3 = r10.f13619d
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r3 != 0) goto L5b
        L59:
            r8 = r6
            goto L63
        L5b:
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L62
            goto L59
        L62:
            r8 = r1
        L63:
            int r3 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r3 != 0) goto L68
            goto Lb3
        L68:
            java.lang.Object r0 = r0.get(r10)
            if (r0 == 0) goto L90
            boolean r3 = r0 instanceof Uj.o
            if (r3 == 0) goto L8d
            Uj.o r0 = (Uj.o) r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = Uj.o.f22948f
            long r3 = r3.get(r0)
            r8 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r8 = r8 & r3
            int r0 = (int) r8
            r8 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r8
            r8 = 30
            long r3 = r3 >> r8
            int r3 = (int) r3
            if (r0 != r3) goto L8c
            goto L90
        L8c:
            return r1
        L8d:
            if (r0 != r4) goto Lb3
            goto Lb8
        L90:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.AbstractC1698f0.f13622g
            java.lang.Object r10 = r0.get(r10)
            Nj.f0$d r10 = (Nj.AbstractC1698f0.d) r10
            if (r10 == 0) goto Lb8
            monitor-enter(r10)
            T extends Uj.G & java.lang.Comparable<? super T>[] r0 = r10.f22914a     // Catch: java.lang.Throwable -> Lb5
            if (r0 == 0) goto La2
            r3 = 0
            r5 = r0[r3]     // Catch: java.lang.Throwable -> Lb5
        La2:
            monitor-exit(r10)
            Nj.f0$c r5 = (Nj.AbstractC1698f0.c) r5
            if (r5 != 0) goto La8
            goto Lb8
        La8:
            long r3 = r5.f13627a
            long r5 = java.lang.System.nanoTime()
            long r3 = r3 - r5
            int r10 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r10 >= 0) goto Lb4
        Lb3:
            return r1
        Lb4:
            return r3
        Lb5:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        Lb8:
            return r6
        Lb9:
            java.lang.Object r6 = r0.get(r10)
            if (r6 == r3) goto L41
            goto Ld
    }

    public void P0(java.lang.Runnable r2) {
            r1 = this;
            r1.Q0()
            boolean r0 = r1.R0(r2)
            if (r0 == 0) goto L17
            java.lang.Thread r1 = r1.N0()
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            if (r2 == r1) goto L16
            java.util.concurrent.locks.LockSupport.unpark(r1)
        L16:
            return
        L17:
            Nj.L r1 = Nj.L.f13571j
            r1.P0(r2)
            return
    }

    public final void Q0() {
            r10 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.AbstractC1698f0.f13622g
            java.lang.Object r0 = r0.get(r10)
            Nj.f0$d r0 = (Nj.AbstractC1698f0.d) r0
            if (r0 == 0) goto L48
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Uj.F.f22913b
            int r1 = r1.get(r0)
            if (r1 != 0) goto L13
            return
        L13:
            long r1 = java.lang.System.nanoTime()
        L17:
            monitor-enter(r0)
            T extends Uj.G & java.lang.Comparable<? super T>[] r3 = r0.f22914a     // Catch: java.lang.Throwable -> L37
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L21
            r3 = r3[r5]     // Catch: java.lang.Throwable -> L37
            goto L22
        L21:
            r3 = r4
        L22:
            if (r3 != 0) goto L26
            monitor-exit(r0)
            goto L41
        L26:
            Nj.f0$c r3 = (Nj.AbstractC1698f0.c) r3     // Catch: java.lang.Throwable -> L37
            long r6 = r3.f13627a     // Catch: java.lang.Throwable -> L37
            long r6 = r1 - r6
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 < 0) goto L39
            boolean r3 = r10.R0(r3)     // Catch: java.lang.Throwable -> L37
            goto L3a
        L37:
            r10 = move-exception
            goto L46
        L39:
            r3 = r5
        L3a:
            if (r3 == 0) goto L40
            Uj.G r4 = r0.b(r5)     // Catch: java.lang.Throwable -> L37
        L40:
            monitor-exit(r0)
        L41:
            Nj.f0$c r4 = (Nj.AbstractC1698f0.c) r4
            if (r4 != 0) goto L17
            goto L48
        L46:
            monitor-exit(r0)
            throw r10
        L48:
            return
    }

    public final boolean R0(java.lang.Runnable r7) {
            r6 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.AbstractC1698f0.f13621f
            java.lang.Object r1 = r0.get(r6)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = Nj.AbstractC1698f0.f13623h
            int r2 = r2.get(r6)
            r3 = 0
            r4 = 1
            if (r2 != r4) goto L12
            r2 = r4
            goto L13
        L12:
            r2 = r3
        L13:
            if (r2 == 0) goto L16
            goto L50
        L16:
            if (r1 != 0) goto L27
        L18:
            r1 = 0
            boolean r1 = r0.compareAndSet(r6, r1, r7)
            if (r1 == 0) goto L20
            goto L67
        L20:
            java.lang.Object r1 = r0.get(r6)
            if (r1 == 0) goto L18
            goto L0
        L27:
            boolean r2 = r1 instanceof Uj.o
            if (r2 == 0) goto L4c
            r2 = r1
            Uj.o r2 = (Uj.o) r2
            int r5 = r2.a(r7)
            if (r5 == 0) goto L67
            if (r5 == r4) goto L3a
            r0 = 2
            if (r5 == r0) goto L50
            goto L0
        L3a:
            Uj.o r2 = r2.c()
        L3e:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L45
            goto L0
        L45:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L3e
            goto L0
        L4c:
            Uj.y r2 = Nj.C1702h0.f13632b
            if (r1 != r2) goto L51
        L50:
            return r3
        L51:
            Uj.o r2 = new Uj.o
            r3 = 8
            r2.<init>(r3, r4)
            r3 = r1
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.a(r3)
            r2.a(r7)
        L61:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L68
        L67:
            return r4
        L68:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L61
            goto L0
    }

    public final boolean S0() {
            r7 = this;
            bi.l<Nj.W<?>> r0 = r7.f13619d
            r1 = 1
            if (r0 == 0) goto La
            boolean r0 = r0.isEmpty()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 0
            if (r0 != 0) goto Lf
            goto L50
        Lf:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.AbstractC1698f0.f13622g
            java.lang.Object r0 = r0.get(r7)
            Nj.f0$d r0 = (Nj.AbstractC1698f0.d) r0
            if (r0 == 0) goto L23
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = Uj.F.f22913b
            int r0 = r3.get(r0)
            if (r0 != 0) goto L22
            goto L23
        L22:
            return r2
        L23:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.AbstractC1698f0.f13621f
            java.lang.Object r7 = r0.get(r7)
            if (r7 != 0) goto L2c
            goto L4f
        L2c:
            boolean r0 = r7 instanceof Uj.o
            if (r0 == 0) goto L4b
            Uj.o r7 = (Uj.o) r7
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Uj.o.f22948f
            long r3 = r0.get(r7)
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r3
            int r7 = (int) r5
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r5
            r0 = 30
            long r3 = r3 >> r0
            int r0 = (int) r3
            if (r7 != r0) goto L4a
            return r1
        L4a:
            return r2
        L4b:
            Uj.y r0 = Nj.C1702h0.f13632b
            if (r7 != r0) goto L50
        L4f:
            return r1
        L50:
            return r2
    }

    public final void T0(long r7, Nj.AbstractC1698f0.c r9) {
            r6 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Nj.AbstractC1698f0.f13623h
            int r0 = r0.get(r6)
            r1 = 0
            r2 = 1
            if (r0 != r2) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r1
        Ld:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = Nj.AbstractC1698f0.f13622g
            r4 = 0
            if (r0 == 0) goto L14
            r0 = r2
            goto L3d
        L14:
            java.lang.Object r0 = r3.get(r6)
            Nj.f0$d r0 = (Nj.AbstractC1698f0.d) r0
            if (r0 != 0) goto L39
            Nj.f0$d r5 = new Nj.f0$d
            r5.<init>()
            r5.f13629c = r7
        L23:
            boolean r0 = r3.compareAndSet(r6, r4, r5)
            if (r0 == 0) goto L2a
            goto L30
        L2a:
            java.lang.Object r0 = r3.get(r6)
            if (r0 == 0) goto L23
        L30:
            java.lang.Object r0 = r3.get(r6)
            kotlin.jvm.internal.l.d(r0)
            Nj.f0$d r0 = (Nj.AbstractC1698f0.d) r0
        L39:
            int r0 = r9.g(r7, r0, r6)
        L3d:
            if (r0 == 0) goto L51
            if (r0 == r2) goto L4d
            r6 = 2
            if (r0 != r6) goto L45
            goto L76
        L45:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "unexpected result"
            r6.<init>(r7)
            throw r6
        L4d:
            r6.O0(r7, r9)
            return
        L51:
            java.lang.Object r7 = r3.get(r6)
            Nj.f0$d r7 = (Nj.AbstractC1698f0.d) r7
            if (r7 == 0) goto L67
            monitor-enter(r7)
            T extends Uj.G & java.lang.Comparable<? super T>[] r8 = r7.f22914a     // Catch: java.lang.Throwable -> L64
            if (r8 == 0) goto L60
            r4 = r8[r1]     // Catch: java.lang.Throwable -> L64
        L60:
            monitor-exit(r7)
            Nj.f0$c r4 = (Nj.AbstractC1698f0.c) r4
            goto L67
        L64:
            r6 = move-exception
            monitor-exit(r7)
            throw r6
        L67:
            if (r4 != r9) goto L76
            java.lang.Thread r6 = r6.N0()
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            if (r7 == r6) goto L76
            java.util.concurrent.locks.LockSupport.unpark(r6)
        L76:
            return
    }

    @Override // Nj.C
    public final void c0(p108ei.e r1, java.lang.Runnable r2) {
            r0 = this;
            r0.P0(r2)
            return
    }

    public Nj.InterfaceC1688a0 h(long r1, java.lang.Runnable r3, p108ei.e r4) {
            r0 = this;
            Nj.P r0 = Nj.M.f13573a
            Nj.a0 r0 = r0.h(r1, r3, r4)
            return r0
    }

    @Override // Nj.P
    public final void n(long r4, Nj.C1709l r6) {
            r3 = this;
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L7
            goto L1a
        L7:
            r0 = 9223372036854(0x8637bd05af6, double:4.5569512622224E-311)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L16
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L1a
        L16:
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 * r4
        L1a:
            r4 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 >= 0) goto L38
            long r4 = java.lang.System.nanoTime()
            Nj.f0$a r2 = new Nj.f0$a
            long r0 = r0 + r4
            r2.<init>(r3, r0, r6)
            r3.T0(r4, r2)
            Nj.b0 r3 = new Nj.b0
            r3.<init>(r2)
            r6.v(r3)
        L38:
            return
    }

    @Override // Nj.AbstractC1696e0
    public void shutdown() {
            r6 = this;
            java.lang.ThreadLocal<Nj.e0> r0 = Nj.N0.f13574a
            r1 = 0
            r0.set(r1)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Nj.AbstractC1698f0.f13623h
            r2 = 1
            r0.set(r6, r2)
        Lc:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.AbstractC1698f0.f13621f
            java.lang.Object r3 = r0.get(r6)
            Uj.y r4 = Nj.C1702h0.f13632b
            if (r3 != 0) goto L24
        L16:
            boolean r3 = r0.compareAndSet(r6, r1, r4)
            if (r3 == 0) goto L1d
            goto L44
        L1d:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == 0) goto L16
            goto Lc
        L24:
            boolean r5 = r3 instanceof Uj.o
            if (r5 == 0) goto L2e
            Uj.o r3 = (Uj.o) r3
            r3.b()
            goto L44
        L2e:
            if (r3 != r4) goto L31
            goto L44
        L31:
            Uj.o r4 = new Uj.o
            r5 = 8
            r4.<init>(r5, r2)
            r5 = r3
            java.lang.Runnable r5 = (java.lang.Runnable) r5
            r4.a(r5)
        L3e:
            boolean r5 = r0.compareAndSet(r6, r3, r4)
            if (r5 == 0) goto L7b
        L44:
            long r2 = r6.L0()
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L44
            long r2 = java.lang.System.nanoTime()
        L52:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.AbstractC1698f0.f13622g
            java.lang.Object r0 = r0.get(r6)
            Nj.f0$d r0 = (Nj.AbstractC1698f0.d) r0
            if (r0 == 0) goto L7a
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = Uj.F.f22913b     // Catch: java.lang.Throwable -> L6b
            int r4 = r4.get(r0)     // Catch: java.lang.Throwable -> L6b
            if (r4 <= 0) goto L6d
            r4 = 0
            Uj.G r4 = r0.b(r4)     // Catch: java.lang.Throwable -> L6b
            goto L6e
        L6b:
            r6 = move-exception
            goto L78
        L6d:
            r4 = r1
        L6e:
            monitor-exit(r0)
            Nj.f0$c r4 = (Nj.AbstractC1698f0.c) r4
            if (r4 != 0) goto L74
            goto L7a
        L74:
            r6.O0(r2, r4)
            goto L52
        L78:
            monitor-exit(r0)
            throw r6
        L7a:
            return
        L7b:
            java.lang.Object r5 = r0.get(r6)
            if (r5 == r3) goto L3e
            goto Lc
    }
}
