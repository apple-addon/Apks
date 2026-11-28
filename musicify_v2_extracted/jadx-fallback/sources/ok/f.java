package ok;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements jk.v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nk.e f67434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f67435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f67436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nk.c f67437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final jk.A f67438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f67439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f67440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f67441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f67442i;

    public f(nk.e r2, java.util.ArrayList r3, int r4, nk.c r5, jk.A r6, int r7, int r8, int r9) {
            r1 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f67434a = r2
            r1.f67435b = r3
            r1.f67436c = r4
            r1.f67437d = r5
            r1.f67438e = r6
            r1.f67439f = r7
            r1.f67440g = r8
            r1.f67441h = r9
            return
    }

    public static ok.f e(ok.f r9, int r10, nk.c r11, jk.A r12, int r13, int r14, int r15, int r16) {
            r0 = r16 & 1
            if (r0 == 0) goto L6
            int r10 = r9.f67436c
        L6:
            r3 = r10
            r10 = r16 & 2
            if (r10 == 0) goto Ld
            nk.c r11 = r9.f67437d
        Ld:
            r4 = r11
            r10 = r16 & 4
            if (r10 == 0) goto L14
            jk.A r12 = r9.f67438e
        L14:
            r5 = r12
            r10 = r16 & 8
            if (r10 == 0) goto L1b
            int r13 = r9.f67439f
        L1b:
            r6 = r13
            r10 = r16 & 16
            if (r10 == 0) goto L22
            int r14 = r9.f67440g
        L22:
            r7 = r14
            r10 = r16 & 32
            if (r10 == 0) goto L2b
            int r10 = r9.f67441h
            r8 = r10
            goto L2c
        L2b:
            r8 = r15
        L2c:
            r9.getClass()
            java.lang.String r10 = "request"
            kotlin.jvm.internal.l.g(r5, r10)
            ok.f r0 = new ok.f
            java.util.ArrayList r2 = r9.f67435b
            nk.e r1 = r9.f67434a
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    @Override // jk.v.a
    public final ok.f a(int r13) {
            r12 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.lang.String r1 = "unit"
            kotlin.jvm.internal.l.g(r0, r1)
            nk.c r1 = r12.f67437d
            if (r1 != 0) goto L1f
            java.lang.String r1 = "readTimeout"
            long r2 = (long) r13
            int r9 = kk.b.b(r1, r2, r0)
            r8 = 0
            r10 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r11 = 47
            r4 = r12
            ok.f r12 = e(r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
        L1f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Timeouts can't be adjusted in a network interceptor"
            r12.<init>(r13)
            throw r12
    }

    @Override // jk.v.a
    public final jk.D b(jk.A r15) throws java.io.IOException {
            r14 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r15, r0)
            java.util.ArrayList r0 = r14.f67435b
            int r1 = r0.size()
            int r2 = r14.f67436c
            if (r2 >= r1) goto Le3
            int r1 = r14.f67442i
            r3 = 1
            int r1 = r1 + r3
            r14.f67442i = r1
            java.lang.String r1 = " must call proceed() exactly once"
            nk.c r4 = r14.f67437d
            java.lang.String r5 = "network interceptor "
            if (r4 == 0) goto L6a
            jk.u r6 = r15.f61278a
            nk.d r7 = r4.f66159c
            boolean r6 = r7.b(r6)
            if (r6 == 0) goto L4a
            int r6 = r14.f67442i
            if (r6 != r3) goto L2c
            goto L6a
        L2c:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r5)
            int r2 = r2 - r3
            java.lang.Object r15 = r0.get(r2)
            r14.append(r15)
            r14.append(r1)
            java.lang.String r14 = r14.toString()
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r14 = r14.toString()
            r15.<init>(r14)
            throw r15
        L4a:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r5)
            int r2 = r2 - r3
            java.lang.Object r15 = r0.get(r2)
            r14.append(r15)
            java.lang.String r15 = " must retain the same host and port"
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r14 = r14.toString()
            r15.<init>(r14)
            throw r15
        L6a:
            int r7 = r2 + 1
            r11 = 0
            r12 = 0
            r8 = 0
            r10 = 0
            r13 = 58
            r6 = r14
            r9 = r15
            ok.f r14 = e(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r15 = r0.get(r2)
            jk.v r15 = (jk.v) r15
            jk.D r2 = r15.a(r14)
            java.lang.String r6 = "interceptor "
            if (r2 == 0) goto Lcc
            if (r4 == 0) goto Lac
            int r0 = r0.size()
            if (r7 >= r0) goto Lac
            int r14 = r14.f67442i
            if (r14 != r3) goto L93
            goto Lac
        L93:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r5)
            r14.append(r15)
            r14.append(r1)
            java.lang.String r14 = r14.toString()
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r14 = r14.toString()
            r15.<init>(r14)
            throw r15
        Lac:
            jk.F r14 = r2.f61299g
            if (r14 == 0) goto Lb1
            return r2
        Lb1:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r6)
            r14.append(r15)
            java.lang.String r15 = " returned a response with no body"
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r14 = r14.toString()
            r15.<init>(r14)
            throw r15
        Lcc:
            java.lang.NullPointerException r14 = new java.lang.NullPointerException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            r0.append(r15)
            java.lang.String r15 = " returned null"
            r0.append(r15)
            java.lang.String r15 = r0.toString()
            r14.<init>(r15)
            throw r14
        Le3:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "Check failed."
            r14.<init>(r15)
            throw r14
    }

    @Override // jk.v.a
    public final ok.f c(int r13) {
            r12 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.lang.String r1 = "unit"
            kotlin.jvm.internal.l.g(r0, r1)
            nk.c r1 = r12.f67437d
            if (r1 != 0) goto L1f
            java.lang.String r1 = "writeTimeout"
            long r2 = (long) r13
            int r10 = kk.b.b(r1, r2, r0)
            r8 = 0
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r11 = 31
            r4 = r12
            ok.f r12 = e(r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
        L1f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Timeouts can't be adjusted in a network interceptor"
            r12.<init>(r13)
            throw r12
    }

    @Override // jk.v.a
    public final ok.f d(int r13) {
            r12 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.lang.String r1 = "unit"
            kotlin.jvm.internal.l.g(r0, r1)
            nk.c r1 = r12.f67437d
            if (r1 != 0) goto L1f
            java.lang.String r1 = "connectTimeout"
            long r2 = (long) r13
            int r8 = kk.b.b(r1, r2, r0)
            r9 = 0
            r10 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r11 = 55
            r4 = r12
            ok.f r12 = e(r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
        L1f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Timeouts can't be adjusted in a network interceptor"
            r12.<init>(r13)
            throw r12
    }
}
