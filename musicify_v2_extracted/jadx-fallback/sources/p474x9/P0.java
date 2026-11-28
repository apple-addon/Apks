package p474x9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P0 implements p495y9.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p495y9.k f83226a;

    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<x9.P0> r1 = p474x9.P0.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public P0(p495y9.k r1) {
            r0 = this;
            r0.<init>()
            r0.f83226a = r1
            return
    }

    @Override // p495y9.i
    public final java.lang.Object A(java.lang.Long r20, java.lang.String r21, java.lang.String r22, jk.C r23, java.util.LinkedHashMap r24, p150gi.c r25) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r25
            boolean r4 = r3 instanceof p474x9.U
            if (r4 == 0) goto L1c
            r4 = r3
            x9.U r4 = (p474x9.U) r4
            int r5 = r4.f83283f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83283f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.U r4 = new x9.U
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83281d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83283f
            java.lang.String r13 = "POST"
            r14 = 4
            r15 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L83
            if (r5 == r7) goto L6f
            if (r5 == r6) goto L51
            if (r5 == r15) goto L4a
            if (r5 == r14) goto L41
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            java.lang.Object r0 = r12.f83278a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L184
        L4a:
            java.lang.Object r0 = r12.f83278a
            p020ai.r.b(r3)
            goto L140
        L51:
            java.lang.Object r0 = r12.f83280c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83279b
            java.lang.Object r0 = r12.f83278a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L113
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L157
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L14d
        L6f:
            java.lang.Object r0 = r12.f83280c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83279b
            java.lang.Object r2 = r12.f83278a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Le8
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r20 == 0) goto La2
            long r10 = r20.longValue()
            r16 = 0
            int r5 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r5 <= 0) goto La2
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r20.toString()
            r9.put(r5, r10)
        La2:
            if (r1 == 0) goto Lb0
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lab
            goto Lb0
        Lab:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lb0:
            if (r2 == 0) goto Lbe
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lbe:
            r3.getClass()
            r12.f83278a = r3
            java.lang.String r1 = "POST"
            r12.f83279b = r1
            java.lang.String r2 = "POST /v1/me/stations/continuous"
            r12.f83280c = r2
            r12.f83283f = r7
            y9.k r5 = r0.f83226a
            r0 = r6
            java.lang.String r6 = "/v1/me/stations/continuous"
            r7 = r8
            r8 = 0
            r10 = r7
            r7 = r1
            r1 = r10
            r11 = r23
            r10 = r24
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Le3
            goto L183
        Le3:
            r18 = r5
            r5 = r3
            r3 = r18
        Le8:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lf8
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            goto Lf9
        Lf4:
            r2 = r7
            goto L157
        Lf6:
            r2 = r7
            goto L14d
        Lf8:
            r8 = r1
        Lf9:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            x9.T r9 = new x9.T     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r12.f83278a = r5     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r12.f83279b = r7     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r12.f83280c = r3     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r12.f83283f = r0     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            if (r0 != r4) goto L112
            goto L183
        L112:
            r2 = r7
        L113:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L143
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L143
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83278a = r0
            r12.f83279b = r1
            r12.f83280c = r1
            r12.f83283f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L140
            goto L183
        L140:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L143:
            if (r3 == 0) goto L148
            r3.close()
        L148:
            return r0
        L149:
            r0 = move-exception
            goto Lf4
        L14b:
            r0 = move-exception
            goto Lf6
        L14d:
            r5.getClass()     // Catch: java.lang.Throwable -> L156
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L156
            r0.getMessage()     // Catch: java.lang.Throwable -> L156
            throw r0     // Catch: java.lang.Throwable -> L156
        L156:
            r0 = move-exception
        L157:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L187
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L187
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83278a = r0
            r12.f83279b = r1
            r12.f83280c = r1
            r12.f83283f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L184
        L183:
            return r4
        L184:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L18c
        L187:
            if (r3 == 0) goto L18c
            r3.close()
        L18c:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object B(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.A0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.A0 r4 = (p474x9.A0) r4
            int r5 = r4.f83029f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83029f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.A0 r4 = new x9.A0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83027d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83029f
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
            java.lang.Object r0 = r12.f83024a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L197
        L4a:
            java.lang.Object r0 = r12.f83024a
            p020ai.r.b(r3)
            goto L153
        L51:
            java.lang.Object r0 = r12.f83026c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83025b
            java.lang.Object r0 = r12.f83024a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L121
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L16a
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L160
        L6e:
            java.lang.Object r0 = r12.f83026c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83025b
            java.lang.Object r2 = r12.f83024a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lf4
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/social/"
            java.lang.String r9 = "/social-profiles"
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
            r12.f83024a = r3
            java.lang.String r1 = "GET"
            r12.f83025b = r1
            r12.f83026c = r9
            r12.f83029f = r7
            y9.k r0 = r0.f83226a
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
            if (r5 != r4) goto Lef
            goto L196
        Lef:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf4:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L105
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            goto L106
        L100:
            r1 = r3
            goto L16a
        L103:
            r1 = r3
            goto L160
        L105:
            r8 = r2
        L106:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            x9.z0 r9 = new x9.z0     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83024a = r5     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83025b = r7     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83026c = r3     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83029f = r0     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            if (r0 != r4) goto L11f
            goto L196
        L11f:
            r1 = r3
            r3 = r0
        L121:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L156
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L156
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83024a = r3
            r12.f83025b = r2
            r12.f83026c = r2
            r12.f83029f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L14e
            goto L196
        L14e:
            r20 = r3
            r3 = r0
            r0 = r20
        L153:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L156:
            if (r1 == 0) goto L15b
            r1.close()
        L15b:
            return r3
        L15c:
            r0 = move-exception
            goto L100
        L15e:
            r0 = move-exception
            goto L103
        L160:
            r5.getClass()     // Catch: java.lang.Throwable -> L169
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L169
            r0.getMessage()     // Catch: java.lang.Throwable -> L169
            throw r0     // Catch: java.lang.Throwable -> L169
        L169:
            r0 = move-exception
        L16a:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L19a
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L19a
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83024a = r0
            r12.f83025b = r2
            r12.f83026c = r2
            r12.f83029f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L197
        L196:
            return r4
        L197:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L19f
        L19a:
            if (r1 == 0) goto L19f
            r1.close()
        L19f:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object C(java.lang.Long r20, java.lang.String r21, java.lang.String r22, p150gi.c r23) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r23
            boolean r4 = r3 instanceof p474x9.E0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.E0 r4 = (p474x9.E0) r4
            int r5 = r4.f83078f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83078f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.E0 r4 = new x9.E0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83076d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83078f
            java.lang.String r13 = "POST"
            r14 = 4
            r15 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L83
            if (r5 == r7) goto L6f
            if (r5 == r6) goto L51
            if (r5 == r15) goto L4a
            if (r5 == r14) goto L41
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            java.lang.Object r0 = r12.f83073a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L184
        L4a:
            java.lang.Object r0 = r12.f83073a
            p020ai.r.b(r3)
            goto L140
        L51:
            java.lang.Object r0 = r12.f83075c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83074b
            java.lang.Object r0 = r12.f83073a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L113
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L157
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L14d
        L6f:
            java.lang.Object r0 = r12.f83075c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83074b
            java.lang.Object r2 = r12.f83073a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Le8
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r20 == 0) goto La2
            long r10 = r20.longValue()
            r16 = 0
            int r5 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r5 <= 0) goto La2
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r20.toString()
            r9.put(r5, r10)
        La2:
            if (r1 == 0) goto Lb0
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lab
            goto Lb0
        Lab:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lb0:
            if (r2 == 0) goto Lbe
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lbe:
            r3.getClass()
            r12.f83073a = r3
            java.lang.String r1 = "GET"
            r12.f83074b = r1
            java.lang.String r2 = "GET /v1/me/storefront"
            r12.f83075c = r2
            r12.f83078f = r7
            y9.k r5 = r0.f83226a
            r10 = 0
            r11 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/storefront"
            r7 = r8
            r8 = 0
            r18 = r7
            r7 = r1
            r1 = r18
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Le3
            goto L183
        Le3:
            r18 = r5
            r5 = r3
            r3 = r18
        Le8:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lf8
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            goto Lf9
        Lf4:
            r2 = r7
            goto L157
        Lf6:
            r2 = r7
            goto L14d
        Lf8:
            r8 = r1
        Lf9:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            x9.D0 r9 = new x9.D0     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r12.f83073a = r5     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r12.f83074b = r7     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r12.f83075c = r3     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r12.f83078f = r0     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            if (r0 != r4) goto L112
            goto L183
        L112:
            r2 = r7
        L113:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L143
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L143
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83073a = r0
            r12.f83074b = r1
            r12.f83075c = r1
            r12.f83078f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L140
            goto L183
        L140:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L143:
            if (r3 == 0) goto L148
            r3.close()
        L148:
            return r0
        L149:
            r0 = move-exception
            goto Lf4
        L14b:
            r0 = move-exception
            goto Lf6
        L14d:
            r5.getClass()     // Catch: java.lang.Throwable -> L156
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L156
            r0.getMessage()     // Catch: java.lang.Throwable -> L156
            throw r0     // Catch: java.lang.Throwable -> L156
        L156:
            r0 = move-exception
        L157:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L187
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L187
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83073a = r0
            r12.f83074b = r1
            r12.f83075c = r1
            r12.f83078f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L184
        L183:
            return r4
        L184:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L18c
        L187:
            if (r3 == 0) goto L18c
            r3.close()
        L18c:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object D(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.I0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.I0 r4 = (p474x9.I0) r4
            int r5 = r4.f83132f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83132f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.I0 r4 = new x9.I0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83130d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83132f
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
            java.lang.Object r0 = r12.f83127a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L197
        L4a:
            java.lang.Object r0 = r12.f83127a
            p020ai.r.b(r3)
            goto L153
        L51:
            java.lang.Object r0 = r12.f83129c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83128b
            java.lang.Object r0 = r12.f83127a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L121
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L16a
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L160
        L6e:
            java.lang.Object r0 = r12.f83129c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83128b
            java.lang.Object r2 = r12.f83127a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lf4
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/catalog/"
            java.lang.String r9 = "/charts"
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
            r12.f83127a = r3
            java.lang.String r1 = "GET"
            r12.f83128b = r1
            r12.f83129c = r9
            r12.f83132f = r7
            y9.k r0 = r0.f83226a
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
            if (r5 != r4) goto Lef
            goto L196
        Lef:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf4:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L105
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            goto L106
        L100:
            r1 = r3
            goto L16a
        L103:
            r1 = r3
            goto L160
        L105:
            r8 = r2
        L106:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            x9.H0 r9 = new x9.H0     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83127a = r5     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83128b = r7     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83129c = r3     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83132f = r0     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            if (r0 != r4) goto L11f
            goto L196
        L11f:
            r1 = r3
            r3 = r0
        L121:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L156
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L156
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83127a = r3
            r12.f83128b = r2
            r12.f83129c = r2
            r12.f83132f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L14e
            goto L196
        L14e:
            r20 = r3
            r3 = r0
            r0 = r20
        L153:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L156:
            if (r1 == 0) goto L15b
            r1.close()
        L15b:
            return r3
        L15c:
            r0 = move-exception
            goto L100
        L15e:
            r0 = move-exception
            goto L103
        L160:
            r5.getClass()     // Catch: java.lang.Throwable -> L169
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L169
            r0.getMessage()     // Catch: java.lang.Throwable -> L169
            throw r0     // Catch: java.lang.Throwable -> L169
        L169:
            r0 = move-exception
        L16a:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L19a
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L19a
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83127a = r0
            r12.f83128b = r2
            r12.f83129c = r2
            r12.f83132f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L197
        L196:
            return r4
        L197:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L19f
        L19a:
            if (r1 == 0) goto L19f
            r1.close()
        L19f:
            throw r0
    }

    public final java.lang.Object E(java.lang.Long r20, java.lang.String r21, p150gi.c r22) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            boolean r3 = r2 instanceof p474x9.C6810k0
            if (r3 == 0) goto L1a
            r3 = r2
            x9.k0 r3 = (p474x9.C6810k0) r3
            int r4 = r3.f83486f
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1a
            int r4 = r4 - r5
            r3.f83486f = r4
        L18:
            r11 = r3
            goto L20
        L1a:
            x9.k0 r3 = new x9.k0
            r3.<init>(r0, r2)
            goto L18
        L20:
            java.lang.Object r2 = r11.f83484d
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r11.f83486f
            java.lang.String r12 = "POST"
            r13 = 4
            r14 = 3
            r15 = 2
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L7e
            if (r4 == r5) goto L6d
            if (r4 == r15) goto L4f
            if (r4 == r14) goto L48
            if (r4 == r13) goto L3f
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r11.f83481a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r2)
            goto L167
        L48:
            java.lang.Object r0 = r11.f83481a
            p020ai.r.b(r2)
            goto L125
        L4f:
            java.lang.Object r0 = r11.f83483c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r4 = r11.f83482b
            java.lang.Object r0 = r11.f83481a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r2)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L68
            r0 = r2
            r2 = r1
            r1 = r6
            goto Lf8
        L63:
            r0 = move-exception
            r2 = r1
            r1 = r6
            goto L13a
        L68:
            r0 = move-exception
            r2 = r1
            r1 = r6
            goto L131
        L6d:
            java.lang.Object r0 = r11.f83483c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r11.f83482b
            java.lang.Object r4 = r11.f83481a
            x9.d1 r4 = (p474x9.C6790d1) r4
            p020ai.r.b(r2)
            r5 = r4
            r4 = r1
            r1 = r6
            goto Ld2
        L7e:
            p020ai.r.b(r2)
            x9.d1 r2 = p474x9.C6790d1.f83404a
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
            if (r20 == 0) goto L9d
            long r9 = r20.longValue()
            r16 = 0
            int r4 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r4 <= 0) goto L9d
            java.lang.String r4 = "X-Dsid"
            java.lang.String r7 = r20.toString()
            r8.put(r4, r7)
        L9d:
            if (r1 == 0) goto Lab
            boolean r4 = Gj.A.Q(r1)
            if (r4 == 0) goto La6
            goto Lab
        La6:
            java.lang.String r4 = "User-Agent"
            r8.put(r4, r1)
        Lab:
            r2.getClass()
            r11.f83481a = r2
            r1 = r6
            java.lang.String r6 = "GET"
            r11.f83482b = r6
            java.lang.String r4 = "GET https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/getMusicSDKAuthorizationsSrv"
            r11.f83483c = r4
            r11.f83486f = r5
            y9.k r0 = r0.f83226a
            r9 = 0
            r10 = 0
            java.lang.String r5 = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/getMusicSDKAuthorizationsSrv"
            r7 = 1
            r18 = r4
            r4 = r0
            r0 = r18
            java.lang.Object r4 = r4.a(r5, r6, r7, r8, r9, r10, r11)
            if (r4 != r3) goto Lcf
            goto L166
        Lcf:
            r5 = r2
            r2 = r4
            r4 = r6
        Ld2:
            jk.D r2 = (jk.D) r2
            if (r2 == 0) goto Ldf
            int r6 = r2.f61296d     // Catch: java.lang.Throwable -> L12e java.lang.Exception -> L130
            java.lang.Integer r7 = new java.lang.Integer     // Catch: java.lang.Throwable -> L12e java.lang.Exception -> L130
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L12e java.lang.Exception -> L130
            r6 = r7
            goto Le0
        Ldf:
            r6 = r1
        Le0:
            Xj.c r7 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L12e java.lang.Exception -> L130
            Xj.b r7 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L12e java.lang.Exception -> L130
            x9.j0 r8 = new x9.j0     // Catch: java.lang.Throwable -> L12e java.lang.Exception -> L130
            r8.<init>(r2, r0, r6, r1)     // Catch: java.lang.Throwable -> L12e java.lang.Exception -> L130
            r11.f83481a = r5     // Catch: java.lang.Throwable -> L12e java.lang.Exception -> L130
            r11.f83482b = r4     // Catch: java.lang.Throwable -> L12e java.lang.Exception -> L130
            r11.f83483c = r2     // Catch: java.lang.Throwable -> L12e java.lang.Exception -> L130
            r11.f83486f = r15     // Catch: java.lang.Throwable -> L12e java.lang.Exception -> L130
            java.lang.Object r0 = Nj.C1699g.f(r7, r8, r11)     // Catch: java.lang.Throwable -> L12e java.lang.Exception -> L130
            if (r0 != r3) goto Lf8
            goto L166
        Lf8:
            boolean r4 = r12.equals(r4)
            if (r4 == 0) goto L128
            android.os.Looper r4 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r4 != r6) goto L128
            r5.getClass()
            x9.d1 r4 = p474x9.C6790d1.f83404a
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r2, r1)
            r11.f83481a = r0
            r11.f83482b = r1
            r11.f83483c = r1
            r11.f83486f = r14
            java.lang.Object r2 = Nj.C1699g.f(r4, r5, r11)
            if (r2 != r3) goto L125
            goto L166
        L125:
            kotlin.Unit r2 = (kotlin.Unit) r2
            return r0
        L128:
            if (r2 == 0) goto L12d
            r2.close()
        L12d:
            return r0
        L12e:
            r0 = move-exception
            goto L13a
        L130:
            r0 = move-exception
        L131:
            r5.getClass()     // Catch: java.lang.Throwable -> L12e
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L12e
            r0.getMessage()     // Catch: java.lang.Throwable -> L12e
            throw r0     // Catch: java.lang.Throwable -> L12e
        L13a:
            boolean r4 = r12.equals(r4)
            if (r4 == 0) goto L16a
            android.os.Looper r4 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r4 != r6) goto L16a
            r5.getClass()
            x9.d1 r4 = p474x9.C6790d1.f83404a
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r2, r1)
            r11.f83481a = r0
            r11.f83482b = r1
            r11.f83483c = r1
            r11.f83486f = r13
            java.lang.Object r2 = Nj.C1699g.f(r4, r5, r11)
            if (r2 != r3) goto L167
        L166:
            return r3
        L167:
            kotlin.Unit r2 = (kotlin.Unit) r2
            goto L16f
        L16a:
            if (r2 == 0) goto L16f
            r2.close()
        L16f:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object a(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.P
            if (r4 == 0) goto L1c
            r4 = r3
            x9.P r4 = (p474x9.P) r4
            int r5 = r4.f83225f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83225f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.P r4 = new x9.P
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83223d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83225f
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
            java.lang.Object r0 = r12.f83220a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L199
        L4a:
            java.lang.Object r0 = r12.f83220a
            p020ai.r.b(r3)
            goto L155
        L51:
            java.lang.Object r0 = r12.f83222c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83221b
            java.lang.Object r0 = r12.f83220a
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
            java.lang.Object r0 = r12.f83222c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83221b
            java.lang.Object r2 = r12.f83220a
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
            java.lang.String r9 = "/apple-curators/"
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
            r12.f83220a = r3
            java.lang.String r1 = "GET"
            r12.f83221b = r1
            r12.f83222c = r9
            r12.f83225f = r7
            y9.k r0 = r0.f83226a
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
            x9.O r9 = new x9.O     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83220a = r5     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83221b = r7     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83222c = r3     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83225f = r0     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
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
            r12.f83220a = r3
            r12.f83221b = r2
            r12.f83222c = r2
            r12.f83225f = r15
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
            r12.f83220a = r0
            r12.f83221b = r2
            r12.f83222c = r2
            r12.f83225f = r14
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

    @Override // p495y9.i
    public final java.lang.Object b(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.N
            if (r4 == 0) goto L1c
            r4 = r3
            x9.N r4 = (p474x9.N) r4
            int r5 = r4.f83198f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83198f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.N r4 = new x9.N
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83196d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83198f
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
            java.lang.Object r0 = r12.f83193a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L197
        L4a:
            java.lang.Object r0 = r12.f83193a
            p020ai.r.b(r3)
            goto L153
        L51:
            java.lang.Object r0 = r12.f83195c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83194b
            java.lang.Object r0 = r12.f83193a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L121
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L16a
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L160
        L6e:
            java.lang.Object r0 = r12.f83195c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83194b
            java.lang.Object r2 = r12.f83193a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lf4
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/catalog/"
            java.lang.String r9 = "/genres"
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
            r12.f83193a = r3
            java.lang.String r1 = "GET"
            r12.f83194b = r1
            r12.f83195c = r9
            r12.f83198f = r7
            y9.k r0 = r0.f83226a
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
            if (r5 != r4) goto Lef
            goto L196
        Lef:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf4:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L105
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            goto L106
        L100:
            r1 = r3
            goto L16a
        L103:
            r1 = r3
            goto L160
        L105:
            r8 = r2
        L106:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            x9.M r9 = new x9.M     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83193a = r5     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83194b = r7     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83195c = r3     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83198f = r0     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            if (r0 != r4) goto L11f
            goto L196
        L11f:
            r1 = r3
            r3 = r0
        L121:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L156
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L156
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83193a = r3
            r12.f83194b = r2
            r12.f83195c = r2
            r12.f83198f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L14e
            goto L196
        L14e:
            r20 = r3
            r3 = r0
            r0 = r20
        L153:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L156:
            if (r1 == 0) goto L15b
            r1.close()
        L15b:
            return r3
        L15c:
            r0 = move-exception
            goto L100
        L15e:
            r0 = move-exception
            goto L103
        L160:
            r5.getClass()     // Catch: java.lang.Throwable -> L169
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L169
            r0.getMessage()     // Catch: java.lang.Throwable -> L169
            throw r0     // Catch: java.lang.Throwable -> L169
        L169:
            r0 = move-exception
        L16a:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L19a
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L19a
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83193a = r0
            r12.f83194b = r2
            r12.f83195c = r2
            r12.f83198f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L197
        L196:
            return r4
        L197:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L19f
        L19a:
            if (r1 == 0) goto L19f
            r1.close()
        L19f:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object c(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.util.LinkedHashMap r21, p150gi.c r22) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r22
            boolean r4 = r3 instanceof p474x9.C6798g0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.g0 r4 = (p474x9.C6798g0) r4
            int r5 = r4.f83434f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83434f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.g0 r4 = new x9.g0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83432d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83434f
            java.lang.String r13 = "POST"
            r14 = 4
            r15 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L81
            if (r5 == r7) goto L6e
            if (r5 == r6) goto L51
            if (r5 == r15) goto L4a
            if (r5 == r14) goto L41
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            java.lang.Object r0 = r12.f83429a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L179
        L4a:
            java.lang.Object r0 = r12.f83429a
            p020ai.r.b(r3)
            goto L135
        L51:
            java.lang.Object r0 = r12.f83431c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83430b
            java.lang.Object r0 = r12.f83429a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L103
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L14c
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L142
        L6e:
            java.lang.Object r0 = r12.f83431c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83430b
            java.lang.Object r2 = r12.f83429a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Ld6
        L81:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "GET "
            r9 = r20
            java.lang.String r5 = A.b.e(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r1 == 0) goto La1
            boolean r10 = Gj.A.Q(r1)
            if (r10 == 0) goto L9c
            goto La1
        L9c:
            java.lang.String r10 = "User-Agent"
            r9.put(r10, r1)
        La1:
            if (r2 == 0) goto Laf
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Laa
            goto Laf
        Laa:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Laf:
            r3.getClass()
            r12.f83429a = r3
            java.lang.String r1 = "GET"
            r12.f83430b = r1
            r12.f83431c = r5
            r12.f83434f = r7
            y9.k r0 = r0.f83226a
            r2 = r8
            r8 = 1
            r11 = 0
            r10 = r21
            r7 = r1
            r1 = r5
            r5 = r0
            r0 = r6
            r6 = r20
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Ld1
            goto L178
        Ld1:
            r16 = r5
            r5 = r3
            r3 = r16
        Ld6:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Le7
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L140
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L140
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L140
            goto Le8
        Le2:
            r1 = r3
            goto L14c
        Le5:
            r1 = r3
            goto L142
        Le7:
            r8 = r2
        Le8:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L140
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L140
            x9.f0 r9 = new x9.f0     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L140
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L140
            r12.f83429a = r5     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L140
            r12.f83430b = r7     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L140
            r12.f83431c = r3     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L140
            r12.f83434f = r0     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L140
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L140
            if (r0 != r4) goto L101
            goto L178
        L101:
            r1 = r3
            r3 = r0
        L103:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L138
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L138
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83429a = r3
            r12.f83430b = r2
            r12.f83431c = r2
            r12.f83434f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L130
            goto L178
        L130:
            r16 = r3
            r3 = r0
            r0 = r16
        L135:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L138:
            if (r1 == 0) goto L13d
            r1.close()
        L13d:
            return r3
        L13e:
            r0 = move-exception
            goto Le2
        L140:
            r0 = move-exception
            goto Le5
        L142:
            r5.getClass()     // Catch: java.lang.Throwable -> L14b
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L14b
            r0.getMessage()     // Catch: java.lang.Throwable -> L14b
            throw r0     // Catch: java.lang.Throwable -> L14b
        L14b:
            r0 = move-exception
        L14c:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L17c
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L17c
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83429a = r0
            r12.f83430b = r2
            r12.f83431c = r2
            r12.f83434f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L179
        L178:
            return r4
        L179:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L181
        L17c:
            if (r1 == 0) goto L181
            r1.close()
        L181:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object d(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.util.LinkedHashMap r23, p150gi.c r24) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r24
            boolean r4 = r3 instanceof p474x9.C6833s0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.s0 r4 = (p474x9.C6833s0) r4
            int r5 = r4.f83589f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83589f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.s0 r4 = new x9.s0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83587d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83589f
            java.lang.String r13 = "POST"
            r14 = 4
            r15 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L83
            if (r5 == r7) goto L6f
            if (r5 == r6) goto L51
            if (r5 == r15) goto L4a
            if (r5 == r14) goto L41
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            java.lang.Object r0 = r12.f83584a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L183
        L4a:
            java.lang.Object r0 = r12.f83584a
            p020ai.r.b(r3)
            goto L13f
        L51:
            java.lang.Object r0 = r12.f83586c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83585b
            java.lang.Object r0 = r12.f83584a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L112
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L156
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L14c
        L6f:
            java.lang.Object r0 = r12.f83586c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83585b
            java.lang.Object r2 = r12.f83584a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Le7
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r20 == 0) goto La2
            long r10 = r20.longValue()
            r16 = 0
            int r5 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r5 <= 0) goto La2
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r20.toString()
            r9.put(r5, r10)
        La2:
            if (r1 == 0) goto Lb0
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lab
            goto Lb0
        Lab:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lb0:
            if (r2 == 0) goto Lbe
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lbe:
            r3.getClass()
            r12.f83584a = r3
            java.lang.String r1 = "GET"
            r12.f83585b = r1
            java.lang.String r2 = "GET /v1/play/assets"
            r12.f83586c = r2
            r12.f83589f = r7
            y9.k r5 = r0.f83226a
            r7 = r8
            r8 = 0
            r11 = 0
            r0 = r6
            java.lang.String r6 = "/v1/play/assets"
            r10 = r7
            r7 = r1
            r1 = r10
            r10 = r23
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Le2
            goto L182
        Le2:
            r18 = r5
            r5 = r3
            r3 = r18
        Le7:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lf7
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            goto Lf8
        Lf3:
            r2 = r7
            goto L156
        Lf5:
            r2 = r7
            goto L14c
        Lf7:
            r8 = r1
        Lf8:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            x9.r0 r9 = new x9.r0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83584a = r5     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83585b = r7     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83586c = r3     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83589f = r0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            if (r0 != r4) goto L111
            goto L182
        L111:
            r2 = r7
        L112:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L142
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L142
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83584a = r0
            r12.f83585b = r1
            r12.f83586c = r1
            r12.f83589f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L13f
            goto L182
        L13f:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L142:
            if (r3 == 0) goto L147
            r3.close()
        L147:
            return r0
        L148:
            r0 = move-exception
            goto Lf3
        L14a:
            r0 = move-exception
            goto Lf5
        L14c:
            r5.getClass()     // Catch: java.lang.Throwable -> L155
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L155
            r0.getMessage()     // Catch: java.lang.Throwable -> L155
            throw r0     // Catch: java.lang.Throwable -> L155
        L155:
            r0 = move-exception
        L156:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L186
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L186
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83584a = r0
            r12.f83585b = r1
            r12.f83586c = r1
            r12.f83589f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L183
        L182:
            return r4
        L183:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L18b
        L186:
            if (r3 == 0) goto L18b
            r3.close()
        L18b:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object e(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, p150gi.c r24) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r24
            boolean r4 = r3 instanceof p474x9.L
            if (r4 == 0) goto L1c
            r4 = r3
            x9.L r4 = (p474x9.L) r4
            int r5 = r4.f83171f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83171f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.L r4 = new x9.L
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83169d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83171f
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
            java.lang.Object r0 = r12.f83166a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L18e
        L4a:
            java.lang.Object r0 = r12.f83166a
            p020ai.r.b(r3)
            goto L14a
        L51:
            java.lang.Object r0 = r12.f83168c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83167b
            java.lang.Object r0 = r12.f83166a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L118
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L161
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L157
        L6e:
            java.lang.Object r0 = r12.f83168c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83167b
            java.lang.Object r2 = r12.f83166a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Leb
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "GET "
            r9 = r23
            java.lang.String r5 = A.b.e(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r20 == 0) goto La9
            long r10 = r20.longValue()
            r16 = 0
            int r10 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r10 <= 0) goto La9
            java.lang.String r10 = "X-Dsid"
            java.lang.String r11 = r20.toString()
            r9.put(r10, r11)
        La9:
            if (r1 == 0) goto Lb7
            boolean r10 = Gj.A.Q(r1)
            if (r10 == 0) goto Lb2
            goto Lb7
        Lb2:
            java.lang.String r10 = "User-Agent"
            r9.put(r10, r1)
        Lb7:
            if (r2 == 0) goto Lc5
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc0
            goto Lc5
        Lc0:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lc5:
            r3.getClass()
            r12.f83166a = r3
            java.lang.String r1 = "GET"
            r12.f83167b = r1
            r12.f83168c = r5
            r12.f83171f = r7
            y9.k r0 = r0.f83226a
            r10 = 0
            r11 = 0
            r2 = r8
            r8 = 1
            r7 = r1
            r1 = r5
            r5 = r0
            r0 = r6
            r6 = r23
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Le6
            goto L18d
        Le6:
            r18 = r5
            r5 = r3
            r3 = r18
        Leb:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lfc
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            goto Lfd
        Lf7:
            r1 = r3
            goto L161
        Lfa:
            r1 = r3
            goto L157
        Lfc:
            r8 = r2
        Lfd:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            x9.K r9 = new x9.K     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            r12.f83166a = r5     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            r12.f83167b = r7     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            r12.f83168c = r3     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            r12.f83171f = r0     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            if (r0 != r4) goto L116
            goto L18d
        L116:
            r1 = r3
            r3 = r0
        L118:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L14d
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L14d
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83166a = r3
            r12.f83167b = r2
            r12.f83168c = r2
            r12.f83171f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L145
            goto L18d
        L145:
            r18 = r3
            r3 = r0
            r0 = r18
        L14a:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L14d:
            if (r1 == 0) goto L152
            r1.close()
        L152:
            return r3
        L153:
            r0 = move-exception
            goto Lf7
        L155:
            r0 = move-exception
            goto Lfa
        L157:
            r5.getClass()     // Catch: java.lang.Throwable -> L160
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L160
            r0.getMessage()     // Catch: java.lang.Throwable -> L160
            throw r0     // Catch: java.lang.Throwable -> L160
        L160:
            r0 = move-exception
        L161:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L191
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L191
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83166a = r0
            r12.f83167b = r2
            r12.f83168c = r2
            r12.f83171f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L18e
        L18d:
            return r4
        L18e:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L196
        L191:
            if (r1 == 0) goto L196
            r1.close()
        L196:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object f(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, p150gi.c r25) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r25
            boolean r4 = r3 instanceof p474x9.S
            if (r4 == 0) goto L1c
            r4 = r3
            x9.S r4 = (p474x9.S) r4
            int r5 = r4.f83256f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83256f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.S r4 = new x9.S
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83254d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83256f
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
            java.lang.Object r0 = r12.f83251a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L198
        L4a:
            java.lang.Object r0 = r12.f83251a
            p020ai.r.b(r3)
            goto L154
        L51:
            java.lang.Object r0 = r12.f83253c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83252b
            java.lang.Object r0 = r12.f83251a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L122
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L16b
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L161
        L6e:
            java.lang.Object r0 = r12.f83253c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83252b
            java.lang.Object r2 = r12.f83251a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lf5
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/catalog/"
            java.lang.String r9 = "/artists/"
            java.lang.String r10 = "/default-playable-content"
            r11 = r23
            r6 = r24
            java.lang.String r6 = J3.C1344j.e(r5, r11, r9, r6, r10)
            java.lang.String r5 = "GET "
            java.lang.String r5 = A.b.e(r5, r6)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r20 == 0) goto Lb5
            long r10 = r20.longValue()
            r16 = 0
            int r10 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r10 <= 0) goto Lb5
            java.lang.String r10 = "X-Dsid"
            java.lang.String r11 = r20.toString()
            r9.put(r10, r11)
        Lb5:
            if (r1 == 0) goto Lc3
            boolean r10 = Gj.A.Q(r1)
            if (r10 == 0) goto Lbe
            goto Lc3
        Lbe:
            java.lang.String r10 = "User-Agent"
            r9.put(r10, r1)
        Lc3:
            if (r2 == 0) goto Ld1
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lcc
            goto Ld1
        Lcc:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Ld1:
            r3.getClass()
            r12.f83251a = r3
            java.lang.String r1 = "GET"
            r12.f83252b = r1
            r12.f83253c = r5
            r12.f83256f = r7
            y9.k r0 = r0.f83226a
            r10 = 0
            r11 = 0
            r2 = r8
            r8 = 0
            r7 = r1
            r1 = r5
            r5 = r0
            r0 = 2
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Lf0
            goto L197
        Lf0:
            r18 = r5
            r5 = r3
            r3 = r18
        Lf5:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L106
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            goto L107
        L101:
            r1 = r3
            goto L16b
        L104:
            r1 = r3
            goto L161
        L106:
            r8 = r2
        L107:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            x9.Q r9 = new x9.Q     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            r12.f83251a = r5     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            r12.f83252b = r7     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            r12.f83253c = r3     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            r12.f83256f = r0     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            if (r0 != r4) goto L120
            goto L197
        L120:
            r1 = r3
            r3 = r0
        L122:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L157
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L157
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83251a = r3
            r12.f83252b = r2
            r12.f83253c = r2
            r12.f83256f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L14f
            goto L197
        L14f:
            r18 = r3
            r3 = r0
            r0 = r18
        L154:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L157:
            if (r1 == 0) goto L15c
            r1.close()
        L15c:
            return r3
        L15d:
            r0 = move-exception
            goto L101
        L15f:
            r0 = move-exception
            goto L104
        L161:
            r5.getClass()     // Catch: java.lang.Throwable -> L16a
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L16a
            r0.getMessage()     // Catch: java.lang.Throwable -> L16a
            throw r0     // Catch: java.lang.Throwable -> L16a
        L16a:
            r0 = move-exception
        L16b:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L19b
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L19b
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83251a = r0
            r12.f83252b = r2
            r12.f83253c = r2
            r12.f83256f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L198
        L197:
            return r4
        L198:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1a0
        L19b:
            if (r1 == 0) goto L1a0
            r1.close()
        L1a0:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object g(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.C6792e0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.e0 r4 = (p474x9.C6792e0) r4
            int r5 = r4.f83412f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83412f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.e0 r4 = new x9.e0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83410d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83412f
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
            java.lang.Object r0 = r12.f83407a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L195
        L4a:
            java.lang.Object r0 = r12.f83407a
            p020ai.r.b(r3)
            goto L151
        L51:
            java.lang.Object r0 = r12.f83409c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83408b
            java.lang.Object r0 = r12.f83407a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L11f
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L168
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L15e
        L6e:
            java.lang.Object r0 = r12.f83409c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83408b
            java.lang.Object r2 = r12.f83407a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lf2
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/catalog/"
            r9 = r25
            java.lang.String r5 = A.b.e(r5, r9)
            java.lang.String r9 = "GET "
            java.lang.String r9 = A.b.e(r9, r5)
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            if (r22 == 0) goto Laf
            long r16 = r22.longValue()
            r18 = 0
            int r11 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r11 <= 0) goto Laf
            java.lang.String r11 = "X-Dsid"
            java.lang.String r6 = r22.toString()
            r10.put(r11, r6)
        Laf:
            if (r1 == 0) goto Lbd
            boolean r6 = Gj.A.Q(r1)
            if (r6 == 0) goto Lb8
            goto Lbd
        Lb8:
            java.lang.String r6 = "User-Agent"
            r10.put(r6, r1)
        Lbd:
            if (r2 == 0) goto Lcb
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc6
            goto Lcb
        Lc6:
            java.lang.String r1 = "Authorization"
            r10.put(r1, r2)
        Lcb:
            r3.getClass()
            r12.f83407a = r3
            java.lang.String r1 = "GET"
            r12.f83408b = r1
            r12.f83409c = r9
            r12.f83412f = r7
            y9.k r0 = r0.f83226a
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
            if (r5 != r4) goto Led
            goto L194
        Led:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf2:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L103
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            goto L104
        Lfe:
            r1 = r3
            goto L168
        L101:
            r1 = r3
            goto L15e
        L103:
            r8 = r2
        L104:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            x9.d0 r9 = new x9.d0     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83407a = r5     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83408b = r7     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83409c = r3     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83412f = r0     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            if (r0 != r4) goto L11d
            goto L194
        L11d:
            r1 = r3
            r3 = r0
        L11f:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L154
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L154
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83407a = r3
            r12.f83408b = r2
            r12.f83409c = r2
            r12.f83412f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L14c
            goto L194
        L14c:
            r20 = r3
            r3 = r0
            r0 = r20
        L151:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L154:
            if (r1 == 0) goto L159
            r1.close()
        L159:
            return r3
        L15a:
            r0 = move-exception
            goto Lfe
        L15c:
            r0 = move-exception
            goto L101
        L15e:
            r5.getClass()     // Catch: java.lang.Throwable -> L167
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L167
            r0.getMessage()     // Catch: java.lang.Throwable -> L167
            throw r0     // Catch: java.lang.Throwable -> L167
        L167:
            r0 = move-exception
        L168:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L198
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L198
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83407a = r0
            r12.f83408b = r2
            r12.f83409c = r2
            r12.f83412f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L195
        L194:
            return r4
        L195:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L19d
        L198:
            if (r1 == 0) goto L19d
            r1.close()
        L19d:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object h(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, jk.C r26, p042bi.y r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.H
            if (r4 == 0) goto L1c
            r4 = r3
            x9.H r4 = (p474x9.H) r4
            int r5 = r4.f83117f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83117f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.H r4 = new x9.H
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83115d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83117f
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
            java.lang.Object r0 = r12.f83112a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L196
        L4a:
            java.lang.Object r0 = r12.f83112a
            p020ai.r.b(r3)
            goto L152
        L51:
            java.lang.Object r0 = r12.f83114c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83113b
            java.lang.Object r0 = r12.f83112a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L120
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L169
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L15f
        L6e:
            java.lang.Object r0 = r12.f83114c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83113b
            java.lang.Object r2 = r12.f83112a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lf3
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/me/stations/change-station/"
            r9 = r25
            java.lang.String r5 = A.b.e(r5, r9)
            java.lang.String r9 = "POST "
            java.lang.String r9 = A.b.e(r9, r5)
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            if (r22 == 0) goto Laf
            long r16 = r22.longValue()
            r18 = 0
            int r11 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r11 <= 0) goto Laf
            java.lang.String r11 = "X-Dsid"
            java.lang.String r6 = r22.toString()
            r10.put(r11, r6)
        Laf:
            if (r1 == 0) goto Lbd
            boolean r6 = Gj.A.Q(r1)
            if (r6 == 0) goto Lb8
            goto Lbd
        Lb8:
            java.lang.String r6 = "User-Agent"
            r10.put(r6, r1)
        Lbd:
            if (r2 == 0) goto Lcb
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc6
            goto Lcb
        Lc6:
            java.lang.String r1 = "Authorization"
            r10.put(r1, r2)
        Lcb:
            r3.getClass()
            r12.f83112a = r3
            java.lang.String r1 = "POST"
            r12.f83113b = r1
            r12.f83114c = r9
            r12.f83117f = r7
            y9.k r0 = r0.f83226a
            r2 = r8
            r8 = 0
            r11 = r26
            r7 = r1
            r6 = r5
            r1 = r9
            r9 = r10
            r10 = r27
            r5 = r0
            r0 = 2
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Lee
            goto L195
        Lee:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf3:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L104
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            goto L105
        Lff:
            r1 = r3
            goto L169
        L102:
            r1 = r3
            goto L15f
        L104:
            r8 = r2
        L105:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            x9.G r9 = new x9.G     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            r12.f83112a = r5     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            r12.f83113b = r7     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            r12.f83114c = r3     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            r12.f83117f = r0     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            if (r0 != r4) goto L11e
            goto L195
        L11e:
            r1 = r3
            r3 = r0
        L120:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L155
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L155
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83112a = r3
            r12.f83113b = r2
            r12.f83114c = r2
            r12.f83117f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L14d
            goto L195
        L14d:
            r20 = r3
            r3 = r0
            r0 = r20
        L152:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L155:
            if (r1 == 0) goto L15a
            r1.close()
        L15a:
            return r3
        L15b:
            r0 = move-exception
            goto Lff
        L15d:
            r0 = move-exception
            goto L102
        L15f:
            r5.getClass()     // Catch: java.lang.Throwable -> L168
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L168
            r0.getMessage()     // Catch: java.lang.Throwable -> L168
            throw r0     // Catch: java.lang.Throwable -> L168
        L168:
            r0 = move-exception
        L169:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L199
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L199
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83112a = r0
            r12.f83113b = r2
            r12.f83114c = r2
            r12.f83117f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L196
        L195:
            return r4
        L196:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L19e
        L199:
            if (r1 == 0) goto L19e
            r1.close()
        L19e:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object i(java.lang.Long r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = r20
            r3 = r23
            r4 = r25
            r5 = r28
            boolean r6 = r5 instanceof p474x9.C6828q0
            if (r6 == 0) goto L1f
            r6 = r5
            x9.q0 r6 = (p474x9.C6828q0) r6
            int r7 = r6.f83562f
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = r7 & r8
            if (r9 == 0) goto L1f
            int r7 = r7 - r8
            r6.f83562f = r7
            goto L24
        L1f:
            x9.q0 r6 = new x9.q0
            r6.<init>(r0, r5)
        L24:
            java.lang.Object r5 = r6.f83560d
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r8 = r6.f83562f
            java.lang.String r9 = "POST"
            r10 = 4
            r11 = 3
            r12 = 2
            r13 = 1
            if (r8 == 0) goto L7a
            if (r8 == r13) goto L69
            if (r8 == r12) goto L52
            if (r8 == r11) goto L4b
            if (r8 == r10) goto L42
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L42:
            java.lang.Object r0 = r6.f83557a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r5)
            goto L1d1
        L4b:
            java.lang.Object r0 = r6.f83557a
            p020ai.r.b(r5)
            goto L190
        L52:
            java.lang.Object r0 = r6.f83559c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r6.f83558b
            java.lang.Object r0 = r6.f83557a
            r3 = r0
            x9.d1 r3 = (p474x9.C6790d1) r3
            p020ai.r.b(r5)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            goto L15c
        L63:
            r0 = move-exception
            goto L1a2
        L66:
            r0 = move-exception
            goto L199
        L69:
            java.lang.Object r0 = r6.f83559c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r6.f83558b
            java.lang.Object r2 = r6.f83557a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r5)
            r3 = r2
            r2 = r1
            goto L133
        L7a:
            p020ai.r.b(r5)
            java.util.LinkedHashMap r5 = p042bi.H.B(r27)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r15 = "action"
            java.lang.String r10 = "generate-url"
            r8.<init>(r15, r10)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r15 = "assetKind"
            r11 = r22
            r10.<init>(r15, r11)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r15 = "backgroundColorScheme"
            r12 = r24
            r11.<init>(r15, r12)
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r15 = "colorTheme"
            r14 = r26
            r12.<init>(r15, r14)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r8, r10, r11, r12}
            java.util.Map r8 = p042bi.H.s(r8)
            r5.putAll(r8)
            if (r3 == 0) goto Lb7
            java.lang.String r8 = "value"
            r5.put(r8, r3)
        Lb7:
            if (r4 == 0) goto Lbe
            java.lang.String r3 = "priorYearBackgroundColorScheme"
            r5.put(r3, r4)
        Lbe:
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r4 = "/v1/me/music-summaries/"
            java.lang.String r8 = "/share-asset"
            r10 = r21
            java.lang.String r4 = F9.j.c(r4, r10, r8)
            java.lang.String r8 = "GET "
            java.lang.String r8 = A.b.e(r8, r4)
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            if (r18 == 0) goto Lea
            long r11 = r18.longValue()
            r14 = 0
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r11 <= 0) goto Lea
            java.lang.String r11 = "X-Dsid"
            java.lang.String r12 = r18.toString()
            r10.put(r11, r12)
        Lea:
            if (r1 == 0) goto Lf8
            boolean r11 = Gj.A.Q(r1)
            if (r11 == 0) goto Lf3
            goto Lf8
        Lf3:
            java.lang.String r11 = "User-Agent"
            r10.put(r11, r1)
        Lf8:
            if (r2 == 0) goto L106
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto L101
            goto L106
        L101:
            java.lang.String r1 = "Authorization"
            r10.put(r1, r2)
        L106:
            r3.getClass()
            r6.f83557a = r3
            java.lang.String r1 = "GET"
            r6.f83558b = r1
            r6.f83559c = r8
            r6.f83562f = r13
            y9.k r0 = r0.f83226a
            r2 = 0
            r11 = 0
            r17 = r0
            r19 = r1
            r20 = r2
            r18 = r4
            r22 = r5
            r24 = r6
            r21 = r10
            r23 = r11
            java.lang.Object r5 = r17.a(r18, r19, r20, r21, r22, r23, r24)
            r0 = r19
            if (r5 != r7) goto L131
            goto L1d0
        L131:
            r2 = r0
            r0 = r8
        L133:
            r1 = r5
            jk.D r1 = (jk.D) r1
            if (r1 == 0) goto L140
            int r4 = r1.f61296d     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            java.lang.Integer r5 = new java.lang.Integer     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            goto L141
        L140:
            r5 = 0
        L141:
            Xj.c r4 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            Xj.b r4 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            x9.p0 r8 = new x9.p0     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            r10 = 0
            r8.<init>(r1, r0, r5, r10)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            r6.f83557a = r3     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            r6.f83558b = r2     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            r6.f83559c = r1     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            r0 = 2
            r6.f83562f = r0     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            java.lang.Object r5 = Nj.C1699g.f(r4, r8, r6)     // Catch: java.lang.Throwable -> L63 java.lang.Exception -> L66
            if (r5 != r7) goto L15c
            goto L1d0
        L15c:
            boolean r0 = r9.equals(r2)
            if (r0 == 0) goto L193
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            if (r0 != r2) goto L193
            r3.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r2 = new x9.e1
            r10 = 0
            r2.<init>(r1, r10)
            r6.f83557a = r5
            r6.f83558b = r10
            r6.f83559c = r10
            r1 = 3
            r6.f83562f = r1
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r6)
            if (r0 != r7) goto L18b
            goto L1d0
        L18b:
            r16 = r5
            r5 = r0
            r0 = r16
        L190:
            kotlin.Unit r5 = (kotlin.Unit) r5
            return r0
        L193:
            if (r1 == 0) goto L198
            r1.close()
        L198:
            return r5
        L199:
            r3.getClass()     // Catch: java.lang.Throwable -> L63
            x9.d1 r4 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L63
            r0.getMessage()     // Catch: java.lang.Throwable -> L63
            throw r0     // Catch: java.lang.Throwable -> L63
        L1a2:
            boolean r2 = r9.equals(r2)
            if (r2 == 0) goto L1d4
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r2 != r4) goto L1d4
            r3.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r3 = new x9.e1
            r10 = 0
            r3.<init>(r1, r10)
            r6.f83557a = r0
            r6.f83558b = r10
            r6.f83559c = r10
            r1 = 4
            r6.f83562f = r1
            java.lang.Object r5 = Nj.C1699g.f(r2, r3, r6)
            if (r5 != r7) goto L1d1
        L1d0:
            return r7
        L1d1:
            kotlin.Unit r5 = (kotlin.Unit) r5
            goto L1d9
        L1d4:
            if (r1 == 0) goto L1d9
            r1.close()
        L1d9:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object j(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, p150gi.c r24) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r24
            boolean r4 = r3 instanceof p474x9.M0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.M0 r4 = (p474x9.M0) r4
            int r5 = r4.f83186f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83186f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.M0 r4 = new x9.M0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83184d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83186f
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
            java.lang.Object r0 = r12.f83181a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L18e
        L4a:
            java.lang.Object r0 = r12.f83181a
            p020ai.r.b(r3)
            goto L14a
        L51:
            java.lang.Object r0 = r12.f83183c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83182b
            java.lang.Object r0 = r12.f83181a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L118
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L161
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L157
        L6e:
            java.lang.Object r0 = r12.f83183c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83182b
            java.lang.Object r2 = r12.f83181a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Leb
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "GET "
            r9 = r23
            java.lang.String r5 = A.b.e(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r20 == 0) goto La9
            long r10 = r20.longValue()
            r16 = 0
            int r10 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r10 <= 0) goto La9
            java.lang.String r10 = "X-Dsid"
            java.lang.String r11 = r20.toString()
            r9.put(r10, r11)
        La9:
            if (r1 == 0) goto Lb7
            boolean r10 = Gj.A.Q(r1)
            if (r10 == 0) goto Lb2
            goto Lb7
        Lb2:
            java.lang.String r10 = "User-Agent"
            r9.put(r10, r1)
        Lb7:
            if (r2 == 0) goto Lc5
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc0
            goto Lc5
        Lc0:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lc5:
            r3.getClass()
            r12.f83181a = r3
            java.lang.String r1 = "GET"
            r12.f83182b = r1
            r12.f83183c = r5
            r12.f83186f = r7
            y9.k r0 = r0.f83226a
            r10 = 0
            r11 = 0
            r2 = r8
            r8 = 1
            r7 = r1
            r1 = r5
            r5 = r0
            r0 = r6
            r6 = r23
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Le6
            goto L18d
        Le6:
            r18 = r5
            r5 = r3
            r3 = r18
        Leb:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lfc
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            goto Lfd
        Lf7:
            r1 = r3
            goto L161
        Lfa:
            r1 = r3
            goto L157
        Lfc:
            r8 = r2
        Lfd:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            x9.L0 r9 = new x9.L0     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            r12.f83181a = r5     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            r12.f83182b = r7     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            r12.f83183c = r3     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            r12.f83186f = r0     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L153 java.lang.Exception -> L155
            if (r0 != r4) goto L116
            goto L18d
        L116:
            r1 = r3
            r3 = r0
        L118:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L14d
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L14d
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83181a = r3
            r12.f83182b = r2
            r12.f83183c = r2
            r12.f83186f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L145
            goto L18d
        L145:
            r18 = r3
            r3 = r0
            r0 = r18
        L14a:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L14d:
            if (r1 == 0) goto L152
            r1.close()
        L152:
            return r3
        L153:
            r0 = move-exception
            goto Lf7
        L155:
            r0 = move-exception
            goto Lfa
        L157:
            r5.getClass()     // Catch: java.lang.Throwable -> L160
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L160
            r0.getMessage()     // Catch: java.lang.Throwable -> L160
            throw r0     // Catch: java.lang.Throwable -> L160
        L160:
            r0 = move-exception
        L161:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L191
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L191
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83181a = r0
            r12.f83182b = r2
            r12.f83183c = r2
            r12.f83186f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L18e
        L18d:
            return r4
        L18e:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L196
        L191:
            if (r1 == 0) goto L196
            r1.close()
        L196:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object k(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.C0
            if (r4 == 0) goto L1b
            r4 = r3
            x9.C0 r4 = (p474x9.C0) r4
            int r5 = r4.f83056f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83056f = r5
            goto L20
        L1b:
            x9.C0 r4 = new x9.C0
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83054d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83056f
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
            java.lang.Object r0 = r4.f83051a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L198
        L48:
            java.lang.Object r0 = r4.f83051a
            p020ai.r.b(r3)
            goto L158
        L4f:
            java.lang.Object r0 = r4.f83053c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83052b
            java.lang.Object r0 = r4.f83051a
            r6 = r0
            x9.d1 r6 = (p474x9.C6790d1) r6
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L125
        L60:
            r0 = move-exception
            goto L16a
        L63:
            r0 = move-exception
            goto L161
        L66:
            java.lang.Object r0 = r4.f83053c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83052b
            java.lang.Object r2 = r4.f83051a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r6 = r2
            r2 = r1
            goto Lfe
        L77:
            p020ai.r.b(r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r6 = "term"
            r13 = r26
            r3.<init>(r6, r13)
            r6 = r27
            java.util.Map r3 = p042bi.H.w(r6, r3)
            x9.d1 r6 = p474x9.C6790d1.f83404a
            java.lang.String r13 = "/v1/social/"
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
            r4.f83051a = r6
            java.lang.String r1 = "GET"
            r4.f83052b = r1
            r4.f83053c = r14
            r4.f83056f = r11
            y9.k r0 = r0.f83226a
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
            if (r3 != r5) goto Lfc
            goto L197
        Lfc:
            r2 = r0
            r0 = r14
        Lfe:
            r1 = r3
            jk.D r1 = (jk.D) r1
            if (r1 == 0) goto L10b
            int r3 = r1.f61296d     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r8.<init>(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L10c
        L10b:
            r8 = r12
        L10c:
            Xj.c r3 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            Xj.b r3 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            x9.B0 r9 = new x9.B0     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r9.<init>(r1, r0, r8, r12)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83051a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83052b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83053c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83056f = r10     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Object r3 = Nj.C1699g.f(r3, r9, r4)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            if (r3 != r5) goto L125
            goto L197
        L125:
            boolean r0 = r7.equals(r2)
            if (r0 == 0) goto L15b
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            if (r0 != r2) goto L15b
            r6.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r2 = new x9.e1
            r2.<init>(r1, r12)
            r4.f83051a = r3
            r4.f83052b = r12
            r4.f83053c = r12
            r1 = 3
            r4.f83056f = r1
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r4)
            if (r0 != r5) goto L153
            goto L197
        L153:
            r20 = r3
            r3 = r0
            r0 = r20
        L158:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L15b:
            if (r1 == 0) goto L160
            r1.close()
        L160:
            return r3
        L161:
            r6.getClass()     // Catch: java.lang.Throwable -> L60
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L60
            r0.getMessage()     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L16a:
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L19b
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            if (r2 != r3) goto L19b
            r6.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r3 = new x9.e1
            r3.<init>(r1, r12)
            r4.f83051a = r0
            r4.f83052b = r12
            r4.f83053c = r12
            r1 = 4
            r4.f83056f = r1
            java.lang.Object r3 = Nj.C1699g.f(r2, r3, r4)
            if (r3 != r5) goto L198
        L197:
            return r5
        L198:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1a0
        L19b:
            if (r1 == 0) goto L1a0
            r1.close()
        L1a0:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object l(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.util.LinkedHashMap r24, p150gi.c r25) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r25
            boolean r4 = r3 instanceof p474x9.C6804i0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.i0 r4 = (p474x9.C6804i0) r4
            int r5 = r4.f83461f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83461f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.i0 r4 = new x9.i0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83459d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83461f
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
            java.lang.Object r0 = r12.f83456a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L18f
        L4a:
            java.lang.Object r0 = r12.f83456a
            p020ai.r.b(r3)
            goto L14b
        L51:
            java.lang.Object r0 = r12.f83458c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83457b
            java.lang.Object r0 = r12.f83456a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L119
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L162
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L158
        L6e:
            java.lang.Object r0 = r12.f83458c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83457b
            java.lang.Object r2 = r12.f83456a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lec
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "GET "
            r9 = r23
            java.lang.String r5 = A.b.e(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r20 == 0) goto La9
            long r10 = r20.longValue()
            r16 = 0
            int r10 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r10 <= 0) goto La9
            java.lang.String r10 = "X-Dsid"
            java.lang.String r11 = r20.toString()
            r9.put(r10, r11)
        La9:
            if (r1 == 0) goto Lb7
            boolean r10 = Gj.A.Q(r1)
            if (r10 == 0) goto Lb2
            goto Lb7
        Lb2:
            java.lang.String r10 = "User-Agent"
            r9.put(r10, r1)
        Lb7:
            if (r2 == 0) goto Lc5
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc0
            goto Lc5
        Lc0:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lc5:
            r3.getClass()
            r12.f83456a = r3
            java.lang.String r1 = "GET"
            r12.f83457b = r1
            r12.f83458c = r5
            r12.f83461f = r7
            y9.k r0 = r0.f83226a
            r2 = r8
            r8 = 1
            r11 = 0
            r10 = r24
            r7 = r1
            r1 = r5
            r5 = r0
            r0 = r6
            r6 = r23
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Le7
            goto L18e
        Le7:
            r18 = r5
            r5 = r3
            r3 = r18
        Lec:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lfd
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            goto Lfe
        Lf8:
            r1 = r3
            goto L162
        Lfb:
            r1 = r3
            goto L158
        Lfd:
            r8 = r2
        Lfe:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            x9.h0 r9 = new x9.h0     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            r12.f83456a = r5     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            r12.f83457b = r7     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            r12.f83458c = r3     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            r12.f83461f = r0     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            if (r0 != r4) goto L117
            goto L18e
        L117:
            r1 = r3
            r3 = r0
        L119:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L14e
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L14e
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83456a = r3
            r12.f83457b = r2
            r12.f83458c = r2
            r12.f83461f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L146
            goto L18e
        L146:
            r18 = r3
            r3 = r0
            r0 = r18
        L14b:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L14e:
            if (r1 == 0) goto L153
            r1.close()
        L153:
            return r3
        L154:
            r0 = move-exception
            goto Lf8
        L156:
            r0 = move-exception
            goto Lfb
        L158:
            r5.getClass()     // Catch: java.lang.Throwable -> L161
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L161
            r0.getMessage()     // Catch: java.lang.Throwable -> L161
            throw r0     // Catch: java.lang.Throwable -> L161
        L161:
            r0 = move-exception
        L162:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L192
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L192
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83456a = r0
            r12.f83457b = r2
            r12.f83458c = r2
            r12.f83461f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L18f
        L18e:
            return r4
        L18f:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L197
        L192:
            if (r1 == 0) goto L197
            r1.close()
        L197:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object m(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, p150gi.c r26) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r26
            boolean r4 = r3 instanceof p474x9.J
            if (r4 == 0) goto L1c
            r4 = r3
            x9.J r4 = (p474x9.J) r4
            int r5 = r4.f83144f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83144f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.J r4 = new x9.J
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83142d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83144f
            java.lang.String r13 = "POST"
            r14 = 4
            r15 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L83
            if (r5 == r7) goto L6f
            if (r5 == r6) goto L51
            if (r5 == r15) goto L4a
            if (r5 == r14) goto L41
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            java.lang.Object r0 = r12.f83139a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L18f
        L4a:
            java.lang.Object r0 = r12.f83139a
            p020ai.r.b(r3)
            goto L14b
        L51:
            java.lang.Object r0 = r12.f83141c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83140b
            java.lang.Object r0 = r12.f83139a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L11e
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L162
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L158
        L6f:
            java.lang.Object r0 = r12.f83141c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83140b
            java.lang.Object r2 = r12.f83139a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Lf3
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/me/library/import/jobs/"
            r9 = r25
            java.lang.String r5 = A.b.e(r5, r9)
            java.lang.String r9 = "DELETE "
            java.lang.String r9 = A.b.e(r9, r5)
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            if (r22 == 0) goto Lb0
            long r16 = r22.longValue()
            r18 = 0
            int r11 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r11 <= 0) goto Lb0
            java.lang.String r11 = "X-Dsid"
            java.lang.String r6 = r22.toString()
            r10.put(r11, r6)
        Lb0:
            if (r1 == 0) goto Lbe
            boolean r6 = Gj.A.Q(r1)
            if (r6 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r6 = "User-Agent"
            r10.put(r6, r1)
        Lbe:
            if (r2 == 0) goto Lcc
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc7
            goto Lcc
        Lc7:
            java.lang.String r1 = "Authorization"
            r10.put(r1, r2)
        Lcc:
            r3.getClass()
            r12.f83139a = r3
            java.lang.String r1 = "DELETE"
            r12.f83140b = r1
            r12.f83141c = r9
            r12.f83144f = r7
            y9.k r0 = r0.f83226a
            r2 = r9
            r9 = r10
            r10 = 0
            r11 = 0
            r6 = r8
            r8 = 0
            r7 = r1
            r1 = r6
            r6 = r5
            r5 = r0
            r0 = 2
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Lee
            goto L18e
        Lee:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf3:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L103
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            goto L104
        Lff:
            r2 = r7
            goto L162
        L101:
            r2 = r7
            goto L158
        L103:
            r8 = r1
        L104:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            x9.I r9 = new x9.I     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            r12.f83139a = r5     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            r12.f83140b = r7     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            r12.f83141c = r3     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            r12.f83144f = r0     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L154 java.lang.Exception -> L156
            if (r0 != r4) goto L11d
            goto L18e
        L11d:
            r2 = r7
        L11e:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L14e
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L14e
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83139a = r0
            r12.f83140b = r1
            r12.f83141c = r1
            r12.f83144f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L14b
            goto L18e
        L14b:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L14e:
            if (r3 == 0) goto L153
            r3.close()
        L153:
            return r0
        L154:
            r0 = move-exception
            goto Lff
        L156:
            r0 = move-exception
            goto L101
        L158:
            r5.getClass()     // Catch: java.lang.Throwable -> L161
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L161
            r0.getMessage()     // Catch: java.lang.Throwable -> L161
            throw r0     // Catch: java.lang.Throwable -> L161
        L161:
            r0 = move-exception
        L162:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L192
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L192
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83139a = r0
            r12.f83140b = r1
            r12.f83141c = r1
            r12.f83144f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L18f
        L18e:
            return r4
        L18f:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L197
        L192:
            if (r3 == 0) goto L197
            r3.close()
        L197:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object n(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.util.LinkedHashMap r23, p150gi.c r24) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r24
            boolean r4 = r3 instanceof p474x9.C6839u0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.u0 r4 = (p474x9.C6839u0) r4
            int r5 = r4.f83616f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83616f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.u0 r4 = new x9.u0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83614d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83616f
            java.lang.String r13 = "POST"
            r14 = 4
            r15 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L83
            if (r5 == r7) goto L6f
            if (r5 == r6) goto L51
            if (r5 == r15) goto L4a
            if (r5 == r14) goto L41
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            java.lang.Object r0 = r12.f83611a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L183
        L4a:
            java.lang.Object r0 = r12.f83611a
            p020ai.r.b(r3)
            goto L13f
        L51:
            java.lang.Object r0 = r12.f83613c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83612b
            java.lang.Object r0 = r12.f83611a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L112
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L156
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L14c
        L6f:
            java.lang.Object r0 = r12.f83613c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83612b
            java.lang.Object r2 = r12.f83611a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Le7
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r20 == 0) goto La2
            long r10 = r20.longValue()
            r16 = 0
            int r5 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r5 <= 0) goto La2
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r20.toString()
            r9.put(r5, r10)
        La2:
            if (r1 == 0) goto Lb0
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lab
            goto Lb0
        Lab:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lb0:
            if (r2 == 0) goto Lbe
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lbe:
            r3.getClass()
            r12.f83611a = r3
            java.lang.String r1 = "GET"
            r12.f83612b = r1
            java.lang.String r2 = "GET /v1/me/recent/played/tracks"
            r12.f83613c = r2
            r12.f83616f = r7
            y9.k r5 = r0.f83226a
            r7 = r8
            r8 = 0
            r11 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/recent/played/tracks"
            r10 = r7
            r7 = r1
            r1 = r10
            r10 = r23
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Le2
            goto L182
        Le2:
            r18 = r5
            r5 = r3
            r3 = r18
        Le7:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lf7
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            goto Lf8
        Lf3:
            r2 = r7
            goto L156
        Lf5:
            r2 = r7
            goto L14c
        Lf7:
            r8 = r1
        Lf8:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            x9.t0 r9 = new x9.t0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83611a = r5     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83612b = r7     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83613c = r3     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83616f = r0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            if (r0 != r4) goto L111
            goto L182
        L111:
            r2 = r7
        L112:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L142
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L142
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83611a = r0
            r12.f83612b = r1
            r12.f83613c = r1
            r12.f83616f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L13f
            goto L182
        L13f:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L142:
            if (r3 == 0) goto L147
            r3.close()
        L147:
            return r0
        L148:
            r0 = move-exception
            goto Lf3
        L14a:
            r0 = move-exception
            goto Lf5
        L14c:
            r5.getClass()     // Catch: java.lang.Throwable -> L155
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L155
            r0.getMessage()     // Catch: java.lang.Throwable -> L155
            throw r0     // Catch: java.lang.Throwable -> L155
        L155:
            r0 = move-exception
        L156:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L186
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L186
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83611a = r0
            r12.f83612b = r1
            r12.f83613c = r1
            r12.f83616f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L183
        L182:
            return r4
        L183:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L18b
        L186:
            if (r3 == 0) goto L18b
            r3.close()
        L18b:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object o(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.util.LinkedHashMap r23, p150gi.c r24) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r24
            boolean r4 = r3 instanceof p474x9.C6822o0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.o0 r4 = (p474x9.C6822o0) r4
            int r5 = r4.f83535f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83535f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.o0 r4 = new x9.o0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83533d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83535f
            java.lang.String r13 = "POST"
            r14 = 4
            r15 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L83
            if (r5 == r7) goto L6f
            if (r5 == r6) goto L51
            if (r5 == r15) goto L4a
            if (r5 == r14) goto L41
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            java.lang.Object r0 = r12.f83530a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L183
        L4a:
            java.lang.Object r0 = r12.f83530a
            p020ai.r.b(r3)
            goto L13f
        L51:
            java.lang.Object r0 = r12.f83532c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83531b
            java.lang.Object r0 = r12.f83530a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L112
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L156
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L14c
        L6f:
            java.lang.Object r0 = r12.f83532c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83531b
            java.lang.Object r2 = r12.f83530a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Le7
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r20 == 0) goto La2
            long r10 = r20.longValue()
            r16 = 0
            int r5 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r5 <= 0) goto La2
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r20.toString()
            r9.put(r5, r10)
        La2:
            if (r1 == 0) goto Lb0
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lab
            goto Lb0
        Lab:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lb0:
            if (r2 == 0) goto Lbe
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lbe:
            r3.getClass()
            r12.f83530a = r3
            java.lang.String r1 = "GET"
            r12.f83531b = r1
            java.lang.String r2 = "GET /v1/me/music-summaries/search"
            r12.f83532c = r2
            r12.f83535f = r7
            y9.k r5 = r0.f83226a
            r7 = r8
            r8 = 0
            r11 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/music-summaries/search"
            r10 = r7
            r7 = r1
            r1 = r10
            r10 = r23
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Le2
            goto L182
        Le2:
            r18 = r5
            r5 = r3
            r3 = r18
        Le7:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lf7
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            goto Lf8
        Lf3:
            r2 = r7
            goto L156
        Lf5:
            r2 = r7
            goto L14c
        Lf7:
            r8 = r1
        Lf8:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            x9.n0 r9 = new x9.n0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83530a = r5     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83531b = r7     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83532c = r3     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83535f = r0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            if (r0 != r4) goto L111
            goto L182
        L111:
            r2 = r7
        L112:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L142
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L142
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83530a = r0
            r12.f83531b = r1
            r12.f83532c = r1
            r12.f83535f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L13f
            goto L182
        L13f:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L142:
            if (r3 == 0) goto L147
            r3.close()
        L147:
            return r0
        L148:
            r0 = move-exception
            goto Lf3
        L14a:
            r0 = move-exception
            goto Lf5
        L14c:
            r5.getClass()     // Catch: java.lang.Throwable -> L155
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L155
            r0.getMessage()     // Catch: java.lang.Throwable -> L155
            throw r0     // Catch: java.lang.Throwable -> L155
        L155:
            r0 = move-exception
        L156:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L186
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L186
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83530a = r0
            r12.f83531b = r1
            r12.f83532c = r1
            r12.f83535f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L183
        L182:
            return r4
        L183:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L18b
        L186:
            if (r3 == 0) goto L18b
            r3.close()
        L18b:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object p(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.Map r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.F
            if (r4 == 0) goto L1c
            r4 = r3
            x9.F r4 = (p474x9.F) r4
            int r5 = r4.f83090f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83090f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.F r4 = new x9.F
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83088d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83090f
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
            java.lang.Object r0 = r12.f83085a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L199
        L4a:
            java.lang.Object r0 = r12.f83085a
            p020ai.r.b(r3)
            goto L155
        L51:
            java.lang.Object r0 = r12.f83087c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83086b
            java.lang.Object r0 = r12.f83085a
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
            java.lang.Object r0 = r12.f83087c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83086b
            java.lang.Object r2 = r12.f83085a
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
            java.lang.String r9 = "/playlist-collaborations/"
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
            r12.f83085a = r3
            java.lang.String r1 = "GET"
            r12.f83086b = r1
            r12.f83087c = r9
            r12.f83090f = r7
            y9.k r0 = r0.f83226a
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
            x9.E r9 = new x9.E     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83085a = r5     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83086b = r7     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83087c = r3     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83090f = r0     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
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
            r12.f83085a = r3
            r12.f83086b = r2
            r12.f83087c = r2
            r12.f83090f = r15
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
            r12.f83085a = r0
            r12.f83086b = r2
            r12.f83087c = r2
            r12.f83090f = r14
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

    @Override // p495y9.i
    public final java.lang.Object q(java.lang.Long r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r23
            r3 = r28
            boolean r4 = r3 instanceof p474x9.C6845w0
            if (r4 == 0) goto L1b
            r4 = r3
            x9.w0 r4 = (p474x9.C6845w0) r4
            int r5 = r4.f83643f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83643f = r5
            goto L20
        L1b:
            x9.w0 r4 = new x9.w0
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83641d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83643f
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
            java.lang.Object r0 = r4.f83638a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L19a
        L48:
            java.lang.Object r0 = r4.f83638a
            p020ai.r.b(r3)
            goto L15a
        L4f:
            java.lang.Object r0 = r4.f83640c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83639b
            java.lang.Object r0 = r4.f83638a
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
            java.lang.Object r0 = r4.f83640c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83639b
            java.lang.Object r2 = r4.f83638a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r6 = r2
            r2 = r1
            goto L100
        L77:
            p020ai.r.b(r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r6 = "platform"
            r13 = r26
            r3.<init>(r6, r13)
            r6 = r27
            java.util.Map r3 = p042bi.H.w(r6, r3)
            x9.d1 r6 = p474x9.C6790d1.f83404a
            java.lang.String r13 = "/v1/editorial/"
            java.lang.String r14 = "/rooms/"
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
            r4.f83638a = r6
            java.lang.String r1 = "GET"
            r4.f83639b = r1
            r4.f83640c = r13
            r4.f83643f = r11
            y9.k r0 = r0.f83226a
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
            x9.v0 r9 = new x9.v0     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r9.<init>(r1, r0, r8, r12)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83638a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83639b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83640c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83643f = r10     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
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
            r4.f83638a = r3
            r4.f83639b = r12
            r4.f83640c = r12
            r1 = 3
            r4.f83643f = r1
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
            r4.f83638a = r0
            r4.f83639b = r12
            r4.f83640c = r12
            r1 = 4
            r4.f83643f = r1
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

    @Override // p495y9.i
    public final java.lang.Object r(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.util.LinkedHashMap r28, p150gi.c r29) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r29
            boolean r4 = r3 instanceof p474x9.C6786c0
            if (r4 == 0) goto L1b
            r4 = r3
            x9.c0 r4 = (p474x9.C6786c0) r4
            int r5 = r4.f83393f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83393f = r5
            goto L20
        L1b:
            x9.c0 r4 = new x9.c0
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83391d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83393f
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
            java.lang.Object r0 = r4.f83388a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L1a9
        L48:
            java.lang.Object r0 = r4.f83388a
            p020ai.r.b(r3)
            goto L169
        L4f:
            java.lang.Object r0 = r4.f83390c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83389b
            java.lang.Object r0 = r4.f83388a
            r6 = r0
            x9.d1 r6 = (p474x9.C6790d1) r6
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L136
        L60:
            r0 = move-exception
            goto L17b
        L63:
            r0 = move-exception
            goto L172
        L66:
            java.lang.Object r0 = r4.f83390c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83389b
            java.lang.Object r2 = r4.f83388a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r6 = r2
            r2 = r1
            goto L10f
        L77:
            p020ai.r.b(r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r6 = "name"
            r13 = r26
            r3.<init>(r6, r13)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r13 = "platform"
            r14 = r27
            r6.<init>(r13, r14)
            kotlin.Pair[] r3 = new kotlin.Pair[]{r3, r6}
            java.util.Map r3 = p042bi.H.s(r3)
            r6 = r28
            java.util.LinkedHashMap r3 = p042bi.H.v(r6, r3)
            x9.d1 r6 = p474x9.C6790d1.f83404a
            java.lang.String r13 = "/v1/editorial/"
            java.lang.String r14 = "/groupings"
            r15 = r25
            java.lang.String r13 = F9.j.c(r13, r15, r14)
            java.lang.String r14 = "GET "
            java.lang.String r14 = A.b.e(r14, r13)
            java.util.LinkedHashMap r15 = new java.util.LinkedHashMap
            r15.<init>()
            if (r22 == 0) goto Lc6
            long r16 = r22.longValue()
            r18 = 0
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 <= 0) goto Lc6
            java.lang.String r8 = "X-Dsid"
            java.lang.String r9 = r22.toString()
            r15.put(r8, r9)
        Lc6:
            if (r1 == 0) goto Ld4
            boolean r8 = Gj.A.Q(r1)
            if (r8 == 0) goto Lcf
            goto Ld4
        Lcf:
            java.lang.String r8 = "User-Agent"
            r15.put(r8, r1)
        Ld4:
            if (r2 == 0) goto Le2
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Ldd
            goto Le2
        Ldd:
            java.lang.String r1 = "Authorization"
            r15.put(r1, r2)
        Le2:
            r6.getClass()
            r4.f83388a = r6
            java.lang.String r1 = "GET"
            r4.f83389b = r1
            r4.f83390c = r14
            r4.f83393f = r11
            y9.k r0 = r0.f83226a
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
            if (r3 != r5) goto L10d
            goto L1a8
        L10d:
            r2 = r0
            r0 = r14
        L10f:
            r1 = r3
            jk.D r1 = (jk.D) r1
            if (r1 == 0) goto L11c
            int r3 = r1.f61296d     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r8.<init>(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L11d
        L11c:
            r8 = r12
        L11d:
            Xj.c r3 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            Xj.b r3 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            x9.b0 r9 = new x9.b0     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r9.<init>(r1, r0, r8, r12)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83388a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83389b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83390c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83393f = r10     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Object r3 = Nj.C1699g.f(r3, r9, r4)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            if (r3 != r5) goto L136
            goto L1a8
        L136:
            boolean r0 = r7.equals(r2)
            if (r0 == 0) goto L16c
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            if (r0 != r2) goto L16c
            r6.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r2 = new x9.e1
            r2.<init>(r1, r12)
            r4.f83388a = r3
            r4.f83389b = r12
            r4.f83390c = r12
            r1 = 3
            r4.f83393f = r1
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r4)
            if (r0 != r5) goto L164
            goto L1a8
        L164:
            r20 = r3
            r3 = r0
            r0 = r20
        L169:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L16c:
            if (r1 == 0) goto L171
            r1.close()
        L171:
            return r3
        L172:
            r6.getClass()     // Catch: java.lang.Throwable -> L60
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L60
            r0.getMessage()     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L17b:
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L1ac
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            if (r2 != r3) goto L1ac
            r6.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r3 = new x9.e1
            r3.<init>(r1, r12)
            r4.f83388a = r0
            r4.f83389b = r12
            r4.f83390c = r12
            r1 = 4
            r4.f83393f = r1
            java.lang.Object r3 = Nj.C1699g.f(r2, r3, r4)
            if (r3 != r5) goto L1a9
        L1a8:
            return r5
        L1a9:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1b1
        L1ac:
            if (r1 == 0) goto L1b1
            r1.close()
        L1b1:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object s(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, jk.C r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.O0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.O0 r4 = (p474x9.O0) r4
            int r5 = r4.f83213f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83213f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.O0 r4 = new x9.O0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83211d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83213f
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
            java.lang.Object r0 = r12.f83208a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L198
        L4a:
            java.lang.Object r0 = r12.f83208a
            p020ai.r.b(r3)
            goto L154
        L51:
            java.lang.Object r0 = r12.f83210c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83209b
            java.lang.Object r0 = r12.f83208a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L122
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L16b
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L161
        L6e:
            java.lang.Object r0 = r12.f83210c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83209b
            java.lang.Object r2 = r12.f83208a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lf5
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/catalog/"
            java.lang.String r9 = "/concerns"
            r10 = r25
            java.lang.String r5 = F9.j.c(r5, r10, r9)
            java.lang.String r9 = "POST "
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
            r12.f83208a = r3
            java.lang.String r1 = "POST"
            r12.f83209b = r1
            r12.f83210c = r9
            r12.f83213f = r7
            y9.k r0 = r0.f83226a
            r2 = r8
            r8 = 0
            r6 = r9
            r9 = r10
            r10 = 0
            r11 = r26
            r7 = r1
            r1 = r6
            r6 = r5
            r5 = r0
            r0 = 2
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Lf0
            goto L197
        Lf0:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf5:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L106
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            goto L107
        L101:
            r1 = r3
            goto L16b
        L104:
            r1 = r3
            goto L161
        L106:
            r8 = r2
        L107:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            x9.N0 r9 = new x9.N0     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            r12.f83208a = r5     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            r12.f83209b = r7     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            r12.f83210c = r3     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            r12.f83213f = r0     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L15d java.lang.Exception -> L15f
            if (r0 != r4) goto L120
            goto L197
        L120:
            r1 = r3
            r3 = r0
        L122:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L157
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L157
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83208a = r3
            r12.f83209b = r2
            r12.f83210c = r2
            r12.f83213f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L14f
            goto L197
        L14f:
            r20 = r3
            r3 = r0
            r0 = r20
        L154:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L157:
            if (r1 == 0) goto L15c
            r1.close()
        L15c:
            return r3
        L15d:
            r0 = move-exception
            goto L101
        L15f:
            r0 = move-exception
            goto L104
        L161:
            r5.getClass()     // Catch: java.lang.Throwable -> L16a
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L16a
            r0.getMessage()     // Catch: java.lang.Throwable -> L16a
            throw r0     // Catch: java.lang.Throwable -> L16a
        L16a:
            r0 = move-exception
        L16b:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L19b
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L19b
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83208a = r0
            r12.f83209b = r2
            r12.f83210c = r2
            r12.f83213f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L198
        L197:
            return r4
        L198:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1a0
        L19b:
            if (r1 == 0) goto L1a0
            r1.close()
        L1a0:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object t(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.K0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.K0 r4 = (p474x9.K0) r4
            int r5 = r4.f83159f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83159f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.K0 r4 = new x9.K0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83157d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83159f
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
            java.lang.Object r0 = r12.f83154a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L197
        L4a:
            java.lang.Object r0 = r12.f83154a
            p020ai.r.b(r3)
            goto L153
        L51:
            java.lang.Object r0 = r12.f83156c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83155b
            java.lang.Object r0 = r12.f83154a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L121
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L16a
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L160
        L6e:
            java.lang.Object r0 = r12.f83156c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83155b
            java.lang.Object r2 = r12.f83154a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lf4
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/me/library/import/jobs/"
            java.lang.String r9 = "/progress"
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
            r12.f83154a = r3
            java.lang.String r1 = "GET"
            r12.f83155b = r1
            r12.f83156c = r9
            r12.f83159f = r7
            y9.k r0 = r0.f83226a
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
            if (r5 != r4) goto Lef
            goto L196
        Lef:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf4:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L105
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            goto L106
        L100:
            r1 = r3
            goto L16a
        L103:
            r1 = r3
            goto L160
        L105:
            r8 = r2
        L106:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            x9.J0 r9 = new x9.J0     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83154a = r5     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83155b = r7     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83156c = r3     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83159f = r0     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            if (r0 != r4) goto L11f
            goto L196
        L11f:
            r1 = r3
            r3 = r0
        L121:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L156
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L156
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83154a = r3
            r12.f83155b = r2
            r12.f83156c = r2
            r12.f83159f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L14e
            goto L196
        L14e:
            r20 = r3
            r3 = r0
            r0 = r20
        L153:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L156:
            if (r1 == 0) goto L15b
            r1.close()
        L15b:
            return r3
        L15c:
            r0 = move-exception
            goto L100
        L15e:
            r0 = move-exception
            goto L103
        L160:
            r5.getClass()     // Catch: java.lang.Throwable -> L169
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L169
            r0.getMessage()     // Catch: java.lang.Throwable -> L169
            throw r0     // Catch: java.lang.Throwable -> L169
        L169:
            r0 = move-exception
        L16a:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L19a
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L19a
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83154a = r0
            r12.f83155b = r2
            r12.f83156c = r2
            r12.f83159f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L197
        L196:
            return r4
        L197:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L19f
        L19a:
            if (r1 == 0) goto L19f
            r1.close()
        L19f:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object u(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.C6780a0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.a0 r4 = (p474x9.C6780a0) r4
            int r5 = r4.f83365f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83365f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.a0 r4 = new x9.a0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83363d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83365f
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
            java.lang.Object r0 = r12.f83360a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L197
        L4a:
            java.lang.Object r0 = r12.f83360a
            p020ai.r.b(r3)
            goto L153
        L51:
            java.lang.Object r0 = r12.f83362c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83361b
            java.lang.Object r0 = r12.f83360a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L121
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L16a
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L160
        L6e:
            java.lang.Object r0 = r12.f83362c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83361b
            java.lang.Object r2 = r12.f83360a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lf4
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/concerts/"
            java.lang.String r9 = "/hub"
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
            r12.f83360a = r3
            java.lang.String r1 = "GET"
            r12.f83361b = r1
            r12.f83362c = r9
            r12.f83365f = r7
            y9.k r0 = r0.f83226a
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
            if (r5 != r4) goto Lef
            goto L196
        Lef:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf4:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L105
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            goto L106
        L100:
            r1 = r3
            goto L16a
        L103:
            r1 = r3
            goto L160
        L105:
            r8 = r2
        L106:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            x9.Z r9 = new x9.Z     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83360a = r5     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83361b = r7     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83362c = r3     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83365f = r0     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            if (r0 != r4) goto L11f
            goto L196
        L11f:
            r1 = r3
            r3 = r0
        L121:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L156
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L156
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83360a = r3
            r12.f83361b = r2
            r12.f83362c = r2
            r12.f83365f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L14e
            goto L196
        L14e:
            r20 = r3
            r3 = r0
            r0 = r20
        L153:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L156:
            if (r1 == 0) goto L15b
            r1.close()
        L15b:
            return r3
        L15c:
            r0 = move-exception
            goto L100
        L15e:
            r0 = move-exception
            goto L103
        L160:
            r5.getClass()     // Catch: java.lang.Throwable -> L169
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L169
            r0.getMessage()     // Catch: java.lang.Throwable -> L169
            throw r0     // Catch: java.lang.Throwable -> L169
        L169:
            r0 = move-exception
        L16a:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L19a
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L19a
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83360a = r0
            r12.f83361b = r2
            r12.f83362c = r2
            r12.f83365f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L197
        L196:
            return r4
        L197:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L19f
        L19a:
            if (r1 == 0) goto L19f
            r1.close()
        L19f:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object v(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.C6816m0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.m0 r4 = (p474x9.C6816m0) r4
            int r5 = r4.f83513f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83513f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.m0 r4 = new x9.m0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83511d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83513f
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
            java.lang.Object r0 = r12.f83508a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L195
        L4a:
            java.lang.Object r0 = r12.f83508a
            p020ai.r.b(r3)
            goto L151
        L51:
            java.lang.Object r0 = r12.f83510c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83509b
            java.lang.Object r0 = r12.f83508a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L11f
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L168
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L15e
        L6e:
            java.lang.Object r0 = r12.f83510c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83509b
            java.lang.Object r2 = r12.f83508a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lf2
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/me/music-summaries/"
            r9 = r25
            java.lang.String r5 = A.b.e(r5, r9)
            java.lang.String r9 = "GET "
            java.lang.String r9 = A.b.e(r9, r5)
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            if (r22 == 0) goto Laf
            long r16 = r22.longValue()
            r18 = 0
            int r11 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r11 <= 0) goto Laf
            java.lang.String r11 = "X-Dsid"
            java.lang.String r6 = r22.toString()
            r10.put(r11, r6)
        Laf:
            if (r1 == 0) goto Lbd
            boolean r6 = Gj.A.Q(r1)
            if (r6 == 0) goto Lb8
            goto Lbd
        Lb8:
            java.lang.String r6 = "User-Agent"
            r10.put(r6, r1)
        Lbd:
            if (r2 == 0) goto Lcb
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc6
            goto Lcb
        Lc6:
            java.lang.String r1 = "Authorization"
            r10.put(r1, r2)
        Lcb:
            r3.getClass()
            r12.f83508a = r3
            java.lang.String r1 = "GET"
            r12.f83509b = r1
            r12.f83510c = r9
            r12.f83513f = r7
            y9.k r0 = r0.f83226a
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
            if (r5 != r4) goto Led
            goto L194
        Led:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf2:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L103
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            goto L104
        Lfe:
            r1 = r3
            goto L168
        L101:
            r1 = r3
            goto L15e
        L103:
            r8 = r2
        L104:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            x9.l0 r9 = new x9.l0     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83508a = r5     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83509b = r7     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83510c = r3     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83513f = r0     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            if (r0 != r4) goto L11d
            goto L194
        L11d:
            r1 = r3
            r3 = r0
        L11f:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L154
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L154
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83508a = r3
            r12.f83509b = r2
            r12.f83510c = r2
            r12.f83513f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L14c
            goto L194
        L14c:
            r20 = r3
            r3 = r0
            r0 = r20
        L151:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L154:
            if (r1 == 0) goto L159
            r1.close()
        L159:
            return r3
        L15a:
            r0 = move-exception
            goto Lfe
        L15c:
            r0 = move-exception
            goto L101
        L15e:
            r5.getClass()     // Catch: java.lang.Throwable -> L167
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L167
            r0.getMessage()     // Catch: java.lang.Throwable -> L167
            throw r0     // Catch: java.lang.Throwable -> L167
        L167:
            r0 = move-exception
        L168:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L198
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L198
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83508a = r0
            r12.f83509b = r2
            r12.f83510c = r2
            r12.f83513f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L195
        L194:
            return r4
        L195:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L19d
        L198:
            if (r1 == 0) goto L19d
            r1.close()
        L19d:
            throw r0
    }

    @Override // p495y9.i
    public final java.lang.Object w(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.Y
            if (r4 == 0) goto L1c
            r4 = r3
            x9.Y r4 = (p474x9.Y) r4
            int r5 = r4.f83337f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83337f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.Y r4 = new x9.Y
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83335d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83337f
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
            java.lang.Object r0 = r12.f83332a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L199
        L4a:
            java.lang.Object r0 = r12.f83332a
            p020ai.r.b(r3)
            goto L155
        L51:
            java.lang.Object r0 = r12.f83334c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83333b
            java.lang.Object r0 = r12.f83332a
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
            java.lang.Object r0 = r12.f83334c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83333b
            java.lang.Object r2 = r12.f83332a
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
            java.lang.String r9 = "/concerts/"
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
            r12.f83332a = r3
            java.lang.String r1 = "GET"
            r12.f83333b = r1
            r12.f83334c = r9
            r12.f83337f = r7
            y9.k r0 = r0.f83226a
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
            x9.X r9 = new x9.X     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83332a = r5     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83333b = r7     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83334c = r3     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83337f = r0     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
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
            r12.f83332a = r3
            r12.f83333b = r2
            r12.f83334c = r2
            r12.f83337f = r15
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
            r12.f83332a = r0
            r12.f83333b = r2
            r12.f83334c = r2
            r12.f83337f = r14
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

    @Override // p495y9.i
    public final java.lang.Object x(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.util.Map r25, p150gi.c r26) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r26
            boolean r4 = r3 instanceof p474x9.G0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.G0 r4 = (p474x9.G0) r4
            int r5 = r4.f83105f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83105f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.G0 r4 = new x9.G0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83103d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83105f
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
            java.lang.Object r0 = r12.f83100a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L199
        L4a:
            java.lang.Object r0 = r12.f83100a
            p020ai.r.b(r3)
            goto L155
        L51:
            java.lang.Object r0 = r12.f83102c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83101b
            java.lang.Object r0 = r12.f83100a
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
            java.lang.Object r0 = r12.f83102c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83101b
            java.lang.Object r2 = r12.f83100a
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
            java.lang.String r9 = "/songs/"
            java.lang.String r10 = "/syllable-lyrics"
            r11 = r23
            r6 = r24
            java.lang.String r6 = J3.C1344j.e(r5, r11, r9, r6, r10)
            java.lang.String r5 = "GET "
            java.lang.String r5 = A.b.e(r5, r6)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r20 == 0) goto Lb5
            long r10 = r20.longValue()
            r16 = 0
            int r10 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r10 <= 0) goto Lb5
            java.lang.String r10 = "X-Dsid"
            java.lang.String r11 = r20.toString()
            r9.put(r10, r11)
        Lb5:
            if (r1 == 0) goto Lc3
            boolean r10 = Gj.A.Q(r1)
            if (r10 == 0) goto Lbe
            goto Lc3
        Lbe:
            java.lang.String r10 = "User-Agent"
            r9.put(r10, r1)
        Lc3:
            if (r2 == 0) goto Ld1
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lcc
            goto Ld1
        Lcc:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Ld1:
            r3.getClass()
            r12.f83100a = r3
            java.lang.String r1 = "GET"
            r12.f83101b = r1
            r12.f83102c = r5
            r12.f83105f = r7
            y9.k r0 = r0.f83226a
            r2 = r8
            r8 = 0
            r11 = 0
            r10 = r25
            r7 = r1
            r1 = r5
            r5 = r0
            r0 = 2
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Lf1
            goto L198
        Lf1:
            r18 = r5
            r5 = r3
            r3 = r18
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
            x9.F0 r9 = new x9.F0     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83100a = r5     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83101b = r7     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83102c = r3     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83105f = r0     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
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
            r12.f83100a = r3
            r12.f83101b = r2
            r12.f83102c = r2
            r12.f83105f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L150
            goto L198
        L150:
            r18 = r3
            r3 = r0
            r0 = r18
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
            r12.f83100a = r0
            r12.f83101b = r2
            r12.f83102c = r2
            r12.f83105f = r14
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

    @Override // p495y9.i
    public final java.lang.Object y(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.Map r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.W
            if (r4 == 0) goto L1c
            r4 = r3
            x9.W r4 = (p474x9.W) r4
            int r5 = r4.f83310f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83310f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.W r4 = new x9.W
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83308d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83310f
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
            java.lang.Object r0 = r12.f83305a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L199
        L4a:
            java.lang.Object r0 = r12.f83305a
            p020ai.r.b(r3)
            goto L155
        L51:
            java.lang.Object r0 = r12.f83307c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83306b
            java.lang.Object r0 = r12.f83305a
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
            java.lang.Object r0 = r12.f83307c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83306b
            java.lang.Object r2 = r12.f83305a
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
            java.lang.String r9 = "/playlists/"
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
            r12.f83305a = r3
            java.lang.String r1 = "GET"
            r12.f83306b = r1
            r12.f83307c = r9
            r12.f83310f = r7
            y9.k r0 = r0.f83226a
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
            x9.V r9 = new x9.V     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83305a = r5     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83306b = r7     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83307c = r3     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83310f = r0     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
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
            r12.f83305a = r3
            r12.f83306b = r2
            r12.f83307c = r2
            r12.f83310f = r15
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
            r12.f83305a = r0
            r12.f83306b = r2
            r12.f83307c = r2
            r12.f83310f = r14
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

    @Override // p495y9.i
    public final java.lang.Object z(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.util.LinkedHashMap r23, p150gi.c r24) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r24
            boolean r4 = r3 instanceof p474x9.C6851y0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.y0 r4 = (p474x9.C6851y0) r4
            int r5 = r4.f83670f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83670f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.y0 r4 = new x9.y0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83668d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83670f
            java.lang.String r13 = "POST"
            r14 = 4
            r15 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L83
            if (r5 == r7) goto L6f
            if (r5 == r6) goto L51
            if (r5 == r15) goto L4a
            if (r5 == r14) goto L41
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            java.lang.Object r0 = r12.f83665a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L183
        L4a:
            java.lang.Object r0 = r12.f83665a
            p020ai.r.b(r3)
            goto L13f
        L51:
            java.lang.Object r0 = r12.f83667c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83666b
            java.lang.Object r0 = r12.f83665a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L112
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L156
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L14c
        L6f:
            java.lang.Object r0 = r12.f83667c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83666b
            java.lang.Object r2 = r12.f83665a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Le7
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r20 == 0) goto La2
            long r10 = r20.longValue()
            r16 = 0
            int r5 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r5 <= 0) goto La2
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r20.toString()
            r9.put(r5, r10)
        La2:
            if (r1 == 0) goto Lb0
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lab
            goto Lb0
        Lab:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lb0:
            if (r2 == 0) goto Lbe
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lbe:
            r3.getClass()
            r12.f83665a = r3
            java.lang.String r1 = "GET"
            r12.f83666b = r1
            java.lang.String r2 = "GET /v1/social/badging-map"
            r12.f83667c = r2
            r12.f83670f = r7
            y9.k r5 = r0.f83226a
            r7 = r8
            r8 = 0
            r11 = 0
            r0 = r6
            java.lang.String r6 = "/v1/social/badging-map"
            r10 = r7
            r7 = r1
            r1 = r10
            r10 = r23
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Le2
            goto L182
        Le2:
            r18 = r5
            r5 = r3
            r3 = r18
        Le7:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lf7
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            goto Lf8
        Lf3:
            r2 = r7
            goto L156
        Lf5:
            r2 = r7
            goto L14c
        Lf7:
            r8 = r1
        Lf8:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            x9.x0 r9 = new x9.x0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83665a = r5     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83666b = r7     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83667c = r3     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83670f = r0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            if (r0 != r4) goto L111
            goto L182
        L111:
            r2 = r7
        L112:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L142
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L142
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83665a = r0
            r12.f83666b = r1
            r12.f83667c = r1
            r12.f83670f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L13f
            goto L182
        L13f:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L142:
            if (r3 == 0) goto L147
            r3.close()
        L147:
            return r0
        L148:
            r0 = move-exception
            goto Lf3
        L14a:
            r0 = move-exception
            goto Lf5
        L14c:
            r5.getClass()     // Catch: java.lang.Throwable -> L155
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L155
            r0.getMessage()     // Catch: java.lang.Throwable -> L155
            throw r0     // Catch: java.lang.Throwable -> L155
        L155:
            r0 = move-exception
        L156:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L186
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L186
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83665a = r0
            r12.f83666b = r1
            r12.f83667c = r1
            r12.f83670f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L183
        L182:
            return r4
        L183:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L18b
        L186:
            if (r3 == 0) goto L18b
            r3.close()
        L18b:
            throw r0
    }
}
