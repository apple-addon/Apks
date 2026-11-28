package p321pb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f68326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f68327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f68328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f68329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f68330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f68331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f68332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f68333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f68334i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f68335j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f68336k;
    public final long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f68337m;

    public a(java.lang.String r2, java.lang.String r3, boolean r4, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19, long r21, long r23) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "method"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f68326a = r2
            r1.f68327b = r3
            r1.f68328c = r4
            r1.f68329d = r5
            r1.f68330e = r7
            r1.f68331f = r9
            r1.f68332g = r11
            r1.f68333h = r13
            r2 = r15
            r1.f68334i = r2
            r2 = r17
            r1.f68335j = r2
            r2 = r19
            r1.f68336k = r2
            r2 = r21
            r1.l = r2
            r2 = r23
            r1.f68337m = r2
            return
    }

    public static long a(long r3, long r5) {
            r0 = 0
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 < 0) goto Lc
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto Lc
            long r3 = r3 - r5
            return r3
        Lc:
            r3 = -1
            return r3
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L4
            goto L86
        L4:
            boolean r0 = r5 instanceof p321pb.a
            if (r0 != 0) goto La
            goto L84
        La:
            pb.a r5 = (p321pb.a) r5
            java.lang.String r0 = r5.f68326a
            java.lang.String r1 = r4.f68326a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L18
            goto L84
        L18:
            java.lang.String r0 = r4.f68327b
            java.lang.String r1 = r5.f68327b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L24
            goto L84
        L24:
            boolean r0 = r4.f68328c
            boolean r1 = r5.f68328c
            if (r0 == r1) goto L2b
            goto L84
        L2b:
            long r0 = r4.f68329d
            long r2 = r5.f68329d
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L34
            goto L84
        L34:
            long r0 = r4.f68330e
            long r2 = r5.f68330e
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L3d
            goto L84
        L3d:
            long r0 = r4.f68331f
            long r2 = r5.f68331f
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L46
            goto L84
        L46:
            long r0 = r4.f68332g
            long r2 = r5.f68332g
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L4f
            goto L84
        L4f:
            long r0 = r4.f68333h
            long r2 = r5.f68333h
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L58
            goto L84
        L58:
            long r0 = r4.f68334i
            long r2 = r5.f68334i
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L61
            goto L84
        L61:
            long r0 = r4.f68335j
            long r2 = r5.f68335j
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L6a
            goto L84
        L6a:
            long r0 = r4.f68336k
            long r2 = r5.f68336k
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L73
            goto L84
        L73:
            long r0 = r4.l
            long r2 = r5.l
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L7c
            goto L84
        L7c:
            long r0 = r4.f68337m
            long r4 = r5.f68337m
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 == 0) goto L86
        L84:
            r4 = 0
            return r4
        L86:
            r4 = 1
            return r4
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f68326a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.f68327b
            int r0 = J3.C.a(r0, r1, r2)
            boolean r2 = r4.f68328c
            int r0 = F9.j.b(r0, r1, r2)
            long r2 = r4.f68329d
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f68330e
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f68331f
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f68332g
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f68333h
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f68334i
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f68335j
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f68336k
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.l
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f68337m
            int r4 = F9.h.b(r0, r1, r2)
            return r4
    }

    public final java.lang.String toString() {
            r14 = this;
            long r0 = r14.f68331f
            long r2 = r14.f68330e
            long r0 = a(r0, r2)
            long r2 = r14.f68333h
            long r4 = r14.f68332g
            long r2 = a(r2, r4)
            long r4 = r14.f68335j
            long r6 = r14.f68334i
            long r4 = a(r4, r6)
            long r6 = r14.l
            long r8 = r14.f68336k
            long r8 = a(r6, r8)
            long r10 = r14.f68337m
            long r6 = a(r10, r6)
            long r12 = r14.f68329d
            long r10 = a(r10, r12)
            java.lang.String r14 = " dnsTimeMs: "
            java.lang.String r12 = ", connectTimeMs: "
            java.lang.StringBuilder r14 = H.C1151a.g(r0, r14, r12)
            r14.append(r2)
            java.lang.String r0 = ", sslNegotiationTime: "
            java.lang.String r1 = ", requestTimeMs: "
            J3.B.c(r14, r0, r4, r1)
            r14.append(r8)
            java.lang.String r0 = ", totalTimeMs: "
            java.lang.String r1 = ", serviceTimingApp: "
            J3.B.c(r14, r0, r6, r1)
            r14.append(r10)
            java.lang.String r14 = r14.toString()
            return r14
    }
}
