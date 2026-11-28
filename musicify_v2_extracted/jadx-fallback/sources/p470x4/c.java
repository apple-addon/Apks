package p470x4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements p450w4.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayDeque<x4.c.a> f82980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayDeque<p450w4.m> f82981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayDeque<x4.c.a> f82982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x4.c.a f82983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f82984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f82985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f82986g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p450w4.l implements java.lang.Comparable<x4.c.a> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f82987k;

        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // java.lang.Comparable
        public final int compareTo(x4.c.a r6) {
                r5 = this;
                x4.c$a r6 = (x4.c.a) r6
                r0 = 4
                boolean r1 = r5.e(r0)
                boolean r2 = r6.e(r0)
                if (r1 == r2) goto L14
                boolean r5 = r5.e(r0)
                if (r5 == 0) goto L30
                goto L2e
            L14:
                long r0 = r5.f6070f
                long r2 = r6.f6070f
                long r0 = r0 - r2
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 != 0) goto L2a
                long r0 = r5.f82987k
                long r5 = r6.f82987k
                long r0 = r0 - r5
                int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r5 != 0) goto L2a
                r5 = 0
                return r5
            L2a:
                int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r5 <= 0) goto L30
            L2e:
                r5 = 1
                return r5
            L30:
                r5 = -1
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p450w4.m {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public G8.e f82988f;

        @Override // H3.g
        public final void n() {
                r1 = this;
                G8.e r0 = r1.f82988f
                r0.getClass()
                java.lang.Object r0 = r0.f5092b
                x4.c r0 = (p470x4.c) r0
                r0.getClass()
                r1.g()
                java.util.ArrayDeque<w4.m> r0 = r0.f82981b
                r0.add(r1)
                return
        }
    }

    public c() {
            r5 = this;
            r5.<init>()
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r5.f82980a = r0
            r0 = 0
            r1 = r0
        Lc:
            r2 = 10
            if (r1 >= r2) goto L1d
            java.util.ArrayDeque<x4.c$a> r2 = r5.f82980a
            x4.c$a r3 = new x4.c$a
            r3.<init>()
            r2.add(r3)
            int r1 = r1 + 1
            goto Lc
        L1d:
            java.util.ArrayDeque r1 = new java.util.ArrayDeque
            r1.<init>()
            r5.f82981b = r1
        L24:
            r1 = 2
            if (r0 >= r1) goto L3c
            java.util.ArrayDeque<w4.m> r1 = r5.f82981b
            x4.c$b r2 = new x4.c$b
            G8.e r3 = new G8.e
            r4 = 5
            r3.<init>(r5, r4)
            r2.<init>()
            r2.f82988f = r3
            r1.add(r2)
            int r0 = r0 + 1
            goto L24
        L3c:
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r5.f82982c = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f82986g = r0
            return
    }

    @Override // H3.d
    public final void a(long r1) {
            r0 = this;
            r0.f82986g = r1
            return
    }

    @Override // H3.d
    public final void b(p450w4.l r7) throws H3.e {
            r6 = this;
            x4.c$a r0 = r6.f82983d
            if (r7 != r0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            F3.m.n(r0)
            x4.c$a r7 = (x4.c.a) r7
            r0 = 4
            boolean r0 = r7.e(r0)
            if (r0 != 0) goto L33
            long r0 = r7.f6070f
            r2 = -9223372036854775808
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L33
            long r2 = r6.f82986g
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L33
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L33
            r7.g()
            java.util.ArrayDeque<x4.c$a> r0 = r6.f82980a
            r0.add(r7)
            goto L41
        L33:
            long r0 = r6.f82985f
            r2 = 1
            long r2 = r2 + r0
            r6.f82985f = r2
            r7.f82987k = r0
            java.util.ArrayDeque<x4.c$a> r0 = r6.f82982c
            r0.add(r7)
        L41:
            r7 = 0
            r6.f82983d = r7
            return
    }

    public abstract Dg.i c();

    public abstract void d(x4.c.a r1);

    @Override // H3.d
    public final p450w4.l dequeueInputBuffer() throws H3.e {
            r2 = this;
            x4.c$a r0 = r2.f82983d
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            F3.m.y(r0)
            java.util.ArrayDeque<x4.c$a> r0 = r2.f82980a
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L14
            r2 = 0
            return r2
        L14:
            java.lang.Object r0 = r0.pollFirst()
            x4.c$a r0 = (x4.c.a) r0
            r2.f82983d = r0
            return r0
    }

    @Override // H3.d
    public /* bridge */ /* synthetic */ p450w4.m dequeueOutputBuffer() throws H3.e {
            r0 = this;
            w4.m r0 = r0.e()
            return r0
    }

    public p450w4.m e() throws p450w4.j {
            r6 = this;
            java.util.ArrayDeque<w4.m> r0 = r6.f82981b
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L9
            goto L69
        L9:
            java.util.ArrayDeque<x4.c$a> r1 = r6.f82982c
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L69
            java.lang.Object r2 = r1.peek()
            x4.c$a r2 = (x4.c.a) r2
            int r3 = C3.d0.f1720a
            long r2 = r2.f6070f
            long r4 = r6.f82984e
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L69
            java.lang.Object r1 = r1.poll()
            x4.c$a r1 = (x4.c.a) r1
            r2 = 4
            boolean r3 = r1.e(r2)
            java.util.ArrayDeque<x4.c$a> r4 = r6.f82980a
            if (r3 == 0) goto L40
            java.lang.Object r6 = r0.pollFirst()
            w4.m r6 = (p450w4.m) r6
            r6.a(r2)
            r1.g()
            r4.add(r1)
            return r6
        L40:
            r6.d(r1)
            boolean r2 = r6.f()
            if (r2 == 0) goto L62
            Dg.i r6 = r6.c()
            java.lang.Object r0 = r0.pollFirst()
            w4.m r0 = (p450w4.m) r0
            long r2 = r1.f6070f
            r0.f6073b = r2
            r0.f80231d = r6
            r0.f80232e = r2
            r1.g()
            r4.add(r1)
            return r0
        L62:
            r1.g()
            r4.add(r1)
            goto L9
        L69:
            r6 = 0
            return r6
    }

    public abstract boolean f();

    @Override // H3.d
    public void flush() {
            r3 = this;
            r0 = 0
            r3.f82985f = r0
            r3.f82984e = r0
        L6:
            java.util.ArrayDeque<x4.c$a> r0 = r3.f82982c
            boolean r1 = r0.isEmpty()
            java.util.ArrayDeque<x4.c$a> r2 = r3.f82980a
            if (r1 != 0) goto L1f
            java.lang.Object r0 = r0.poll()
            x4.c$a r0 = (x4.c.a) r0
            int r1 = C3.d0.f1720a
            r0.g()
            r2.add(r0)
            goto L6
        L1f:
            x4.c$a r0 = r3.f82983d
            if (r0 == 0) goto L2c
            r0.g()
            r2.add(r0)
            r0 = 0
            r3.f82983d = r0
        L2c:
            return
    }

    @Override // H3.d
    public void release() {
            r0 = this;
            return
    }

    @Override // p450w4.i
    public final void setPositionUs(long r1) {
            r0 = this;
            r0.f82984e = r1
            return
    }
}
