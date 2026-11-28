package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4393f0 implements Ve.InterfaceC2603f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f53122a;

    public java.lang.Object a(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.C6823o1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.o1 r4 = (p474x9.C6823o1) r4
            int r5 = r4.f83541f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83541f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.o1 r4 = new x9.o1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83539d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83541f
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
            java.lang.Object r0 = r12.f83536a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L199
        L4a:
            java.lang.Object r0 = r12.f83536a
            p020ai.r.b(r3)
            goto L155
        L51:
            java.lang.Object r0 = r12.f83538c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83537b
            java.lang.Object r0 = r12.f83536a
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
            java.lang.Object r0 = r12.f83538c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83537b
            java.lang.Object r2 = r12.f83536a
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
            java.lang.String r9 = "/search/query"
            r10 = r25
            java.lang.String r5 = F9.j.c(r5, r10, r9)
            java.lang.String r9 = "GET "
            java.lang.String r9 = A.b.e(r9, r5)
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            if (r22 == 0) goto Lb1
            long r16 = r22.longValue()
            r18 = 0
            int r11 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r11 <= 0) goto Lb1
            java.lang.String r11 = "X-Dsid"
            java.lang.String r6 = r22.toString()
            r10.put(r11, r6)
        Lb1:
            if (r1 == 0) goto Lbf
            boolean r6 = Gj.A.Q(r1)
            if (r6 == 0) goto Lba
            goto Lbf
        Lba:
            java.lang.String r6 = "User-Agent"
            r10.put(r6, r1)
        Lbf:
            if (r2 == 0) goto Lcd
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc8
            goto Lcd
        Lc8:
            java.lang.String r1 = "Authorization"
            r10.put(r1, r2)
        Lcd:
            r3.getClass()
            r12.f83536a = r3
            java.lang.String r1 = "GET"
            r12.f83537b = r1
            r12.f83538c = r9
            r12.f83541f = r7
            java.lang.Object r0 = r0.f53122a
            y9.k r0 = (p495y9.k) r0
            r2 = r8
            r8 = 0
            r11 = 0
            r7 = r1
            r6 = r5
            r1 = r9
            r9 = r10
            r10 = r26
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
            x9.n1 r9 = new x9.n1     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83536a = r5     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83537b = r7     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83538c = r3     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83541f = r0     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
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
            r12.f83536a = r3
            r12.f83537b = r2
            r12.f83538c = r2
            r12.f83541f = r15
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
            r12.f83536a = r0
            r12.f83537b = r2
            r12.f83538c = r2
            r12.f83541f = r14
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

    public java.lang.Object b(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.C6829q1
            if (r4 == 0) goto L1b
            r4 = r3
            x9.q1 r4 = (p474x9.C6829q1) r4
            int r5 = r4.f83568f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83568f = r5
            goto L20
        L1b:
            x9.q1 r4 = new x9.q1
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83566d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83568f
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
            java.lang.Object r0 = r4.f83563a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L19a
        L48:
            java.lang.Object r0 = r4.f83563a
            p020ai.r.b(r3)
            goto L15a
        L4f:
            java.lang.Object r0 = r4.f83565c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83564b
            java.lang.Object r0 = r4.f83563a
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
            java.lang.Object r0 = r4.f83565c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83564b
            java.lang.Object r2 = r4.f83563a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r6 = r2
            r2 = r1
            goto L100
        L77:
            p020ai.r.b(r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r6 = "term"
            r13 = r26
            r3.<init>(r6, r13)
            r6 = r27
            java.util.Map r3 = p042bi.H.w(r6, r3)
            x9.d1 r6 = p474x9.C6790d1.f83404a
            java.lang.String r13 = "/v1/catalog/"
            java.lang.String r14 = "/search"
            r15 = r25
            java.lang.String r13 = F9.j.c(r13, r15, r14)
            java.lang.String r14 = "GET "
            java.lang.String r14 = A.b.e(r14, r13)
            java.util.LinkedHashMap r15 = new java.util.LinkedHashMap
            r15.<init>()
            if (r22 == 0) goto Lb5
            long r16 = r22.longValue()
            r18 = 0
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 <= 0) goto Lb5
            java.lang.String r8 = "X-Dsid"
            java.lang.String r9 = r22.toString()
            r15.put(r8, r9)
        Lb5:
            if (r1 == 0) goto Lc3
            boolean r8 = Gj.A.Q(r1)
            if (r8 == 0) goto Lbe
            goto Lc3
        Lbe:
            java.lang.String r8 = "User-Agent"
            r15.put(r8, r1)
        Lc3:
            if (r2 == 0) goto Ld1
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lcc
            goto Ld1
        Lcc:
            java.lang.String r1 = "Authorization"
            r15.put(r1, r2)
        Ld1:
            r6.getClass()
            r4.f83563a = r6
            java.lang.String r1 = "GET"
            r4.f83564b = r1
            r4.f83565c = r14
            r4.f83568f = r11
            java.lang.Object r0 = r0.f53122a
            y9.k r0 = (p495y9.k) r0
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
            if (r3 != r5) goto Lfe
            goto L199
        Lfe:
            r2 = r0
            r0 = r14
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
            x9.p1 r9 = new x9.p1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r9.<init>(r1, r0, r8, r12)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83563a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83564b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83565c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83568f = r10     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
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
            r4.f83563a = r3
            r4.f83564b = r12
            r4.f83565c = r12
            r1 = 3
            r4.f83568f = r1
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r4)
            if (r0 != r5) goto L155
            goto L199
        L155:
            r20 = r3
            r3 = r0
            r0 = r20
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
            r4.f83563a = r0
            r4.f83564b = r12
            r4.f83565c = r12
            r1 = 4
            r4.f83568f = r1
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

    public java.lang.Object c(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.C6834s1
            if (r4 == 0) goto L1b
            r4 = r3
            x9.s1 r4 = (p474x9.C6834s1) r4
            int r5 = r4.f83595f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83595f = r5
            goto L20
        L1b:
            x9.s1 r4 = new x9.s1
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83593d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83595f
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
            java.lang.Object r0 = r4.f83590a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L19a
        L48:
            java.lang.Object r0 = r4.f83590a
            p020ai.r.b(r3)
            goto L15a
        L4f:
            java.lang.Object r0 = r4.f83592c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83591b
            java.lang.Object r0 = r4.f83590a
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
            java.lang.Object r0 = r4.f83592c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83591b
            java.lang.Object r2 = r4.f83590a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r6 = r2
            r2 = r1
            goto L100
        L77:
            p020ai.r.b(r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r6 = "term"
            r13 = r26
            r3.<init>(r6, r13)
            r6 = r27
            java.util.Map r3 = p042bi.H.w(r6, r3)
            x9.d1 r6 = p474x9.C6790d1.f83404a
            java.lang.String r13 = "/v1/catalog/"
            java.lang.String r14 = "/search/stations"
            r15 = r25
            java.lang.String r13 = F9.j.c(r13, r15, r14)
            java.lang.String r14 = "GET "
            java.lang.String r14 = A.b.e(r14, r13)
            java.util.LinkedHashMap r15 = new java.util.LinkedHashMap
            r15.<init>()
            if (r22 == 0) goto Lb5
            long r16 = r22.longValue()
            r18 = 0
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 <= 0) goto Lb5
            java.lang.String r8 = "X-Dsid"
            java.lang.String r9 = r22.toString()
            r15.put(r8, r9)
        Lb5:
            if (r1 == 0) goto Lc3
            boolean r8 = Gj.A.Q(r1)
            if (r8 == 0) goto Lbe
            goto Lc3
        Lbe:
            java.lang.String r8 = "User-Agent"
            r15.put(r8, r1)
        Lc3:
            if (r2 == 0) goto Ld1
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lcc
            goto Ld1
        Lcc:
            java.lang.String r1 = "Authorization"
            r15.put(r1, r2)
        Ld1:
            r6.getClass()
            r4.f83590a = r6
            java.lang.String r1 = "GET"
            r4.f83591b = r1
            r4.f83592c = r14
            r4.f83595f = r11
            java.lang.Object r0 = r0.f53122a
            y9.k r0 = (p495y9.k) r0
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
            if (r3 != r5) goto Lfe
            goto L199
        Lfe:
            r2 = r0
            r0 = r14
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
            x9.r1 r9 = new x9.r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r9.<init>(r1, r0, r8, r12)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83590a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83591b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83592c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83595f = r10     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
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
            r4.f83590a = r3
            r4.f83591b = r12
            r4.f83592c = r12
            r1 = 3
            r4.f83595f = r1
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r4)
            if (r0 != r5) goto L155
            goto L199
        L155:
            r20 = r3
            r3 = r0
            r0 = r20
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
            r4.f83590a = r0
            r4.f83591b = r12
            r4.f83592c = r12
            r1 = 4
            r4.f83595f = r1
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

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r5) {
            r4 = this;
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 8
            java.lang.String r2 = "unknown error"
            r3 = 0
            r0.<init>(r1, r2, r3, r3)
            boolean r1 = r5 instanceof p227ke.b
            if (r1 == 0) goto L1d
            ke.b r5 = (p227ke.b) r5
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            com.google.android.gms.common.api.Status r1 = r5.f62858a
            int r1 = r1.f52827a
            java.lang.String r5 = r5.getMessage()
            r0.<init>(r1, r5, r3, r3)
        L1d:
            ge.b r5 = p060ce.C3205e.f37257n
            java.lang.Object r4 = r4.f53122a
            com.google.android.gms.internal.cast.e0 r4 = (com.google.android.gms.internal.cast.C4385e0) r4
            r4.g(r0)
            return
    }
}
