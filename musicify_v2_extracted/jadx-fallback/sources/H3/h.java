package H3;

import H3.e;
import H3.f;
import H3.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class h<I extends H3.f, O extends H3.g, E extends H3.e> implements H3.d<I, O, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H3.h.a f6075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f6076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayDeque<I> f6077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayDeque<O> f6078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I[] f6079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O[] f6080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public I f6083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public E f6084j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6085k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f6086m;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends java.lang.Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H3.h f6087a;

        public a(H3.h r1) {
                r0 = this;
                r0.f6087a = r1
                java.lang.String r1 = "ExoPlayer:SimpleDecoder"
                r0.<init>(r1)
                return
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
                r1 = this;
                H3.h r1 = r1.f6087a
            L2:
                boolean r0 = r1.g()     // Catch: java.lang.InterruptedException -> La
                if (r0 == 0) goto L9
                goto L2
            L9:
                return
            La:
                r1 = move-exception
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                r0.<init>(r1)
                throw r0
        }
    }

    public h(I[] r4, O[] r5) {
            r3 = this;
            r3.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r3.f6076b = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f6086m = r0
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r3.f6077c = r0
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r3.f6078d = r0
            r3.f6079e = r4
            int r4 = r4.length
            r3.f6081g = r4
            r4 = 0
            r0 = r4
        L26:
            int r1 = r3.f6081g
            if (r0 >= r1) goto L35
            I extends H3.f[] r1 = r3.f6079e
            H3.f r2 = r3.c()
            r1[r0] = r2
            int r0 = r0 + 1
            goto L26
        L35:
            r3.f6080f = r5
            int r5 = r5.length
            r3.f6082h = r5
        L3a:
            int r5 = r3.f6082h
            if (r4 >= r5) goto L49
            O extends H3.g[] r5 = r3.f6080f
            H3.g r0 = r3.d()
            r5[r4] = r0
            int r4 = r4 + 1
            goto L3a
        L49:
            H3.h$a r4 = new H3.h$a
            r4.<init>(r3)
            r3.f6075a = r4
            r4.start()
            return
    }

    @Override // H3.d
    public final void a(long r4) {
            r3 = this;
            java.lang.Object r0 = r3.f6076b
            monitor-enter(r0)
            int r1 = r3.f6081g     // Catch: java.lang.Throwable -> L11
            I extends H3.f[] r2 = r3.f6079e     // Catch: java.lang.Throwable -> L11
            int r2 = r2.length     // Catch: java.lang.Throwable -> L11
            if (r1 == r2) goto L13
            boolean r1 = r3.f6085k     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto Lf
            goto L13
        Lf:
            r1 = 0
            goto L14
        L11:
            r3 = move-exception
            goto L1b
        L13:
            r1 = 1
        L14:
            F3.m.y(r1)     // Catch: java.lang.Throwable -> L11
            r3.f6086m = r4     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r3
    }

    @Override // H3.d
    public final /* bridge */ /* synthetic */ void b(p450w4.l r1) throws H3.e {
            r0 = this;
            r0.i(r1)
            return
    }

    public abstract I c();

    public abstract O d();

    @Override // H3.d
    public final java.lang.Object dequeueInputBuffer() throws H3.e {
            r4 = this;
            java.lang.Object r0 = r4.f6076b
            monitor-enter(r0)
            E extends H3.e r1 = r4.f6084j     // Catch: java.lang.Throwable -> L23
            if (r1 != 0) goto L25
            I extends H3.f r1 = r4.f6083i     // Catch: java.lang.Throwable -> L23
            r2 = 1
            if (r1 != 0) goto Le
            r1 = r2
            goto Lf
        Le:
            r1 = 0
        Lf:
            F3.m.y(r1)     // Catch: java.lang.Throwable -> L23
            int r1 = r4.f6081g     // Catch: java.lang.Throwable -> L23
            if (r1 != 0) goto L18
            r1 = 0
            goto L1f
        L18:
            I extends H3.f[] r3 = r4.f6079e     // Catch: java.lang.Throwable -> L23
            int r1 = r1 - r2
            r4.f6081g = r1     // Catch: java.lang.Throwable -> L23
            r1 = r3[r1]     // Catch: java.lang.Throwable -> L23
        L1f:
            r4.f6083i = r1     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            return r1
        L23:
            r4 = move-exception
            goto L26
        L25:
            throw r1     // Catch: java.lang.Throwable -> L23
        L26:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            throw r4
    }

    @Override // H3.d
    public final /* bridge */ /* synthetic */ java.lang.Object dequeueOutputBuffer() throws H3.e {
            r0 = this;
            H3.g r0 = r0.h()
            return r0
    }

    public abstract E e(java.lang.Throwable r1);

    public abstract E f(I r1, O r2, boolean r3);

    @Override // H3.d
    public final void flush() {
            r4 = this;
            java.lang.Object r0 = r4.f6076b
            monitor-enter(r0)
            r1 = 1
            r4.f6085k = r1     // Catch: java.lang.Throwable -> L1b
            I extends H3.f r1 = r4.f6083i     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L1d
            r1.g()     // Catch: java.lang.Throwable -> L1b
            int r2 = r4.f6081g     // Catch: java.lang.Throwable -> L1b
            int r3 = r2 + 1
            r4.f6081g = r3     // Catch: java.lang.Throwable -> L1b
            I extends H3.f[] r3 = r4.f6079e     // Catch: java.lang.Throwable -> L1b
            r3[r2] = r1     // Catch: java.lang.Throwable -> L1b
            r1 = 0
            r4.f6083i = r1     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r4 = move-exception
            goto L51
        L1d:
            java.util.ArrayDeque<I extends H3.f> r1 = r4.f6077c     // Catch: java.lang.Throwable -> L1b
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L3b
            java.util.ArrayDeque<I extends H3.f> r1 = r4.f6077c     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r1 = r1.removeFirst()     // Catch: java.lang.Throwable -> L1b
            H3.f r1 = (H3.f) r1     // Catch: java.lang.Throwable -> L1b
            r1.g()     // Catch: java.lang.Throwable -> L1b
            int r2 = r4.f6081g     // Catch: java.lang.Throwable -> L1b
            int r3 = r2 + 1
            r4.f6081g = r3     // Catch: java.lang.Throwable -> L1b
            I extends H3.f[] r3 = r4.f6079e     // Catch: java.lang.Throwable -> L1b
            r3[r2] = r1     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L3b:
            java.util.ArrayDeque<O extends H3.g> r1 = r4.f6078d     // Catch: java.lang.Throwable -> L1b
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L4f
            java.util.ArrayDeque<O extends H3.g> r1 = r4.f6078d     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r1 = r1.removeFirst()     // Catch: java.lang.Throwable -> L1b
            H3.g r1 = (H3.g) r1     // Catch: java.lang.Throwable -> L1b
            r1.n()     // Catch: java.lang.Throwable -> L1b
            goto L3b
        L4f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            return
        L51:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r4
    }

    public final boolean g() throws java.lang.InterruptedException {
            r13 = this;
            java.lang.Object r0 = r13.f6076b
            monitor-enter(r0)
        L3:
            boolean r1 = r13.l     // Catch: java.lang.Throwable -> L20
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L23
            java.util.ArrayDeque<I extends H3.f> r1 = r13.f6077c     // Catch: java.lang.Throwable -> L20
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L20
            if (r1 != 0) goto L17
            int r1 = r13.f6082h     // Catch: java.lang.Throwable -> L20
            if (r1 <= 0) goto L17
            r1 = r3
            goto L18
        L17:
            r1 = r2
        L18:
            if (r1 != 0) goto L23
            java.lang.Object r1 = r13.f6076b     // Catch: java.lang.Throwable -> L20
            r1.wait()     // Catch: java.lang.Throwable -> L20
            goto L3
        L20:
            r13 = move-exception
            goto Lc0
        L23:
            boolean r1 = r13.l     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L29
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            return r2
        L29:
            java.util.ArrayDeque<I extends H3.f> r1 = r13.f6077c     // Catch: java.lang.Throwable -> L20
            java.lang.Object r1 = r1.removeFirst()     // Catch: java.lang.Throwable -> L20
            H3.f r1 = (H3.f) r1     // Catch: java.lang.Throwable -> L20
            O extends H3.g[] r4 = r13.f6080f     // Catch: java.lang.Throwable -> L20
            int r5 = r13.f6082h     // Catch: java.lang.Throwable -> L20
            int r5 = r5 - r3
            r13.f6082h = r5     // Catch: java.lang.Throwable -> L20
            r4 = r4[r5]     // Catch: java.lang.Throwable -> L20
            boolean r5 = r13.f6085k     // Catch: java.lang.Throwable -> L20
            r13.f6085k = r2     // Catch: java.lang.Throwable -> L20
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            r0 = 4
            boolean r6 = r1.e(r0)
            if (r6 == 0) goto L4a
            r4.a(r0)
            goto L92
        L4a:
            long r6 = r1.f6070f
            r4.f6073b = r6
            r0 = 134217728(0x8000000, float:3.85186E-34)
            boolean r6 = r1.e(r0)
            if (r6 == 0) goto L59
            r4.a(r0)
        L59:
            long r6 = r1.f6070f
            java.lang.Object r8 = r13.f6076b
            monitor-enter(r8)
            long r9 = r13.f6086m     // Catch: java.lang.Throwable -> Lbd
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 == 0) goto L70
            int r0 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r0 < 0) goto L6e
            goto L70
        L6e:
            r0 = r2
            goto L71
        L70:
            r0 = r3
        L71:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lbd
            if (r0 != 0) goto L76
            r4.f6074c = r3
        L76:
            H3.e r0 = r13.f(r1, r4, r5)     // Catch: java.lang.OutOfMemoryError -> L7b java.lang.RuntimeException -> L81
            goto L86
        L7b:
            r0 = move-exception
            H3.e r0 = r13.e(r0)
            goto L86
        L81:
            r0 = move-exception
            H3.e r0 = r13.e(r0)
        L86:
            if (r0 == 0) goto L92
            java.lang.Object r5 = r13.f6076b
            monitor-enter(r5)
            r13.f6084j = r0     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8f
            return r2
        L8f:
            r13 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8f
            throw r13
        L92:
            java.lang.Object r0 = r13.f6076b
            monitor-enter(r0)
            boolean r2 = r13.f6085k     // Catch: java.lang.Throwable -> L9d
            if (r2 == 0) goto L9f
            r4.n()     // Catch: java.lang.Throwable -> L9d
            goto Lac
        L9d:
            r13 = move-exception
            goto Lbb
        L9f:
            boolean r2 = r4.f6074c     // Catch: java.lang.Throwable -> L9d
            if (r2 == 0) goto La7
            r4.n()     // Catch: java.lang.Throwable -> L9d
            goto Lac
        La7:
            java.util.ArrayDeque<O extends H3.g> r2 = r13.f6078d     // Catch: java.lang.Throwable -> L9d
            r2.addLast(r4)     // Catch: java.lang.Throwable -> L9d
        Lac:
            r1.g()     // Catch: java.lang.Throwable -> L9d
            int r2 = r13.f6081g     // Catch: java.lang.Throwable -> L9d
            int r4 = r2 + 1
            r13.f6081g = r4     // Catch: java.lang.Throwable -> L9d
            I extends H3.f[] r13 = r13.f6079e     // Catch: java.lang.Throwable -> L9d
            r13[r2] = r1     // Catch: java.lang.Throwable -> L9d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9d
            return r3
        Lbb:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9d
            throw r13
        Lbd:
            r13 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lbd
            throw r13
        Lc0:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            throw r13
    }

    public final O h() throws H3.e {
            r2 = this;
            java.lang.Object r0 = r2.f6076b
            monitor-enter(r0)
            E extends H3.e r1 = r2.f6084j     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L1e
            java.util.ArrayDeque<O extends H3.g> r1 = r2.f6078d     // Catch: java.lang.Throwable -> L12
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L14
            r2 = 0
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return r2
        L12:
            r2 = move-exception
            goto L1f
        L14:
            java.util.ArrayDeque<O extends H3.g> r2 = r2.f6078d     // Catch: java.lang.Throwable -> L12
            java.lang.Object r2 = r2.removeFirst()     // Catch: java.lang.Throwable -> L12
            H3.g r2 = (H3.g) r2     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return r2
        L1e:
            throw r1     // Catch: java.lang.Throwable -> L12
        L1f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r2
    }

    public final void i(I r3) throws H3.e {
            r2 = this;
            java.lang.Object r0 = r2.f6076b
            monitor-enter(r0)
            E extends H3.e r1 = r2.f6084j     // Catch: java.lang.Throwable -> L2c
            if (r1 != 0) goto L2e
            I extends H3.f r1 = r2.f6083i     // Catch: java.lang.Throwable -> L2c
            if (r3 != r1) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            F3.m.n(r1)     // Catch: java.lang.Throwable -> L2c
            java.util.ArrayDeque<I extends H3.f> r1 = r2.f6077c     // Catch: java.lang.Throwable -> L2c
            r1.addLast(r3)     // Catch: java.lang.Throwable -> L2c
            java.util.ArrayDeque<I extends H3.f> r3 = r2.f6077c     // Catch: java.lang.Throwable -> L2c
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L2c
            if (r3 != 0) goto L27
            int r3 = r2.f6082h     // Catch: java.lang.Throwable -> L2c
            if (r3 <= 0) goto L27
            java.lang.Object r3 = r2.f6076b     // Catch: java.lang.Throwable -> L2c
            r3.notify()     // Catch: java.lang.Throwable -> L2c
        L27:
            r3 = 0
            r2.f6083i = r3     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            return
        L2c:
            r2 = move-exception
            goto L2f
        L2e:
            throw r1     // Catch: java.lang.Throwable -> L2c
        L2f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            throw r2
    }

    public final void j(O r4) {
            r3 = this;
            java.lang.Object r0 = r3.f6076b
            monitor-enter(r0)
            r4.g()     // Catch: java.lang.Throwable -> L23
            int r1 = r3.f6082h     // Catch: java.lang.Throwable -> L23
            int r2 = r1 + 1
            r3.f6082h = r2     // Catch: java.lang.Throwable -> L23
            O extends H3.g[] r2 = r3.f6080f     // Catch: java.lang.Throwable -> L23
            r2[r1] = r4     // Catch: java.lang.Throwable -> L23
            java.util.ArrayDeque<I extends H3.f> r4 = r3.f6077c     // Catch: java.lang.Throwable -> L23
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L23
            if (r4 != 0) goto L21
            int r4 = r3.f6082h     // Catch: java.lang.Throwable -> L23
            if (r4 <= 0) goto L21
            java.lang.Object r3 = r3.f6076b     // Catch: java.lang.Throwable -> L23
            r3.notify()     // Catch: java.lang.Throwable -> L23
        L21:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            return
        L23:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            throw r3
    }

    @Override // H3.d
    public final void release() {
            r2 = this;
            java.lang.Object r0 = r2.f6076b
            monitor-enter(r0)
            r1 = 1
            r2.l = r1     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r1 = r2.f6076b     // Catch: java.lang.Throwable -> L1a
            r1.notify()     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            H3.h$a r2 = r2.f6075a     // Catch: java.lang.InterruptedException -> L12
            r2.join()     // Catch: java.lang.InterruptedException -> L12
            return
        L12:
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r2.interrupt()
            return
        L1a:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r2
    }
}
