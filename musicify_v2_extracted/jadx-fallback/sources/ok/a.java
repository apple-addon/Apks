package ok;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements jk.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.m f67430a;

    public a(jk.m r2) {
            r1 = this;
            java.lang.String r0 = "cookieJar"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f67430a = r2
            return
    }

    @Override // jk.v
    public final jk.D a(ok.f r18) throws java.io.IOException {
            r17 = this;
            r0 = r18
            jk.A r1 = r0.f67438e
            jk.A$a r2 = r1.b()
            r3 = -1
            java.lang.String r5 = "Content-Type"
            java.lang.String r6 = "Content-Length"
            jk.C r7 = r1.f61281d
            if (r7 == 0) goto L3e
            jk.w r8 = r7.b()
            if (r8 == 0) goto L1d
            java.lang.String r8 = r8.f61472a
            r2.d(r5, r8)
        L1d:
            long r7 = r7.a()
            int r9 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            java.lang.String r10 = "Transfer-Encoding"
            if (r9 == 0) goto L34
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r2.d(r6, r7)
            jk.t$a r7 = r2.f61286c
            r7.g(r10)
            goto L3e
        L34:
            java.lang.String r7 = "chunked"
            r2.d(r10, r7)
            jk.t$a r7 = r2.f61286c
            r7.g(r6)
        L3e:
            jk.t r7 = r1.f61280c
            java.lang.String r8 = "Host"
            java.lang.String r9 = r7.d(r8)
            r10 = 0
            jk.u r11 = r1.f61278a
            if (r9 != 0) goto L52
            java.lang.String r9 = kk.b.w(r11, r10)
            r2.d(r8, r9)
        L52:
            java.lang.String r8 = "Connection"
            java.lang.String r9 = r7.d(r8)
            if (r9 != 0) goto L5f
            java.lang.String r9 = "Keep-Alive"
            r2.d(r8, r9)
        L5f:
            java.lang.String r8 = "Accept-Encoding"
            java.lang.String r9 = r7.d(r8)
            java.lang.String r12 = "gzip"
            if (r9 != 0) goto L78
            java.lang.String r9 = "Range"
            java.lang.String r9 = r7.d(r9)
            if (r9 != 0) goto L78
            r2.d(r8, r12)
            r8 = 1
        L75:
            r9 = r17
            goto L7a
        L78:
            r8 = r10
            goto L75
        L7a:
            jk.m r9 = r9.f67430a
            java.util.List r13 = r9.b(r11)
            r14 = r13
            java.util.Collection r14 = (java.util.Collection) r14
            boolean r14 = r14.isEmpty()
            if (r14 != 0) goto Ld0
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
        L94:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto Lc2
            java.lang.Object r15 = r13.next()
            int r16 = r10 + 1
            if (r10 < 0) goto Lbd
            jk.l r15 = (jk.l) r15
            if (r10 <= 0) goto Lab
            java.lang.String r10 = "; "
            r14.append(r10)
        Lab:
            java.lang.String r10 = r15.f61415a
            r14.append(r10)
            r10 = 61
            r14.append(r10)
            java.lang.String r10 = r15.f61416b
            r14.append(r10)
            r10 = r16
            goto L94
        Lbd:
            p042bi.o.z()
            r0 = 0
            throw r0
        Lc2:
            java.lang.String r10 = r14.toString()
            java.lang.String r13 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.l.f(r10, r13)
            java.lang.String r13 = "Cookie"
            r2.d(r13, r10)
        Ld0:
            java.lang.String r10 = "User-Agent"
            java.lang.String r7 = r7.d(r10)
            if (r7 != 0) goto Ldd
            java.lang.String r7 = "okhttp/4.12.0"
            r2.d(r10, r7)
        Ldd:
            jk.A r2 = r2.b()
            jk.D r0 = r0.b(r2)
            jk.t r2 = r0.f61298f
            ok.e.b(r9, r11, r2)
            jk.D$a r7 = r0.h()
            r7.f61305a = r1
            if (r8 == 0) goto L131
            java.lang.String r1 = "Content-Encoding"
            java.lang.String r8 = jk.D.b(r1, r0)
            boolean r8 = r12.equalsIgnoreCase(r8)
            if (r8 == 0) goto L131
            boolean r8 = ok.e.a(r0)
            if (r8 == 0) goto L131
            jk.F r8 = r0.f61299g
            if (r8 == 0) goto L131
            wk.p r9 = new wk.p
            wk.h r8 = r8.h()
            r9.<init>(r8)
            jk.t$a r2 = r2.f()
            r2.g(r1)
            r2.g(r6)
            jk.t r1 = r2.e()
            r7.c(r1)
            java.lang.String r0 = jk.D.b(r5, r0)
            ok.g r1 = new ok.g
            wk.C r2 = wk.v.b(r9)
            r1.<init>(r0, r3, r2)
            r7.f61311g = r1
        L131:
            jk.D r0 = r7.a()
            return r0
    }
}
