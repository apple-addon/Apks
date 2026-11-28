package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D implements java.io.Closeable {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public jk.C5165d f61292H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.A f61293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.z f61294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f61295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final jk.s f61297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final jk.t f61298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final jk.F f61299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final jk.D f61300h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final jk.D f61301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final jk.D f61302k;
    public final long l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f61303x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final nk.c f61304y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public jk.A f61305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public jk.z f61306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.String f61308d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public jk.s f61309e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public jk.t.a f61310f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public jk.F f61311g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public jk.D f61312h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public jk.D f61313i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public jk.D f61314j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f61315k;
        public long l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public nk.c f61316m;

        public a() {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f61307c = r0
                jk.t$a r0 = new jk.t$a
                r0.<init>()
                r1.f61310f = r0
                return
        }

        public static void b(java.lang.String r1, jk.D r2) {
                if (r2 == 0) goto L53
                jk.F r0 = r2.f61299g
                if (r0 != 0) goto L43
                jk.D r0 = r2.f61300h
                if (r0 != 0) goto L33
                jk.D r0 = r2.f61301j
                if (r0 != 0) goto L23
                jk.D r2 = r2.f61302k
                if (r2 != 0) goto L13
                goto L53
            L13:
                java.lang.String r2 = ".priorResponse != null"
                java.lang.String r1 = r1.concat(r2)
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
            L23:
                java.lang.String r2 = ".cacheResponse != null"
                java.lang.String r1 = r1.concat(r2)
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
            L33:
                java.lang.String r2 = ".networkResponse != null"
                java.lang.String r1 = r1.concat(r2)
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
            L43:
                java.lang.String r2 = ".body != null"
                java.lang.String r1 = r1.concat(r2)
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
            L53:
                return
        }

        public final jk.D a() {
                r16 = this;
                r0 = r16
                int r4 = r0.f61307c
                if (r4 < 0) goto L46
                jk.A r1 = r0.f61305a
                if (r1 == 0) goto L3e
                jk.z r2 = r0.f61306b
                if (r2 == 0) goto L36
                java.lang.String r3 = r0.f61308d
                if (r3 == 0) goto L2e
                jk.s r5 = r0.f61309e
                jk.t$a r6 = r0.f61310f
                jk.t r6 = r6.e()
                jk.F r7 = r0.f61311g
                jk.D r8 = r0.f61312h
                jk.D r9 = r0.f61313i
                jk.D r10 = r0.f61314j
                long r11 = r0.f61315k
                long r13 = r0.l
                nk.c r15 = r0.f61316m
                jk.D r0 = new jk.D
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r15)
                return r0
            L2e:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "message == null"
                r0.<init>(r1)
                throw r0
            L36:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "protocol == null"
                r0.<init>(r1)
                throw r0
            L3e:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "request == null"
                r0.<init>(r1)
                throw r0
            L46:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "code < 0: "
                r1.<init>(r2)
                int r0 = r0.f61307c
                r1.append(r0)
                java.lang.String r0 = r1.toString()
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
        }

        public final void c(jk.t r2) {
                r1 = this;
                java.lang.String r0 = "headers"
                kotlin.jvm.internal.l.g(r2, r0)
                jk.t$a r2 = r2.f()
                r1.f61310f = r2
                return
        }
    }

    public D(jk.A r2, jk.z r3, java.lang.String r4, int r5, jk.s r6, jk.t r7, jk.F r8, jk.D r9, jk.D r10, jk.D r11, long r12, long r14, nk.c r16) {
            r1 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "protocol"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f61293a = r2
            r1.f61294b = r3
            r1.f61295c = r4
            r1.f61296d = r5
            r1.f61297e = r6
            r1.f61298f = r7
            r1.f61299g = r8
            r1.f61300h = r9
            r1.f61301j = r10
            r1.f61302k = r11
            r1.l = r12
            r1.f61303x = r14
            r2 = r16
            r1.f61304y = r2
            return
    }

    public static java.lang.String b(java.lang.String r0, jk.D r1) {
            r1.getClass()
            jk.t r1 = r1.f61298f
            java.lang.String r0 = r1.d(r0)
            if (r0 != 0) goto Lc
            r0 = 0
        Lc:
            return r0
    }

    public final jk.C5165d a() {
            r1 = this;
            jk.d r0 = r1.f61292H
            if (r0 != 0) goto Le
            jk.d r0 = jk.C5165d.f61359n
            jk.t r0 = r1.f61298f
            jk.d r0 = jk.C5165d.b.a(r0)
            r1.f61292H = r0
        Le:
            return r0
    }

    public final boolean c() {
            r2 = this;
            r0 = 200(0xc8, float:2.8E-43)
            r1 = 0
            int r2 = r2.f61296d
            if (r0 > r2) goto Ld
            r0 = 300(0x12c, float:4.2E-43)
            if (r2 >= r0) goto Ld
            r2 = 1
            return r2
        Ld:
            return r1
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r1 = this;
            jk.F r1 = r1.f61299g
            if (r1 == 0) goto L8
            r1.close()
            return
        L8:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "response is not eligible for a body and must not be closed"
            r1.<init>(r0)
            throw r1
    }

    public final jk.D.a h() {
            r3 = this;
            jk.D$a r0 = new jk.D$a
            r0.<init>()
            jk.A r1 = r3.f61293a
            r0.f61305a = r1
            jk.z r1 = r3.f61294b
            r0.f61306b = r1
            int r1 = r3.f61296d
            r0.f61307c = r1
            java.lang.String r1 = r3.f61295c
            r0.f61308d = r1
            jk.s r1 = r3.f61297e
            r0.f61309e = r1
            jk.t r1 = r3.f61298f
            jk.t$a r1 = r1.f()
            r0.f61310f = r1
            jk.F r1 = r3.f61299g
            r0.f61311g = r1
            jk.D r1 = r3.f61300h
            r0.f61312h = r1
            jk.D r1 = r3.f61301j
            r0.f61313i = r1
            jk.D r1 = r3.f61302k
            r0.f61314j = r1
            long r1 = r3.l
            r0.f61315k = r1
            long r1 = r3.f61303x
            r0.l = r1
            nk.c r3 = r3.f61304y
            r0.f61316m = r3
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Response{protocol="
            r0.<init>(r1)
            jk.z r1 = r2.f61294b
            r0.append(r1)
            java.lang.String r1 = ", code="
            r0.append(r1)
            int r1 = r2.f61296d
            r0.append(r1)
            java.lang.String r1 = ", message="
            r0.append(r1)
            java.lang.String r1 = r2.f61295c
            r0.append(r1)
            java.lang.String r1 = ", url="
            r0.append(r1)
            jk.A r2 = r2.f61293a
            jk.u r2 = r2.f61278a
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
