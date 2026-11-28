package p474x9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D implements p495y9.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p495y9.k f83063a;

    @Override // p495y9.h
    public final java.lang.Object a(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.List r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.C6838u
            if (r4 == 0) goto L1b
            r4 = r3
            x9.u r4 = (p474x9.C6838u) r4
            int r5 = r4.f83610f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83610f = r5
            goto L20
        L1b:
            x9.u r4 = new x9.u
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83608d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83610f
            java.lang.String r7 = "POST"
            r8 = 4
            r9 = 3
            r10 = 2
            r11 = 1
            r12 = 0
            if (r6 == 0) goto L77
            if (r6 == r11) goto L66
            if (r6 == r10) goto L4f
            if (r6 == r9) goto L48
            if (r6 == r8) goto L3f
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r4.f83605a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L1a7
        L48:
            java.lang.Object r0 = r4.f83605a
            p020ai.r.b(r3)
            goto L167
        L4f:
            java.lang.Object r0 = r4.f83607c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83606b
            java.lang.Object r0 = r4.f83605a
            r6 = r0
            x9.d1 r6 = (p474x9.C6790d1) r6
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L134
        L60:
            r0 = move-exception
            goto L179
        L63:
            r0 = move-exception
            goto L170
        L66:
            java.lang.Object r0 = r4.f83607c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83606b
            java.lang.Object r2 = r4.f83605a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r6 = r2
            r2 = r1
            goto L10d
        L77:
            p020ai.r.b(r3)
            java.util.LinkedHashMap r3 = p042bi.H.B(r27)
            r6 = r26
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L86:
            boolean r13 = r6.hasNext()
            if (r13 == 0) goto L98
            java.lang.Object r13 = r6.next()
            java.lang.String r13 = (java.lang.String) r13
            java.lang.String r14 = "ids"
            r3.put(r14, r13)
            goto L86
        L98:
            x9.d1 r6 = p474x9.C6790d1.f83404a
            java.lang.String r13 = "/v1/editorial/"
            java.lang.String r14 = "/editorial-items"
            r15 = r25
            java.lang.String r13 = F9.j.c(r13, r15, r14)
            java.lang.String r14 = "GET "
            java.lang.String r14 = A.b.e(r14, r13)
            java.util.LinkedHashMap r15 = new java.util.LinkedHashMap
            r15.<init>()
            if (r22 == 0) goto Lc4
            long r16 = r22.longValue()
            r18 = 0
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 <= 0) goto Lc4
            java.lang.String r8 = "X-Dsid"
            java.lang.String r9 = r22.toString()
            r15.put(r8, r9)
        Lc4:
            if (r1 == 0) goto Ld2
            boolean r8 = Gj.A.Q(r1)
            if (r8 == 0) goto Lcd
            goto Ld2
        Lcd:
            java.lang.String r8 = "User-Agent"
            r15.put(r8, r1)
        Ld2:
            if (r2 == 0) goto Le0
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Ldb
            goto Le0
        Ldb:
            java.lang.String r1 = "Authorization"
            r15.put(r1, r2)
        Le0:
            r6.getClass()
            r4.f83605a = r6
            java.lang.String r1 = "GET"
            r4.f83606b = r1
            r4.f83607c = r14
            r4.f83610f = r11
            y9.k r0 = r0.f83063a
            r2 = 0
            r8 = 0
            r21 = r0
            r23 = r1
            r24 = r2
            r26 = r3
            r28 = r4
            r27 = r8
            r22 = r13
            r25 = r15
            java.lang.Object r3 = r21.a(r22, r23, r24, r25, r26, r27, r28)
            r0 = r23
            if (r3 != r5) goto L10b
            goto L1a6
        L10b:
            r2 = r0
            r0 = r14
        L10d:
            r1 = r3
            jk.D r1 = (jk.D) r1
            if (r1 == 0) goto L11a
            int r3 = r1.f61296d     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r8.<init>(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L11b
        L11a:
            r8 = r12
        L11b:
            Xj.c r3 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            Xj.b r3 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            x9.t r9 = new x9.t     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r9.<init>(r1, r0, r8, r12)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83605a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83606b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83607c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83610f = r10     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Object r3 = Nj.C1699g.f(r3, r9, r4)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            if (r3 != r5) goto L134
            goto L1a6
        L134:
            boolean r0 = r7.equals(r2)
            if (r0 == 0) goto L16a
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            if (r0 != r2) goto L16a
            r6.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r2 = new x9.e1
            r2.<init>(r1, r12)
            r4.f83605a = r3
            r4.f83606b = r12
            r4.f83607c = r12
            r1 = 3
            r4.f83610f = r1
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r4)
            if (r0 != r5) goto L162
            goto L1a6
        L162:
            r20 = r3
            r3 = r0
            r0 = r20
        L167:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L16a:
            if (r1 == 0) goto L16f
            r1.close()
        L16f:
            return r3
        L170:
            r6.getClass()     // Catch: java.lang.Throwable -> L60
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L60
            r0.getMessage()     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L179:
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L1aa
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            if (r2 != r3) goto L1aa
            r6.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r3 = new x9.e1
            r3.<init>(r1, r12)
            r4.f83605a = r0
            r4.f83606b = r12
            r4.f83607c = r12
            r1 = 4
            r4.f83610f = r1
            java.lang.Object r3 = Nj.C1699g.f(r2, r3, r4)
            if (r3 != r5) goto L1a7
        L1a6:
            return r5
        L1a7:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1af
        L1aa:
            if (r1 == 0) goto L1af
            r1.close()
        L1af:
            throw r0
    }

    @Override // p495y9.h
    public final java.lang.Object b(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.A
            if (r4 == 0) goto L1c
            r4 = r3
            x9.A r4 = (p474x9.A) r4
            int r5 = r4.f83023f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83023f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.A r4 = new x9.A
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83021d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83023f
            java.lang.String r13 = "POST"
            r14 = 4
            r15 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L82
            if (r5 == r7) goto L6e
            if (r5 == r6) goto L51
            if (r5 == r15) goto L4a
            if (r5 == r14) goto L41
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            java.lang.Object r0 = r12.f83018a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L199
        L4a:
            java.lang.Object r0 = r12.f83018a
            p020ai.r.b(r3)
            goto L155
        L51:
            java.lang.Object r0 = r12.f83020c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83019b
            java.lang.Object r0 = r12.f83018a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L123
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L16c
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L162
        L6e:
            java.lang.Object r0 = r12.f83020c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83019b
            java.lang.Object r2 = r12.f83018a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lf6
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/catalog/"
            java.lang.String r9 = "/"
            r10 = r25
            r11 = r26
            java.lang.String r5 = J4.C1480w1.d(r5, r10, r9, r11)
            java.lang.String r9 = "GET "
            java.lang.String r9 = A.b.e(r9, r5)
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            if (r22 == 0) goto Lb3
            long r16 = r22.longValue()
            r18 = 0
            int r11 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r11 <= 0) goto Lb3
            java.lang.String r11 = "X-Dsid"
            java.lang.String r6 = r22.toString()
            r10.put(r11, r6)
        Lb3:
            if (r1 == 0) goto Lc1
            boolean r6 = Gj.A.Q(r1)
            if (r6 == 0) goto Lbc
            goto Lc1
        Lbc:
            java.lang.String r6 = "User-Agent"
            r10.put(r6, r1)
        Lc1:
            if (r2 == 0) goto Lcf
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lca
            goto Lcf
        Lca:
            java.lang.String r1 = "Authorization"
            r10.put(r1, r2)
        Lcf:
            r3.getClass()
            r12.f83018a = r3
            java.lang.String r1 = "GET"
            r12.f83019b = r1
            r12.f83020c = r9
            r12.f83023f = r7
            y9.k r0 = r0.f83063a
            r2 = r8
            r8 = 0
            r11 = 0
            r7 = r1
            r6 = r5
            r1 = r9
            r9 = r10
            r10 = r27
            r5 = r0
            r0 = 2
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Lf1
            goto L198
        Lf1:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf6:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L107
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            goto L108
        L102:
            r1 = r3
            goto L16c
        L105:
            r1 = r3
            goto L162
        L107:
            r8 = r2
        L108:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            x9.z r9 = new x9.z     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83018a = r5     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83019b = r7     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83020c = r3     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83023f = r0     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            if (r0 != r4) goto L121
            goto L198
        L121:
            r1 = r3
            r3 = r0
        L123:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L158
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L158
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83018a = r3
            r12.f83019b = r2
            r12.f83020c = r2
            r12.f83023f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L150
            goto L198
        L150:
            r20 = r3
            r3 = r0
            r0 = r20
        L155:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L158:
            if (r1 == 0) goto L15d
            r1.close()
        L15d:
            return r3
        L15e:
            r0 = move-exception
            goto L102
        L160:
            r0 = move-exception
            goto L105
        L162:
            r5.getClass()     // Catch: java.lang.Throwable -> L16b
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L16b
            r0.getMessage()     // Catch: java.lang.Throwable -> L16b
            throw r0     // Catch: java.lang.Throwable -> L16b
        L16b:
            r0 = move-exception
        L16c:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L19c
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L19c
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83018a = r0
            r12.f83019b = r2
            r12.f83020c = r2
            r12.f83023f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L199
        L198:
            return r4
        L199:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1a1
        L19c:
            if (r1 == 0) goto L1a1
            r1.close()
        L1a1:
            throw r0
    }

    @Override // p495y9.h
    public final java.lang.Object c(java.lang.Long r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r23
            r3 = r28
            boolean r4 = r3 instanceof p474x9.C6844w
            if (r4 == 0) goto L1b
            r4 = r3
            x9.w r4 = (p474x9.C6844w) r4
            int r5 = r4.f83637f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83637f = r5
            goto L20
        L1b:
            x9.w r4 = new x9.w
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83635d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83637f
            java.lang.String r7 = "POST"
            r8 = 4
            r9 = 3
            r10 = 2
            r11 = 1
            r12 = 0
            if (r6 == 0) goto L77
            if (r6 == r11) goto L66
            if (r6 == r10) goto L4f
            if (r6 == r9) goto L48
            if (r6 == r8) goto L3f
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r4.f83632a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L19a
        L48:
            java.lang.Object r0 = r4.f83632a
            p020ai.r.b(r3)
            goto L15a
        L4f:
            java.lang.Object r0 = r4.f83634c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83633b
            java.lang.Object r0 = r4.f83632a
            r6 = r0
            x9.d1 r6 = (p474x9.C6790d1) r6
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L127
        L60:
            r0 = move-exception
            goto L16c
        L63:
            r0 = move-exception
            goto L163
        L66:
            java.lang.Object r0 = r4.f83634c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83633b
            java.lang.Object r2 = r4.f83632a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r6 = r2
            r2 = r1
            goto L100
        L77:
            p020ai.r.b(r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r6 = "ids"
            r13 = r26
            r3.<init>(r6, r13)
            r6 = r27
            java.util.Map r3 = p042bi.H.w(r6, r3)
            x9.d1 r6 = p474x9.C6790d1.f83404a
            java.lang.String r13 = "/v1/catalog/"
            java.lang.String r14 = "/"
            r15 = r24
            r8 = r25
            java.lang.String r8 = J4.C1480w1.d(r13, r15, r14, r8)
            java.lang.String r13 = "GET "
            java.lang.String r13 = A.b.e(r13, r8)
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            if (r21 == 0) goto Lb7
            long r15 = r21.longValue()
            r17 = 0
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 <= 0) goto Lb7
            java.lang.String r15 = "X-Dsid"
            java.lang.String r9 = r21.toString()
            r14.put(r15, r9)
        Lb7:
            if (r1 == 0) goto Lc5
            boolean r9 = Gj.A.Q(r1)
            if (r9 == 0) goto Lc0
            goto Lc5
        Lc0:
            java.lang.String r9 = "User-Agent"
            r14.put(r9, r1)
        Lc5:
            if (r2 == 0) goto Ld3
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lce
            goto Ld3
        Lce:
            java.lang.String r1 = "Authorization"
            r14.put(r1, r2)
        Ld3:
            r6.getClass()
            r4.f83632a = r6
            java.lang.String r1 = "GET"
            r4.f83633b = r1
            r4.f83634c = r13
            r4.f83637f = r11
            y9.k r0 = r0.f83063a
            r2 = 0
            r9 = 0
            r20 = r0
            r22 = r1
            r23 = r2
            r25 = r3
            r27 = r4
            r21 = r8
            r26 = r9
            r24 = r14
            java.lang.Object r3 = r20.a(r21, r22, r23, r24, r25, r26, r27)
            r0 = r22
            if (r3 != r5) goto Lfe
            goto L199
        Lfe:
            r2 = r0
            r0 = r13
        L100:
            r1 = r3
            jk.D r1 = (jk.D) r1
            if (r1 == 0) goto L10d
            int r3 = r1.f61296d     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r8.<init>(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L10e
        L10d:
            r8 = r12
        L10e:
            Xj.c r3 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            Xj.b r3 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            x9.v r9 = new x9.v     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r9.<init>(r1, r0, r8, r12)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83632a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83633b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83634c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83637f = r10     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Object r3 = Nj.C1699g.f(r3, r9, r4)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            if (r3 != r5) goto L127
            goto L199
        L127:
            boolean r0 = r7.equals(r2)
            if (r0 == 0) goto L15d
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            if (r0 != r2) goto L15d
            r6.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r2 = new x9.e1
            r2.<init>(r1, r12)
            r4.f83632a = r3
            r4.f83633b = r12
            r4.f83634c = r12
            r1 = 3
            r4.f83637f = r1
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r4)
            if (r0 != r5) goto L155
            goto L199
        L155:
            r19 = r3
            r3 = r0
            r0 = r19
        L15a:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L15d:
            if (r1 == 0) goto L162
            r1.close()
        L162:
            return r3
        L163:
            r6.getClass()     // Catch: java.lang.Throwable -> L60
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L60
            r0.getMessage()     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L16c:
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L19d
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            if (r2 != r3) goto L19d
            r6.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r3 = new x9.e1
            r3.<init>(r1, r12)
            r4.f83632a = r0
            r4.f83633b = r12
            r4.f83634c = r12
            r1 = 4
            r4.f83637f = r1
            java.lang.Object r3 = Nj.C1699g.f(r2, r3, r4)
            if (r3 != r5) goto L19a
        L199:
            return r5
        L19a:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1a2
        L19d:
            if (r1 == 0) goto L1a2
            r1.close()
        L1a2:
            throw r0
    }

    @Override // p495y9.h
    public final java.lang.Object d(java.lang.Long r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.util.LinkedHashMap r28, p150gi.c r29) {
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r23
            r3 = r29
            boolean r4 = r3 instanceof p474x9.C6850y
            if (r4 == 0) goto L1b
            r4 = r3
            x9.y r4 = (p474x9.C6850y) r4
            int r5 = r4.f83664f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83664f = r5
            goto L20
        L1b:
            x9.y r4 = new x9.y
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83662d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83664f
            java.lang.String r7 = "POST"
            r8 = 4
            r9 = 3
            r10 = 2
            r11 = 1
            r12 = 0
            if (r6 == 0) goto L77
            if (r6 == r11) goto L66
            if (r6 == r10) goto L4f
            if (r6 == r9) goto L48
            if (r6 == r8) goto L3f
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r4.f83659a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L193
        L48:
            java.lang.Object r0 = r4.f83659a
            p020ai.r.b(r3)
            goto L153
        L4f:
            java.lang.Object r0 = r4.f83661c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83660b
            java.lang.Object r0 = r4.f83659a
            r6 = r0
            x9.d1 r6 = (p474x9.C6790d1) r6
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L121
        L60:
            r0 = move-exception
            goto L165
        L63:
            r0 = move-exception
            goto L15c
        L66:
            java.lang.Object r0 = r4.f83661c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83660b
            java.lang.Object r2 = r4.f83659a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r6 = r2
        L74:
            r2 = r1
            goto Lfa
        L77:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r6 = "/v1/catalog/"
            java.lang.String r13 = "/"
            r14 = r24
            r15 = r25
            java.lang.StringBuilder r6 = A6.m.b(r6, r14, r13, r15, r13)
            r14 = r26
            r15 = r27
            java.lang.String r6 = F9.k.c(r6, r14, r13, r15)
            java.lang.String r13 = "GET "
            java.lang.String r13 = A.b.e(r13, r6)
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
            if (r21 == 0) goto Lb0
            long r15 = r21.longValue()
            r17 = 0
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 <= 0) goto Lb0
            java.lang.String r15 = "X-Dsid"
            java.lang.String r8 = r21.toString()
            r14.put(r15, r8)
        Lb0:
            if (r1 == 0) goto Lbe
            boolean r8 = Gj.A.Q(r1)
            if (r8 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r8 = "User-Agent"
            r14.put(r8, r1)
        Lbe:
            if (r2 == 0) goto Lcc
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc7
            goto Lcc
        Lc7:
            java.lang.String r1 = "Authorization"
            r14.put(r1, r2)
        Lcc:
            r3.getClass()
            r4.f83659a = r3
            java.lang.String r1 = "GET"
            r4.f83660b = r1
            r4.f83661c = r13
            r4.f83664f = r11
            y9.k r0 = r0.f83063a
            r2 = 0
            r8 = 0
            r25 = r28
            r20 = r0
            r22 = r1
            r23 = r2
            r27 = r4
            r21 = r6
            r26 = r8
            r24 = r14
            java.lang.Object r0 = r20.a(r21, r22, r23, r24, r25, r26, r27)
            if (r0 != r5) goto Lf5
            goto L192
        Lf5:
            r6 = r3
            r3 = r0
            r0 = r13
            goto L74
        Lfa:
            r1 = r3
            jk.D r1 = (jk.D) r1
            if (r1 == 0) goto L107
            int r3 = r1.f61296d     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r8.<init>(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L108
        L107:
            r8 = r12
        L108:
            Xj.c r3 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            Xj.b r3 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            x9.x r11 = new x9.x     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r11.<init>(r1, r0, r8, r12)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83659a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83660b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83661c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83664f = r10     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Object r3 = Nj.C1699g.f(r3, r11, r4)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            if (r3 != r5) goto L121
            goto L192
        L121:
            boolean r0 = r7.equals(r2)
            if (r0 == 0) goto L156
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            if (r0 != r2) goto L156
            r6.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r2 = new x9.e1
            r2.<init>(r1, r12)
            r4.f83659a = r3
            r4.f83660b = r12
            r4.f83661c = r12
            r4.f83664f = r9
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r4)
            if (r0 != r5) goto L14e
            goto L192
        L14e:
            r19 = r3
            r3 = r0
            r0 = r19
        L153:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L156:
            if (r1 == 0) goto L15b
            r1.close()
        L15b:
            return r3
        L15c:
            r6.getClass()     // Catch: java.lang.Throwable -> L60
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L60
            r0.getMessage()     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L165:
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L196
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            if (r2 != r3) goto L196
            r6.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r3 = new x9.e1
            r3.<init>(r1, r12)
            r4.f83659a = r0
            r4.f83660b = r12
            r4.f83661c = r12
            r1 = 4
            r4.f83664f = r1
            java.lang.Object r3 = Nj.C1699g.f(r2, r3, r4)
            if (r3 != r5) goto L193
        L192:
            return r5
        L193:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L19b
        L196:
            if (r1 == 0) goto L19b
            r1.close()
        L19b:
            throw r0
    }

    @Override // p495y9.h
    public final java.lang.Object e(java.lang.Long r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.util.LinkedHashMap r28, java.util.LinkedHashMap r29, p150gi.c r30) {
            r23 = this;
            r0 = r23
            r1 = r25
            r2 = r26
            r3 = r30
            boolean r4 = r3 instanceof p474x9.C
            if (r4 == 0) goto L1c
            r4 = r3
            x9.C r4 = (p474x9.C) r4
            int r5 = r4.f83050f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83050f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.C r4 = new x9.C
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83048d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83050f
            java.lang.String r13 = "POST"
            r14 = 4
            r15 = 3
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L82
            if (r5 == r7) goto L6e
            if (r5 == r6) goto L50
            if (r5 == r15) goto L49
            if (r5 == r14) goto L40
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L40:
            java.lang.Object r0 = r12.f83045a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L1f2
        L49:
            java.lang.Object r0 = r12.f83045a
            p020ai.r.b(r3)
            goto L1ae
        L50:
            java.lang.Object r0 = r12.f83047c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83046b
            java.lang.Object r0 = r12.f83045a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r0 = r3
            r3 = r1
            r1 = 0
            goto L181
        L64:
            r0 = move-exception
            r3 = r1
            r1 = 0
            goto L1c5
        L69:
            r0 = move-exception
            r3 = r1
            r1 = 0
            goto L1bb
        L6e:
            java.lang.Object r0 = r12.f83047c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83046b
            java.lang.Object r2 = r12.f83045a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = 0
            r2 = r0
            r0 = r6
            goto L156
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.util.ArrayList r5 = new java.util.ArrayList
            int r9 = r28.size()
            r5.<init>(r9)
            java.util.Set r9 = r28.entrySet()
            java.util.Iterator r9 = r9.iterator()
        L98:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Ld9
            java.lang.Object r10 = r9.next()
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10
            java.lang.Object r11 = r10.getKey()
            java.lang.Object r10 = r10.getValue()
            r16 = r10
            java.lang.Iterable r16 = (java.lang.Iterable) r16
            r19 = 0
            r20 = 0
            java.lang.String r17 = ","
            r18 = 0
            r21 = 62
            java.lang.String r10 = p042bi.v.j0(r16, r17, r18, r19, r20, r21)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "ids["
            r6.<init>(r8)
            r6.append(r11)
            java.lang.String r8 = "]="
            r6.append(r8)
            r6.append(r10)
            java.lang.String r6 = r6.toString()
            r5.add(r6)
            r6 = 2
            goto L98
        Ld9:
            r19 = 0
            r20 = 0
            java.lang.String r17 = "&"
            r18 = 0
            r21 = 62
            r16 = r5
            java.lang.String r5 = p042bi.v.j0(r16, r17, r18, r19, r20, r21)
            java.lang.String r6 = "/v1/catalog/"
            java.lang.String r8 = "?"
            r9 = r27
            java.lang.String r6 = J4.C1480w1.d(r6, r9, r8, r5)
            java.lang.String r5 = "GET "
            java.lang.String r5 = A.b.e(r5, r6)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r24 == 0) goto L113
            long r10 = r24.longValue()
            r16 = 0
            int r8 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r8 <= 0) goto L113
            java.lang.String r8 = "X-Dsid"
            java.lang.String r10 = r24.toString()
            r9.put(r8, r10)
        L113:
            if (r1 == 0) goto L121
            boolean r8 = Gj.A.Q(r1)
            if (r8 == 0) goto L11c
            goto L121
        L11c:
            java.lang.String r8 = "User-Agent"
            r9.put(r8, r1)
        L121:
            if (r2 == 0) goto L12f
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto L12a
            goto L12f
        L12a:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        L12f:
            r3.getClass()
            x9.d1 r1 = p474x9.C6790d1.f83404a
            r12.f83045a = r3
            java.lang.String r1 = "GET"
            r12.f83046b = r1
            r12.f83047c = r5
            r12.f83050f = r7
            y9.k r0 = r0.f83063a
            r8 = 0
            r11 = 0
            r10 = r29
            r7 = r1
            r2 = r5
            r1 = 0
            r5 = r0
            r0 = 2
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto L151
            goto L1f1
        L151:
            r22 = r5
            r5 = r3
            r3 = r22
        L156:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L166
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L1b7 java.lang.Exception -> L1b9
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L1b7 java.lang.Exception -> L1b9
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L1b7 java.lang.Exception -> L1b9
            goto L167
        L162:
            r2 = r7
            goto L1c5
        L164:
            r2 = r7
            goto L1bb
        L166:
            r8 = r1
        L167:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L1b7 java.lang.Exception -> L1b9
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L1b7 java.lang.Exception -> L1b9
            x9.B r9 = new x9.B     // Catch: java.lang.Throwable -> L1b7 java.lang.Exception -> L1b9
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L1b7 java.lang.Exception -> L1b9
            r12.f83045a = r5     // Catch: java.lang.Throwable -> L1b7 java.lang.Exception -> L1b9
            r12.f83046b = r7     // Catch: java.lang.Throwable -> L1b7 java.lang.Exception -> L1b9
            r12.f83047c = r3     // Catch: java.lang.Throwable -> L1b7 java.lang.Exception -> L1b9
            r12.f83050f = r0     // Catch: java.lang.Throwable -> L1b7 java.lang.Exception -> L1b9
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L1b7 java.lang.Exception -> L1b9
            if (r0 != r4) goto L180
            goto L1f1
        L180:
            r2 = r7
        L181:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L1b1
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L1b1
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83045a = r0
            r12.f83046b = r1
            r12.f83047c = r1
            r12.f83050f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L1ae
            goto L1f1
        L1ae:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L1b1:
            if (r3 == 0) goto L1b6
            r3.close()
        L1b6:
            return r0
        L1b7:
            r0 = move-exception
            goto L162
        L1b9:
            r0 = move-exception
            goto L164
        L1bb:
            r5.getClass()     // Catch: java.lang.Throwable -> L1c4
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L1c4
            r0.getMessage()     // Catch: java.lang.Throwable -> L1c4
            throw r0     // Catch: java.lang.Throwable -> L1c4
        L1c4:
            r0 = move-exception
        L1c5:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L1f5
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L1f5
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83045a = r0
            r12.f83046b = r1
            r12.f83047c = r1
            r12.f83050f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L1f2
        L1f1:
            return r4
        L1f2:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1fa
        L1f5:
            if (r3 == 0) goto L1fa
            r3.close()
        L1fa:
            throw r0
    }
}
