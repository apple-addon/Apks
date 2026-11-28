package ok;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements jk.v {
    @Override // jk.v
    public final jk.D a(ok.f r20) throws java.io.IOException {
            r19 = this;
            r0 = r20
            java.lang.String r1 = "Connection"
            java.lang.String r2 = "close"
            java.lang.String r3 = "HTTP "
            nk.c r4 = r0.f67437d
            kotlin.jvm.internal.l.d(r4)
            jk.p r5 = r4.f66158b
            nk.e r6 = r4.f66157a
            ok.d r7 = r4.f66160d
            nk.g r8 = r4.f66162f
            jk.A r9 = r0.f67438e
            jk.C r0 = r9.f61281d
            long r10 = java.lang.System.currentTimeMillis()
            r14 = 1
            r5.requestHeadersStart(r6)     // Catch: java.io.IOException -> Lda
            r7.d(r9)     // Catch: java.io.IOException -> Lda
            r5.requestHeadersEnd(r6, r9)     // Catch: java.io.IOException -> Lda
            java.lang.String r15 = r9.f61279b     // Catch: java.io.IOException -> Ld5
            boolean r15 = G4.L.d(r15)     // Catch: java.io.IOException -> Ld5
            if (r15 == 0) goto Lba
            if (r0 == 0) goto Lba
            java.lang.String r15 = "100-continue"
            java.lang.String r12 = "Expect"
            jk.t r13 = r9.f61280c     // Catch: java.io.IOException -> Lb8
            java.lang.String r12 = r13.d(r12)     // Catch: java.io.IOException -> Lb8
            boolean r12 = r15.equalsIgnoreCase(r12)     // Catch: java.io.IOException -> Lb8
            if (r12 == 0) goto L63
            r7.g()     // Catch: java.io.IOException -> L5b
            jk.D$a r12 = r4.c(r14)     // Catch: java.io.IOException -> L54
            r5.responseHeadersStart(r6)     // Catch: java.io.IOException -> L4e
            r13 = r12
            r12 = 0
            goto L65
        L4e:
            r0 = move-exception
            r17 = r7
        L51:
            r7 = 0
            goto Le5
        L54:
            r0 = move-exception
        L55:
            r17 = r7
            r7 = 0
            r12 = 0
            goto Le5
        L5b:
            r0 = move-exception
            r5.requestFailed(r6, r0)     // Catch: java.io.IOException -> L54
            r4.d(r0)     // Catch: java.io.IOException -> L54
            throw r0     // Catch: java.io.IOException -> L54
        L63:
            r12 = r14
            r13 = 0
        L65:
            if (r13 != 0) goto L9b
            jk.C r14 = r9.f61281d     // Catch: java.io.IOException -> L95
            kotlin.jvm.internal.l.d(r14)     // Catch: java.io.IOException -> L95
            long r14 = r14.a()     // Catch: java.io.IOException -> L95
            r5.requestBodyStart(r6)     // Catch: java.io.IOException -> L95
            r16 = r12
            wk.G r12 = r7.e(r9, r14)     // Catch: java.io.IOException -> L91
            r17 = r7
            nk.c$a r7 = new nk.c$a     // Catch: java.io.IOException -> L8f
            r7.<init>(r4, r12, r14)     // Catch: java.io.IOException -> L8f
            wk.B r7 = wk.v.a(r7)     // Catch: java.io.IOException -> L8f
            r0.c(r7)     // Catch: java.io.IOException -> L8f
            r7.close()     // Catch: java.io.IOException -> L8f
            goto Lb3
        L8b:
            r12 = r13
            r14 = r16
            goto L51
        L8f:
            r0 = move-exception
            goto L8b
        L91:
            r0 = move-exception
            r17 = r7
            goto L8b
        L95:
            r0 = move-exception
            r17 = r7
            r16 = r12
            goto L8b
        L9b:
            r17 = r7
            r16 = r12
            r7 = 0
            r12 = 0
            r6.g(r4, r14, r12, r7)     // Catch: java.io.IOException -> L8f
            qk.f r0 = r8.f66209g     // Catch: java.io.IOException -> L8f
            if (r0 == 0) goto La9
            goto Laa
        La9:
            r14 = 0
        Laa:
            if (r14 != 0) goto Lb3
            nk.g r0 = r17.b()     // Catch: java.io.IOException -> L8f
            r0.k()     // Catch: java.io.IOException -> L8f
        Lb3:
            r12 = r13
            r14 = r16
            r7 = 0
            goto Lc2
        Lb8:
            r0 = move-exception
            goto L55
        Lba:
            r17 = r7
            r7 = 0
            r12 = 0
            r6.g(r4, r14, r12, r7)     // Catch: java.io.IOException -> Ld2
            r12 = r7
        Lc2:
            r17.a()     // Catch: java.io.IOException -> Lc8
            r0 = r12
            r12 = r7
            goto Lf2
        Lc8:
            r0 = move-exception
            r5.requestFailed(r6, r0)     // Catch: java.io.IOException -> Ld0
            r4.d(r0)     // Catch: java.io.IOException -> Ld0
            throw r0     // Catch: java.io.IOException -> Ld0
        Ld0:
            r0 = move-exception
            goto Le5
        Ld2:
            r0 = move-exception
        Ld3:
            r12 = r7
            goto Le5
        Ld5:
            r0 = move-exception
            r17 = r7
            r7 = 0
            goto Ld3
        Lda:
            r0 = move-exception
            r17 = r7
            r7 = 0
            r5.requestFailed(r6, r0)     // Catch: java.io.IOException -> Ld2
            r4.d(r0)     // Catch: java.io.IOException -> Ld2
            throw r0     // Catch: java.io.IOException -> Ld2
        Le5:
            boolean r13 = r0 instanceof qk.a
            if (r13 != 0) goto L1c2
            boolean r13 = r4.f66161e
            if (r13 == 0) goto L1c1
            r18 = r12
            r12 = r0
            r0 = r18
        Lf2:
            if (r0 != 0) goto L106
            r13 = 0
            jk.D$a r0 = r4.c(r13)     // Catch: java.io.IOException -> L103
            kotlin.jvm.internal.l.d(r0)     // Catch: java.io.IOException -> L103
            if (r14 == 0) goto L106
            r5.responseHeadersStart(r6)     // Catch: java.io.IOException -> L103
            r14 = 0
            goto L106
        L103:
            r0 = move-exception
            goto L1ba
        L106:
            r0.f61305a = r9     // Catch: java.io.IOException -> L103
            jk.s r13 = r8.f66207e     // Catch: java.io.IOException -> L103
            r0.f61309e = r13     // Catch: java.io.IOException -> L103
            r0.f61315k = r10     // Catch: java.io.IOException -> L103
            r13 = r8
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.io.IOException -> L103
            r0.l = r7     // Catch: java.io.IOException -> L103
            jk.D r0 = r0.a()     // Catch: java.io.IOException -> L103
            int r7 = r0.f61296d     // Catch: java.io.IOException -> L103
            r8 = 100
            if (r7 != r8) goto L121
        L11f:
            r7 = 0
            goto L12a
        L121:
            r8 = 102(0x66, float:1.43E-43)
            if (r8 > r7) goto L14a
            r8 = 200(0xc8, float:2.8E-43)
            if (r7 >= r8) goto L14a
            goto L11f
        L12a:
            jk.D$a r0 = r4.c(r7)     // Catch: java.io.IOException -> L103
            kotlin.jvm.internal.l.d(r0)     // Catch: java.io.IOException -> L103
            if (r14 == 0) goto L136
            r5.responseHeadersStart(r6)     // Catch: java.io.IOException -> L103
        L136:
            r0.f61305a = r9     // Catch: java.io.IOException -> L103
            jk.s r7 = r13.f66207e     // Catch: java.io.IOException -> L103
            r0.f61309e = r7     // Catch: java.io.IOException -> L103
            r0.f61315k = r10     // Catch: java.io.IOException -> L103
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.io.IOException -> L103
            r0.l = r7     // Catch: java.io.IOException -> L103
            jk.D r0 = r0.a()     // Catch: java.io.IOException -> L103
            int r7 = r0.f61296d     // Catch: java.io.IOException -> L103
        L14a:
            r5.responseHeadersEnd(r6, r0)     // Catch: java.io.IOException -> L103
            jk.D$a r5 = r0.h()     // Catch: java.io.IOException -> L103
            ok.g r0 = r4.b(r0)     // Catch: java.io.IOException -> L103
            r5.f61311g = r0     // Catch: java.io.IOException -> L103
            jk.D r0 = r5.a()     // Catch: java.io.IOException -> L103
            jk.A r4 = r0.f61293a     // Catch: java.io.IOException -> L103
            jk.t r4 = r4.f61280c     // Catch: java.io.IOException -> L103
            java.lang.String r4 = r4.d(r1)     // Catch: java.io.IOException -> L103
            boolean r4 = r2.equalsIgnoreCase(r4)     // Catch: java.io.IOException -> L103
            if (r4 != 0) goto L173
            java.lang.String r1 = jk.D.b(r1, r0)     // Catch: java.io.IOException -> L103
            boolean r1 = r2.equalsIgnoreCase(r1)     // Catch: java.io.IOException -> L103
            if (r1 == 0) goto L17a
        L173:
            nk.g r1 = r17.b()     // Catch: java.io.IOException -> L103
            r1.k()     // Catch: java.io.IOException -> L103
        L17a:
            r1 = 204(0xcc, float:2.86E-43)
            if (r7 == r1) goto L182
            r1 = 205(0xcd, float:2.87E-43)
            if (r7 != r1) goto L1b9
        L182:
            jk.F r1 = r0.f61299g
            if (r1 == 0) goto L18b
            long r4 = r1.b()     // Catch: java.io.IOException -> L103
            goto L18d
        L18b:
            r4 = -1
        L18d:
            r8 = 0
            int r2 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r2 <= 0) goto L1b9
            java.net.ProtocolException r0 = new java.net.ProtocolException     // Catch: java.io.IOException -> L103
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L103
            r2.<init>(r3)     // Catch: java.io.IOException -> L103
            r2.append(r7)     // Catch: java.io.IOException -> L103
            java.lang.String r3 = " had non-zero Content-Length: "
            r2.append(r3)     // Catch: java.io.IOException -> L103
            if (r1 == 0) goto L1ad
            long r3 = r1.b()     // Catch: java.io.IOException -> L103
            java.lang.Long r1 = java.lang.Long.valueOf(r3)     // Catch: java.io.IOException -> L103
            goto L1ae
        L1ad:
            r1 = 0
        L1ae:
            r2.append(r1)     // Catch: java.io.IOException -> L103
            java.lang.String r1 = r2.toString()     // Catch: java.io.IOException -> L103
            r0.<init>(r1)     // Catch: java.io.IOException -> L103
            throw r0     // Catch: java.io.IOException -> L103
        L1b9:
            return r0
        L1ba:
            if (r12 == 0) goto L1c0
            L0.a.g(r12, r0)
            throw r12
        L1c0:
            throw r0
        L1c1:
            throw r0
        L1c2:
            throw r0
    }
}
