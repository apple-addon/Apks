package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D0 extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38715b;

    public /* synthetic */ D0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f38714a = r2
            r0.f38715b = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r32 = this;
            r0 = r32
            java.lang.Object r1 = r0.f38715b
            int r0 = r0.f38714a
            switch(r0) {
                case 0: goto L2c0;
                default: goto L9;
            }
        L9:
            xk.f r1 = (xk.f) r1
            java.lang.ClassLoader r0 = r1.f84152b
            java.lang.String r2 = ""
            java.util.Enumeration r2 = r0.getResources(r2)
            java.lang.String r3 = "getResources(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.util.ArrayList r2 = java.util.Collections.list(r2)
            java.lang.String r4 = "list(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r2 = r2.iterator()
        L2a:
            boolean r6 = r2.hasNext()
            wk.l r7 = r1.f84153c
            if (r6 == 0) goto L63
            java.lang.Object r6 = r2.next()
            java.net.URL r6 = (java.net.URL) r6
            kotlin.jvm.internal.l.d(r6)
            java.lang.String r9 = r6.getProtocol()
            java.lang.String r10 = "file"
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 != 0) goto L49
            r8 = 0
            goto L5d
        L49:
            java.lang.String r8 = wk.z.f82455b
            java.io.File r8 = new java.io.File
            java.net.URI r6 = r6.toURI()
            r8.<init>(r6)
            wk.z r6 = wk.z.a.b(r8)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r7, r6)
        L5d:
            if (r8 == 0) goto L2a
            r5.add(r8)
            goto L2a
        L63:
            java.lang.String r1 = "META-INF/MANIFEST.MF"
            java.util.Enumeration r0 = r0.getResources(r1)
            kotlin.jvm.internal.l.f(r0, r3)
            java.util.ArrayList r0 = java.util.Collections.list(r0)
            kotlin.jvm.internal.l.f(r0, r4)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L7c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2bb
            java.lang.Object r2 = r0.next()
            java.net.URL r2 = (java.net.URL) r2
            kotlin.jvm.internal.l.d(r2)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.String r3 = "jar:file:"
            r4 = 0
            boolean r3 = Gj.w.E(r2, r3, r4)
            if (r3 != 0) goto La0
        L9d:
            r2 = 0
            goto L26b
        La0:
            r3 = 6
            java.lang.String r6 = "!"
            int r3 = Gj.A.S(r2, r6, r4, r3)
            r4 = -1
            if (r3 != r4) goto Lab
            goto L9d
        Lab:
            java.lang.String r4 = wk.z.f82455b
            java.io.File r4 = new java.io.File
            r6 = 4
            java.lang.String r2 = r2.substring(r6, r3)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.net.URI r2 = java.net.URI.create(r2)
            r4.<init>(r2)
            wk.z r2 = wk.z.a.b(r4)
            java.lang.String r3 = "not a zip: size="
            java.lang.String r4 = "fileSystem"
            kotlin.jvm.internal.l.g(r7, r4)
            xk.g r4 = xk.g.f84155a
            java.lang.String r6 = "predicate"
            kotlin.jvm.internal.l.g(r4, r6)
            wk.j r6 = r7.g(r2)
            long r9 = r6.h()     // Catch: java.lang.Throwable -> L212
            r11 = 22
            long r11 = (long) r11     // Catch: java.lang.Throwable -> L212
            long r9 = r9 - r11
            r11 = 0
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r13 < 0) goto L29f
            r13 = 65536(0x10000, double:3.2379E-319)
            long r13 = r9 - r13
            long r13 = java.lang.Math.max(r13, r11)     // Catch: java.lang.Throwable -> L212
        Led:
            wk.j$a r3 = r6.i(r9)     // Catch: java.lang.Throwable -> L212
            wk.C r3 = wk.v.b(r3)     // Catch: java.lang.Throwable -> L212
            int r15 = r3.j()     // Catch: java.lang.Throwable -> L278
            r8 = 101010256(0x6054b50, float:2.506985E-35)
            if (r15 != r8) goto L280
            short r8 = r3.m()     // Catch: java.lang.Throwable -> L278
            r13 = 65535(0xffff, float:9.1834E-41)
            r8 = r8 & r13
            short r14 = r3.m()     // Catch: java.lang.Throwable -> L278
            r14 = r14 & r13
            short r15 = r3.m()     // Catch: java.lang.Throwable -> L278
            r15 = r15 & r13
            r22 = r11
            long r11 = (long) r15     // Catch: java.lang.Throwable -> L278
            short r15 = r3.m()     // Catch: java.lang.Throwable -> L278
            r15 = r15 & r13
            r16 = r13
            r17 = r14
            long r13 = (long) r15
            int r13 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            java.lang.String r14 = "unsupported zip: spanned"
            if (r13 != 0) goto L27a
            if (r8 != 0) goto L27a
            if (r17 != 0) goto L27a
            r24 = r9
            r8 = 4
            r3.r(r8)     // Catch: java.lang.Throwable -> L278
            int r8 = r3.j()     // Catch: java.lang.Throwable -> L278
            long r8 = (long) r8     // Catch: java.lang.Throwable -> L278
            r17 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r20 = r8 & r17
            short r8 = r3.m()     // Catch: java.lang.Throwable -> L278
            r17 = r8 & r16
            xk.d r16 = new xk.d     // Catch: java.lang.Throwable -> L278
            r18 = r11
            r16.<init>(r17, r18, r20)     // Catch: java.lang.Throwable -> L278
            r8 = r17
            long r9 = (long) r8     // Catch: java.lang.Throwable -> L278
            r3.n(r9)     // Catch: java.lang.Throwable -> L278
            r3.close()     // Catch: java.lang.Throwable -> L212
            r3 = 20
            long r9 = (long) r3     // Catch: java.lang.Throwable -> L212
            long r9 = r24 - r9
            int r3 = (r9 > r22 ? 1 : (r9 == r22 ? 0 : -1))
            if (r3 <= 0) goto L206
            wk.j$a r3 = r6.i(r9)     // Catch: java.lang.Throwable -> L212
            wk.C r3 = wk.v.b(r3)     // Catch: java.lang.Throwable -> L212
            int r9 = r3.j()     // Catch: java.lang.Throwable -> L1f9
            r10 = 117853008(0x7064b50, float:1.0103172E-34)
            if (r9 != r10) goto L201
            int r9 = r3.j()     // Catch: java.lang.Throwable -> L1f9
            long r10 = r3.k()     // Catch: java.lang.Throwable -> L1f9
            int r12 = r3.j()     // Catch: java.lang.Throwable -> L1f9
            r13 = 1
            if (r12 != r13) goto L1fb
            if (r9 != 0) goto L1fb
            wk.j$a r9 = r6.i(r10)     // Catch: java.lang.Throwable -> L1f9
            wk.C r9 = wk.v.b(r9)     // Catch: java.lang.Throwable -> L1f9
            int r10 = r9.j()     // Catch: java.lang.Throwable -> L1c3
            r11 = 101075792(0x6064b50, float:2.525793E-35)
            if (r10 != r11) goto L1cc
            r10 = 12
            r9.r(r10)     // Catch: java.lang.Throwable -> L1c3
            int r10 = r9.j()     // Catch: java.lang.Throwable -> L1c3
            int r11 = r9.j()     // Catch: java.lang.Throwable -> L1c3
            long r28 = r9.k()     // Catch: java.lang.Throwable -> L1c3
            long r12 = r9.k()     // Catch: java.lang.Throwable -> L1c3
            int r12 = (r28 > r12 ? 1 : (r28 == r12 ? 0 : -1))
            if (r12 != 0) goto L1c6
            if (r10 != 0) goto L1c6
            if (r11 != 0) goto L1c6
            r10 = 8
            r9.r(r10)     // Catch: java.lang.Throwable -> L1c3
            long r30 = r9.k()     // Catch: java.lang.Throwable -> L1c3
            xk.d r26 = new xk.d     // Catch: java.lang.Throwable -> L1c3
            r27 = r8
            r26.<init>(r27, r28, r30)     // Catch: java.lang.Throwable -> L1c3
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1c3
            r9.close()     // Catch: java.lang.Throwable -> L1f9
            r16 = r26
            goto L201
        L1c1:
            r1 = r0
            goto L20c
        L1c3:
            r0 = move-exception
            r1 = r0
            goto L1f3
        L1c6:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L1c3
            r0.<init>(r14)     // Catch: java.lang.Throwable -> L1c3
            throw r0     // Catch: java.lang.Throwable -> L1c3
        L1cc:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L1c3
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1c3
            r1.<init>()     // Catch: java.lang.Throwable -> L1c3
            java.lang.String r2 = "bad zip: expected "
            r1.append(r2)     // Catch: java.lang.Throwable -> L1c3
            java.lang.String r2 = xk.l.b(r11)     // Catch: java.lang.Throwable -> L1c3
            r1.append(r2)     // Catch: java.lang.Throwable -> L1c3
            java.lang.String r2 = " but was "
            r1.append(r2)     // Catch: java.lang.Throwable -> L1c3
            java.lang.String r2 = xk.l.b(r10)     // Catch: java.lang.Throwable -> L1c3
            r1.append(r2)     // Catch: java.lang.Throwable -> L1c3
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L1c3
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L1c3
            throw r0     // Catch: java.lang.Throwable -> L1c3
        L1f3:
            throw r1     // Catch: java.lang.Throwable -> L1f4
        L1f4:
            r0 = move-exception
            Bd.c.g(r9, r1)     // Catch: java.lang.Throwable -> L1f9
            throw r0     // Catch: java.lang.Throwable -> L1f9
        L1f9:
            r0 = move-exception
            goto L1c1
        L1fb:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L1f9
            r0.<init>(r14)     // Catch: java.lang.Throwable -> L1f9
            throw r0     // Catch: java.lang.Throwable -> L1f9
        L201:
            kotlin.Unit r8 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1f9
            r3.close()     // Catch: java.lang.Throwable -> L212
        L206:
            r3 = r16
            goto L214
        L209:
            r1 = r0
            goto L2b5
        L20c:
            throw r1     // Catch: java.lang.Throwable -> L20d
        L20d:
            r0 = move-exception
            Bd.c.g(r3, r1)     // Catch: java.lang.Throwable -> L212
            throw r0     // Catch: java.lang.Throwable -> L212
        L212:
            r0 = move-exception
            goto L209
        L214:
            long r8 = r3.f84147b     // Catch: java.lang.Throwable -> L212
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L212
            r10.<init>()     // Catch: java.lang.Throwable -> L212
            wk.j$a r11 = r6.i(r8)     // Catch: java.lang.Throwable -> L212
            wk.C r11 = wk.v.b(r11)     // Catch: java.lang.Throwable -> L212
            long r12 = r3.f84146a     // Catch: java.lang.Throwable -> L243
        L225:
            int r3 = (r22 > r12 ? 1 : (r22 == r12 ? 0 : -1))
            if (r3 >= 0) goto L253
            xk.h r3 = xk.l.c(r11)     // Catch: java.lang.Throwable -> L243
            long r14 = r3.f84162g     // Catch: java.lang.Throwable -> L243
            int r14 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r14 >= 0) goto L24b
            java.lang.Object r14 = r4.invoke(r3)     // Catch: java.lang.Throwable -> L243
            java.lang.Boolean r14 = (java.lang.Boolean) r14     // Catch: java.lang.Throwable -> L243
            boolean r14 = r14.booleanValue()     // Catch: java.lang.Throwable -> L243
            if (r14 == 0) goto L246
            r10.add(r3)     // Catch: java.lang.Throwable -> L243
            goto L246
        L243:
            r0 = move-exception
            r1 = r0
            goto L272
        L246:
            r14 = 1
            long r22 = r22 + r14
            goto L225
        L24b:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L243
            java.lang.String r1 = "bad zip: local file header offset >= central directory offset"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L243
            throw r0     // Catch: java.lang.Throwable -> L243
        L253:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L243
            r11.close()     // Catch: java.lang.Throwable -> L212
            java.util.LinkedHashMap r3 = xk.l.a(r10)     // Catch: java.lang.Throwable -> L212
            wk.K r4 = new wk.K     // Catch: java.lang.Throwable -> L212
            r4.<init>(r2, r7, r3)     // Catch: java.lang.Throwable -> L212
            r6.close()
            kotlin.Pair r2 = new kotlin.Pair
            wk.z r3 = xk.f.f84151e
            r2.<init>(r4, r3)
        L26b:
            if (r2 == 0) goto L7c
            r1.add(r2)
            goto L7c
        L272:
            throw r1     // Catch: java.lang.Throwable -> L273
        L273:
            r0 = move-exception
            Bd.c.g(r11, r1)     // Catch: java.lang.Throwable -> L212
            throw r0     // Catch: java.lang.Throwable -> L212
        L278:
            r0 = move-exception
            goto L29b
        L27a:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L278
            r0.<init>(r14)     // Catch: java.lang.Throwable -> L278
            throw r0     // Catch: java.lang.Throwable -> L278
        L280:
            r24 = r9
            r22 = r11
            r3.close()     // Catch: java.lang.Throwable -> L212
            r8 = -1
            long r9 = r24 + r8
            int r3 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r3 < 0) goto L293
            r11 = r22
            goto Led
        L293:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L212
            java.lang.String r1 = "not a zip: end of central directory signature not found"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L212
            throw r0     // Catch: java.lang.Throwable -> L212
        L29b:
            r3.close()     // Catch: java.lang.Throwable -> L212
            throw r0     // Catch: java.lang.Throwable -> L212
        L29f:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L212
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L212
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L212
            long r2 = r6.h()     // Catch: java.lang.Throwable -> L212
            r1.append(r2)     // Catch: java.lang.Throwable -> L212
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L212
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L212
            throw r0     // Catch: java.lang.Throwable -> L212
        L2b5:
            throw r1     // Catch: java.lang.Throwable -> L2b6
        L2b6:
            r0 = move-exception
            Bd.c.g(r6, r1)
            throw r0
        L2bb:
            java.util.ArrayList r0 = p042bi.v.u0(r1, r5)
            return r0
        L2c0:
            androidx.fragment.app.o r1 = (androidx.fragment.app.ComponentCallbacksC2867o) r1
            return r1
    }
}
