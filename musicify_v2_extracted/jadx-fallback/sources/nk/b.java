package nk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<jk.k> f66153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f66154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f66155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f66156d;

    public b(java.util.List<jk.k> r2) {
            r1 = this;
            java.lang.String r0 = "connectionSpecs"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f66153a = r2
            return
    }

    public final jk.k a(javax.net.ssl.SSLSocket r14) throws java.io.IOException {
            r13 = this;
            r0 = 1
            int r1 = r13.f66154b
            java.util.List<jk.k> r2 = r13.f66153a
            int r3 = r2.size()
        L9:
            if (r1 >= r3) goto L1d
            java.lang.Object r4 = r2.get(r1)
            jk.k r4 = (jk.k) r4
            boolean r5 = r4.b(r14)
            if (r5 == 0) goto L1b
            int r1 = r1 + r0
            r13.f66154b = r1
            goto L1e
        L1b:
            int r1 = r1 + r0
            goto L9
        L1d:
            r4 = 0
        L1e:
            if (r4 == 0) goto Lf6
            int r1 = r13.f66154b
            int r3 = r2.size()
        L26:
            r5 = 0
            if (r1 >= r3) goto L39
            java.lang.Object r6 = r2.get(r1)
            jk.k r6 = (jk.k) r6
            boolean r6 = r6.b(r14)
            if (r6 == 0) goto L37
            r1 = r0
            goto L3a
        L37:
            int r1 = r1 + r0
            goto L26
        L39:
            r1 = r5
        L3a:
            r13.f66155c = r1
            boolean r13 = r13.f66156d
            java.lang.String[] r1 = r4.f61406c
            if (r1 == 0) goto L52
            java.lang.String[] r2 = r14.getEnabledCipherSuites()
            java.lang.String r3 = "sslSocket.enabledCipherSuites"
            kotlin.jvm.internal.l.f(r2, r3)
            jk.i$a r3 = jk.i.f61384c
            java.lang.String[] r2 = kk.b.p(r2, r1, r3)
            goto L56
        L52:
            java.lang.String[] r2 = r14.getEnabledCipherSuites()
        L56:
            java.lang.String[] r3 = r4.f61407d
            if (r3 == 0) goto L6a
            java.lang.String[] r6 = r14.getEnabledProtocols()
            java.lang.String r7 = "sslSocket.enabledProtocols"
            kotlin.jvm.internal.l.f(r6, r7)
            di.b r7 = p086di.b.f56889a
            java.lang.String[] r6 = kk.b.p(r6, r3, r7)
            goto L6e
        L6a:
            java.lang.String[] r6 = r14.getEnabledProtocols()
        L6e:
            java.lang.String[] r7 = r14.getSupportedCipherSuites()
            java.lang.String r8 = "supportedCipherSuites"
            kotlin.jvm.internal.l.f(r7, r8)
            jk.i$a r8 = jk.i.f61384c
            byte[] r9 = kk.b.f62957a
            int r9 = r7.length
        L7c:
            r10 = -1
            if (r5 >= r9) goto L8c
            r11 = r7[r5]
            java.lang.String r12 = "TLS_FALLBACK_SCSV"
            int r11 = r8.compare(r11, r12)
            if (r11 != 0) goto L8a
            goto L8d
        L8a:
            int r5 = r5 + r0
            goto L7c
        L8c:
            r5 = r10
        L8d:
            java.lang.String r8 = "cipherSuitesIntersection"
            if (r13 == 0) goto Lae
            if (r5 == r10) goto Lae
            kotlin.jvm.internal.l.f(r2, r8)
            r13 = r7[r5]
            java.lang.String r5 = "supportedCipherSuites[indexOfFallbackScsv]"
            kotlin.jvm.internal.l.f(r13, r5)
            int r5 = r2.length
            int r5 = r5 + r0
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r5)
            java.lang.String r5 = "copyOf(this, newSize)"
            kotlin.jvm.internal.l.f(r2, r5)
            java.lang.String[] r2 = (java.lang.String[]) r2
            int r5 = r2.length
            int r5 = r5 - r0
            r2[r5] = r13
        Lae:
            jk.k$a r13 = new jk.k$a
            r13.<init>()
            boolean r0 = r4.f61404a
            r13.f61408a = r0
            r13.f61409b = r1
            r13.f61410c = r3
            boolean r0 = r4.f61405b
            r13.f61411d = r0
            kotlin.jvm.internal.l.f(r2, r8)
            int r0 = r2.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r2, r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r13.b(r0)
            java.lang.String r0 = "tlsVersionsIntersection"
            kotlin.jvm.internal.l.f(r6, r0)
            int r0 = r6.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r6, r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r13.d(r0)
            jk.k r13 = r13.a()
            java.util.List r0 = r13.c()
            if (r0 == 0) goto Lea
            java.lang.String[] r0 = r13.f61407d
            r14.setEnabledProtocols(r0)
        Lea:
            java.util.List r0 = r13.a()
            if (r0 == 0) goto Lf5
            java.lang.String[] r13 = r13.f61406c
            r14.setEnabledCipherSuites(r13)
        Lf5:
            return r4
        Lf6:
            java.net.UnknownServiceException r0 = new java.net.UnknownServiceException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to find acceptable protocols. isFallback="
            r1.<init>(r3)
            boolean r13 = r13.f66156d
            r1.append(r13)
            java.lang.String r13 = ", modes="
            r1.append(r13)
            r1.append(r2)
            java.lang.String r13 = ", supported protocols="
            r1.append(r13)
            java.lang.String[] r13 = r14.getEnabledProtocols()
            kotlin.jvm.internal.l.d(r13)
            java.lang.String r13 = java.util.Arrays.toString(r13)
            java.lang.String r14 = "toString(this)"
            kotlin.jvm.internal.l.f(r13, r14)
            r1.append(r13)
            java.lang.String r13 = r1.toString()
            r0.<init>(r13)
            throw r0
    }
}
