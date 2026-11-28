package p474x9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z1 implements p495y9.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p495y9.k f83356a;

    public Z1(p495y9.k r1) {
            r0 = this;
            r0.<init>()
            r0.f83356a = r1
            return
    }

    public static java.lang.String o(java.util.List r6) {
            r0 = r6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            Ec.a r4 = new Ec.a
            r6 = 5
            r4.<init>(r6)
            r2 = 0
            r3 = 0
            java.lang.String r1 = ","
            r5 = 30
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            java.lang.String r0 = "{\"data\":["
            java.lang.String r1 = "]}"
            java.lang.String r6 = F9.j.c(r0, r6, r1)
            return r6
    }

    @Override // p495y9.n
    public final java.lang.Object a(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.util.LinkedHashMap r23, p150gi.c r24) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r24
            boolean r4 = r3 instanceof p474x9.Q1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.Q1 r4 = (p474x9.Q1) r4
            int r5 = r4.f83241f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83241f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.Q1 r4 = new x9.Q1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83239d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83241f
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
            java.lang.Object r0 = r12.f83236a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L183
        L4a:
            java.lang.Object r0 = r12.f83236a
            p020ai.r.b(r3)
            goto L13f
        L51:
            java.lang.Object r0 = r12.f83238c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83237b
            java.lang.Object r0 = r12.f83236a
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
            java.lang.Object r0 = r12.f83238c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83237b
            java.lang.Object r2 = r12.f83236a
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
            r12.f83236a = r3
            java.lang.String r1 = "GET"
            r12.f83237b = r1
            java.lang.String r2 = "GET /v1/me/social/profile"
            r12.f83238c = r2
            r12.f83241f = r7
            y9.k r5 = r0.f83356a
            r7 = r8
            r8 = 0
            r11 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/social/profile"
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
            x9.P1 r9 = new x9.P1     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83236a = r5     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83237b = r7     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83238c = r3     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83241f = r0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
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
            r12.f83236a = r0
            r12.f83237b = r1
            r12.f83238c = r1
            r12.f83241f = r15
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
            r12.f83236a = r0
            r12.f83237b = r1
            r12.f83238c = r1
            r12.f83241f = r14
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

    @Override // p495y9.n
    public final java.lang.Object b(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.List r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.S1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.S1 r4 = (p474x9.S1) r4
            int r5 = r4.f83265f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83265f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.S1 r4 = new x9.S1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83263d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83265f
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
            java.lang.Object r0 = r12.f83260a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L191
        L4a:
            java.lang.Object r0 = r12.f83260a
            p020ai.r.b(r3)
            goto L14d
        L51:
            java.lang.Object r0 = r12.f83262c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83261b
            java.lang.Object r0 = r12.f83260a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L120
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L164
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L15a
        L6f:
            java.lang.Object r0 = r12.f83262c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83261b
            java.lang.Object r2 = r12.f83260a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Lf5
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = o(r26)
            java.util.regex.Pattern r9 = jk.w.f61470e
            jk.w r9 = jk.w.a.b(r25)
            jk.B r11 = jk.C.a.b(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r22 == 0) goto Lb0
            long r16 = r22.longValue()
            r18 = 0
            int r5 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r5 <= 0) goto Lb0
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r22.toString()
            r9.put(r5, r10)
        Lb0:
            if (r1 == 0) goto Lbe
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lbe:
            if (r2 == 0) goto Lcc
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc7
            goto Lcc
        Lc7:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lcc:
            r3.getClass()
            r12.f83260a = r3
            java.lang.String r1 = "DELETE"
            r12.f83261b = r1
            java.lang.String r2 = "DELETE /v1/me/social/profile/blocked-profiles"
            r12.f83262c = r2
            r12.f83265f = r7
            y9.k r5 = r0.f83356a
            r7 = r8
            r8 = 0
            r10 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/social/profile/blocked-profiles"
            r20 = r7
            r7 = r1
            r1 = r20
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Lf0
            goto L190
        Lf0:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf5:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L105
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            goto L106
        L101:
            r2 = r7
            goto L164
        L103:
            r2 = r7
            goto L15a
        L105:
            r8 = r1
        L106:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            x9.R1 r9 = new x9.R1     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83260a = r5     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83261b = r7     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83262c = r3     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83265f = r0     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            if (r0 != r4) goto L11f
            goto L190
        L11f:
            r2 = r7
        L120:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L150
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L150
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83260a = r0
            r12.f83261b = r1
            r12.f83262c = r1
            r12.f83265f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L14d
            goto L190
        L14d:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L150:
            if (r3 == 0) goto L155
            r3.close()
        L155:
            return r0
        L156:
            r0 = move-exception
            goto L101
        L158:
            r0 = move-exception
            goto L103
        L15a:
            r5.getClass()     // Catch: java.lang.Throwable -> L163
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L163
            r0.getMessage()     // Catch: java.lang.Throwable -> L163
            throw r0     // Catch: java.lang.Throwable -> L163
        L163:
            r0 = move-exception
        L164:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L194
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L194
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83260a = r0
            r12.f83261b = r1
            r12.f83262c = r1
            r12.f83265f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L191
        L190:
            return r4
        L191:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L199
        L194:
            if (r3 == 0) goto L199
            r3.close()
        L199:
            throw r0
    }

    @Override // p495y9.n
    public final java.lang.Object c(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.List r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.G1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.G1 r4 = (p474x9.G1) r4
            int r5 = r4.f83111f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83111f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.G1 r4 = new x9.G1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83109d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83111f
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
            java.lang.Object r0 = r12.f83106a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L191
        L4a:
            java.lang.Object r0 = r12.f83106a
            p020ai.r.b(r3)
            goto L14d
        L51:
            java.lang.Object r0 = r12.f83108c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83107b
            java.lang.Object r0 = r12.f83106a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L120
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L164
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L15a
        L6f:
            java.lang.Object r0 = r12.f83108c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83107b
            java.lang.Object r2 = r12.f83106a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Lf5
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = o(r26)
            java.util.regex.Pattern r9 = jk.w.f61470e
            jk.w r9 = jk.w.a.b(r25)
            jk.B r11 = jk.C.a.b(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r22 == 0) goto Lb0
            long r16 = r22.longValue()
            r18 = 0
            int r5 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r5 <= 0) goto Lb0
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r22.toString()
            r9.put(r5, r10)
        Lb0:
            if (r1 == 0) goto Lbe
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lbe:
            if (r2 == 0) goto Lcc
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc7
            goto Lcc
        Lc7:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lcc:
            r3.getClass()
            r12.f83106a = r3
            java.lang.String r1 = "DELETE"
            r12.f83107b = r1
            java.lang.String r2 = "DELETE /v1/me/social/profile/pending-followers"
            r12.f83108c = r2
            r12.f83111f = r7
            y9.k r5 = r0.f83356a
            r7 = r8
            r8 = 0
            r10 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/social/profile/pending-followers"
            r20 = r7
            r7 = r1
            r1 = r20
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Lf0
            goto L190
        Lf0:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf5:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L105
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            goto L106
        L101:
            r2 = r7
            goto L164
        L103:
            r2 = r7
            goto L15a
        L105:
            r8 = r1
        L106:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            x9.F1 r9 = new x9.F1     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83106a = r5     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83107b = r7     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83108c = r3     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83111f = r0     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            if (r0 != r4) goto L11f
            goto L190
        L11f:
            r2 = r7
        L120:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L150
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L150
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83106a = r0
            r12.f83107b = r1
            r12.f83108c = r1
            r12.f83111f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L14d
            goto L190
        L14d:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L150:
            if (r3 == 0) goto L155
            r3.close()
        L155:
            return r0
        L156:
            r0 = move-exception
            goto L101
        L158:
            r0 = move-exception
            goto L103
        L15a:
            r5.getClass()     // Catch: java.lang.Throwable -> L163
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L163
            r0.getMessage()     // Catch: java.lang.Throwable -> L163
            throw r0     // Catch: java.lang.Throwable -> L163
        L163:
            r0 = move-exception
        L164:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L194
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L194
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83106a = r0
            r12.f83107b = r1
            r12.f83108c = r1
            r12.f83111f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L191
        L190:
            return r4
        L191:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L199
        L194:
            if (r3 == 0) goto L199
            r3.close()
        L199:
            throw r0
    }

    @Override // p495y9.n
    public final java.lang.Object d(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.List r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.C1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.C1 r4 = (p474x9.C1) r4
            int r5 = r4.f83062f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83062f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.C1 r4 = new x9.C1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83060d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83062f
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
            java.lang.Object r0 = r12.f83057a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L191
        L4a:
            java.lang.Object r0 = r12.f83057a
            p020ai.r.b(r3)
            goto L14d
        L51:
            java.lang.Object r0 = r12.f83059c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83058b
            java.lang.Object r0 = r12.f83057a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L120
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L164
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L15a
        L6f:
            java.lang.Object r0 = r12.f83059c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83058b
            java.lang.Object r2 = r12.f83057a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Lf5
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = o(r26)
            java.util.regex.Pattern r9 = jk.w.f61470e
            jk.w r9 = jk.w.a.b(r25)
            jk.B r11 = jk.C.a.b(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r22 == 0) goto Lb0
            long r16 = r22.longValue()
            r18 = 0
            int r5 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r5 <= 0) goto Lb0
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r22.toString()
            r9.put(r5, r10)
        Lb0:
            if (r1 == 0) goto Lbe
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lbe:
            if (r2 == 0) goto Lcc
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc7
            goto Lcc
        Lc7:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lcc:
            r3.getClass()
            r12.f83057a = r3
            java.lang.String r1 = "DELETE"
            r12.f83058b = r1
            java.lang.String r2 = "DELETE /v1/me/social/profile/pending-followees"
            r12.f83059c = r2
            r12.f83062f = r7
            y9.k r5 = r0.f83356a
            r7 = r8
            r8 = 0
            r10 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/social/profile/pending-followees"
            r20 = r7
            r7 = r1
            r1 = r20
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Lf0
            goto L190
        Lf0:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf5:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L105
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            goto L106
        L101:
            r2 = r7
            goto L164
        L103:
            r2 = r7
            goto L15a
        L105:
            r8 = r1
        L106:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            x9.B1 r9 = new x9.B1     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83057a = r5     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83058b = r7     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83059c = r3     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83062f = r0     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            if (r0 != r4) goto L11f
            goto L190
        L11f:
            r2 = r7
        L120:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L150
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L150
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83057a = r0
            r12.f83058b = r1
            r12.f83059c = r1
            r12.f83062f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L14d
            goto L190
        L14d:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L150:
            if (r3 == 0) goto L155
            r3.close()
        L155:
            return r0
        L156:
            r0 = move-exception
            goto L101
        L158:
            r0 = move-exception
            goto L103
        L15a:
            r5.getClass()     // Catch: java.lang.Throwable -> L163
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L163
            r0.getMessage()     // Catch: java.lang.Throwable -> L163
            throw r0     // Catch: java.lang.Throwable -> L163
        L163:
            r0 = move-exception
        L164:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L194
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L194
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83057a = r0
            r12.f83058b = r1
            r12.f83059c = r1
            r12.f83062f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L191
        L190:
            return r4
        L191:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L199
        L194:
            if (r3 == 0) goto L199
            r3.close()
        L199:
            throw r0
    }

    @Override // p495y9.n
    public final java.lang.Object e(java.lang.Long r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.util.Map r28, p150gi.c r29) {
            r23 = this;
            r0 = r23
            r1 = r25
            r2 = r26
            r3 = r29
            boolean r4 = r3 instanceof p474x9.Y1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.Y1 r4 = (p474x9.Y1) r4
            int r5 = r4.f83346f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83346f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.Y1 r4 = new x9.Y1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83344d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83346f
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
            java.lang.Object r0 = r12.f83341a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L1b1
        L4a:
            java.lang.Object r0 = r12.f83341a
            p020ai.r.b(r3)
            goto L16d
        L51:
            java.lang.Object r0 = r12.f83343c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83342b
            java.lang.Object r0 = r12.f83341a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L140
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L184
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L17a
        L6f:
            java.lang.Object r0 = r12.f83343c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83342b
            java.lang.Object r2 = r12.f83341a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto L115
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.util.Set r5 = r28.entrySet()
            r16 = r5
            java.lang.Iterable r16 = (java.lang.Iterable) r16
            Fj.q r5 = new Fj.q
            r9 = 6
            r5.<init>(r9)
            r19 = 0
            r21 = 30
            java.lang.String r17 = ","
            r18 = 0
            r20 = r5
            java.lang.String r5 = p042bi.v.j0(r16, r17, r18, r19, r20, r21)
            java.lang.String r9 = "{\"attributes\":{"
            java.lang.String r10 = "}}"
            java.lang.String r5 = F9.j.c(r9, r5, r10)
            java.util.regex.Pattern r9 = jk.w.f61470e
            jk.w r9 = jk.w.a.b(r27)
            jk.B r11 = jk.C.a.b(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r24 == 0) goto Ld0
            long r16 = r24.longValue()
            r18 = 0
            int r5 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r5 <= 0) goto Ld0
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r24.toString()
            r9.put(r5, r10)
        Ld0:
            if (r1 == 0) goto Lde
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Ld9
            goto Lde
        Ld9:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lde:
            if (r2 == 0) goto Lec
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Le7
            goto Lec
        Le7:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lec:
            r3.getClass()
            r12.f83341a = r3
            java.lang.String r1 = "PATCH"
            r12.f83342b = r1
            java.lang.String r2 = "PATCH /v1/me/social/profile"
            r12.f83343c = r2
            r12.f83346f = r7
            y9.k r5 = r0.f83356a
            r7 = r8
            r8 = 0
            r10 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/social/profile"
            r22 = r7
            r7 = r1
            r1 = r22
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto L110
            goto L1b0
        L110:
            r22 = r5
            r5 = r3
            r3 = r22
        L115:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L125
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L176 java.lang.Exception -> L178
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L176 java.lang.Exception -> L178
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L176 java.lang.Exception -> L178
            goto L126
        L121:
            r2 = r7
            goto L184
        L123:
            r2 = r7
            goto L17a
        L125:
            r8 = r1
        L126:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L176 java.lang.Exception -> L178
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L176 java.lang.Exception -> L178
            x9.X1 r9 = new x9.X1     // Catch: java.lang.Throwable -> L176 java.lang.Exception -> L178
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L176 java.lang.Exception -> L178
            r12.f83341a = r5     // Catch: java.lang.Throwable -> L176 java.lang.Exception -> L178
            r12.f83342b = r7     // Catch: java.lang.Throwable -> L176 java.lang.Exception -> L178
            r12.f83343c = r3     // Catch: java.lang.Throwable -> L176 java.lang.Exception -> L178
            r12.f83346f = r0     // Catch: java.lang.Throwable -> L176 java.lang.Exception -> L178
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L176 java.lang.Exception -> L178
            if (r0 != r4) goto L13f
            goto L1b0
        L13f:
            r2 = r7
        L140:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L170
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L170
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83341a = r0
            r12.f83342b = r1
            r12.f83343c = r1
            r12.f83346f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L16d
            goto L1b0
        L16d:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L170:
            if (r3 == 0) goto L175
            r3.close()
        L175:
            return r0
        L176:
            r0 = move-exception
            goto L121
        L178:
            r0 = move-exception
            goto L123
        L17a:
            r5.getClass()     // Catch: java.lang.Throwable -> L183
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L183
            r0.getMessage()     // Catch: java.lang.Throwable -> L183
            throw r0     // Catch: java.lang.Throwable -> L183
        L183:
            r0 = move-exception
        L184:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L1b4
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L1b4
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83341a = r0
            r12.f83342b = r1
            r12.f83343c = r1
            r12.f83346f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L1b1
        L1b0:
            return r4
        L1b1:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1b9
        L1b4:
            if (r3 == 0) goto L1b9
            r3.close()
        L1b9:
            throw r0
    }

    @Override // p495y9.n
    public final java.lang.Object f(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, p150gi.c r24) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r24
            boolean r4 = r3 instanceof p474x9.M1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.M1 r4 = (p474x9.M1) r4
            int r5 = r4.f83192f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83192f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.M1 r4 = new x9.M1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83190d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83192f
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
            java.lang.Object r0 = r12.f83187a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L1aa
        L49:
            java.lang.Object r0 = r12.f83187a
            p020ai.r.b(r3)
            goto L166
        L50:
            java.lang.Object r0 = r12.f83189c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83188b
            java.lang.Object r0 = r12.f83187a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r0 = r3
            r3 = r1
            r1 = 0
            goto L139
        L64:
            r0 = move-exception
            r3 = r1
            r1 = 0
            goto L17d
        L69:
            r0 = move-exception
            r3 = r1
            r1 = 0
            goto L173
        L6e:
            java.lang.Object r0 = r12.f83189c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83188b
            java.lang.Object r2 = r12.f83187a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = 0
            r2 = r0
            r0 = r6
            goto L10e
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r9 = "l"
            r10 = r23
            r5.<init>(r9, r10)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r10 = "extend"
            java.lang.String r11 = "followState,pendingFollowersCount"
            r9.<init>(r10, r11)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r11 = "include"
            java.lang.String r6 = "followers,followees,pending-followers,shared-playlists,listening-to"
            r10.<init>(r11, r6)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r11 = "relate[playlists]"
            java.lang.String r8 = "library"
            r6.<init>(r11, r8)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r5, r9, r10, r6}
            java.util.Map r10 = p042bi.H.s(r5)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r20 == 0) goto Lcd
            long r5 = r20.longValue()
            r16 = 0
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r5 <= 0) goto Lcd
            java.lang.String r5 = "X-Dsid"
            java.lang.String r6 = r20.toString()
            r9.put(r5, r6)
        Lcd:
            if (r1 == 0) goto Ldb
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Ld6
            goto Ldb
        Ld6:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Ldb:
            if (r2 == 0) goto Le9
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Le4
            goto Le9
        Le4:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Le9:
            r3.getClass()
            r12.f83187a = r3
            java.lang.String r1 = "GET"
            r12.f83188b = r1
            java.lang.String r2 = "GET /v1/me/social/profile"
            r12.f83189c = r2
            r12.f83192f = r7
            y9.k r5 = r0.f83356a
            r8 = 0
            r11 = 0
            java.lang.String r6 = "/v1/me/social/profile"
            r7 = r1
            r0 = 2
            r1 = 0
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto L109
            goto L1a9
        L109:
            r18 = r5
            r5 = r3
            r3 = r18
        L10e:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L11e
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L16f java.lang.Exception -> L171
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L16f java.lang.Exception -> L171
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L16f java.lang.Exception -> L171
            goto L11f
        L11a:
            r2 = r7
            goto L17d
        L11c:
            r2 = r7
            goto L173
        L11e:
            r8 = r1
        L11f:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L16f java.lang.Exception -> L171
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L16f java.lang.Exception -> L171
            x9.L1 r9 = new x9.L1     // Catch: java.lang.Throwable -> L16f java.lang.Exception -> L171
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L16f java.lang.Exception -> L171
            r12.f83187a = r5     // Catch: java.lang.Throwable -> L16f java.lang.Exception -> L171
            r12.f83188b = r7     // Catch: java.lang.Throwable -> L16f java.lang.Exception -> L171
            r12.f83189c = r3     // Catch: java.lang.Throwable -> L16f java.lang.Exception -> L171
            r12.f83192f = r0     // Catch: java.lang.Throwable -> L16f java.lang.Exception -> L171
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L16f java.lang.Exception -> L171
            if (r0 != r4) goto L138
            goto L1a9
        L138:
            r2 = r7
        L139:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L169
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L169
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83187a = r0
            r12.f83188b = r1
            r12.f83189c = r1
            r12.f83192f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L166
            goto L1a9
        L166:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L169:
            if (r3 == 0) goto L16e
            r3.close()
        L16e:
            return r0
        L16f:
            r0 = move-exception
            goto L11a
        L171:
            r0 = move-exception
            goto L11c
        L173:
            r5.getClass()     // Catch: java.lang.Throwable -> L17c
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L17c
            r0.getMessage()     // Catch: java.lang.Throwable -> L17c
            throw r0     // Catch: java.lang.Throwable -> L17c
        L17c:
            r0 = move-exception
        L17d:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L1ad
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L1ad
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83187a = r0
            r12.f83188b = r1
            r12.f83189c = r1
            r12.f83192f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L1aa
        L1a9:
            return r4
        L1aa:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1b2
        L1ad:
            if (r3 == 0) goto L1b2
            r3.close()
        L1b2:
            throw r0
    }

    @Override // p495y9.n
    public final java.lang.Object g(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.List r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.A1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.A1 r4 = (p474x9.A1) r4
            int r5 = r4.f83035f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83035f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.A1 r4 = new x9.A1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83033d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83035f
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
            java.lang.Object r0 = r12.f83030a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L191
        L4a:
            java.lang.Object r0 = r12.f83030a
            p020ai.r.b(r3)
            goto L14d
        L51:
            java.lang.Object r0 = r12.f83032c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83031b
            java.lang.Object r0 = r12.f83030a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L120
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L164
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L15a
        L6f:
            java.lang.Object r0 = r12.f83032c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83031b
            java.lang.Object r2 = r12.f83030a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Lf5
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = o(r26)
            java.util.regex.Pattern r9 = jk.w.f61470e
            jk.w r9 = jk.w.a.b(r25)
            jk.B r11 = jk.C.a.b(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r22 == 0) goto Lb0
            long r16 = r22.longValue()
            r18 = 0
            int r5 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r5 <= 0) goto Lb0
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r22.toString()
            r9.put(r5, r10)
        Lb0:
            if (r1 == 0) goto Lbe
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lbe:
            if (r2 == 0) goto Lcc
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc7
            goto Lcc
        Lc7:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lcc:
            r3.getClass()
            r12.f83030a = r3
            java.lang.String r1 = "POST"
            r12.f83031b = r1
            java.lang.String r2 = "POST /v1/me/social/profile/blocked-profiles"
            r12.f83032c = r2
            r12.f83035f = r7
            y9.k r5 = r0.f83356a
            r7 = r8
            r8 = 0
            r10 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/social/profile/blocked-profiles"
            r20 = r7
            r7 = r1
            r1 = r20
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Lf0
            goto L190
        Lf0:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf5:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L105
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            goto L106
        L101:
            r2 = r7
            goto L164
        L103:
            r2 = r7
            goto L15a
        L105:
            r8 = r1
        L106:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            x9.z1 r9 = new x9.z1     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83030a = r5     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83031b = r7     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83032c = r3     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83035f = r0     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            if (r0 != r4) goto L11f
            goto L190
        L11f:
            r2 = r7
        L120:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L150
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L150
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83030a = r0
            r12.f83031b = r1
            r12.f83032c = r1
            r12.f83035f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L14d
            goto L190
        L14d:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L150:
            if (r3 == 0) goto L155
            r3.close()
        L155:
            return r0
        L156:
            r0 = move-exception
            goto L101
        L158:
            r0 = move-exception
            goto L103
        L15a:
            r5.getClass()     // Catch: java.lang.Throwable -> L163
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L163
            r0.getMessage()     // Catch: java.lang.Throwable -> L163
            throw r0     // Catch: java.lang.Throwable -> L163
        L163:
            r0 = move-exception
        L164:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L194
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L194
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83030a = r0
            r12.f83031b = r1
            r12.f83032c = r1
            r12.f83035f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L191
        L190:
            return r4
        L191:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L199
        L194:
            if (r3 == 0) goto L199
            r3.close()
        L199:
            throw r0
    }

    @Override // p495y9.n
    public final java.lang.Object h(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.HashMap r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.E1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.E1 r4 = (p474x9.E1) r4
            int r5 = r4.f83084f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83084f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.E1 r4 = new x9.E1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83082d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83084f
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
            java.lang.Object r0 = r12.f83079a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L1a4
        L4a:
            java.lang.Object r0 = r12.f83079a
            p020ai.r.b(r3)
            goto L160
        L51:
            java.lang.Object r0 = r12.f83081c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83080b
            java.lang.Object r0 = r12.f83079a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L133
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L177
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L16d
        L6f:
            java.lang.Object r0 = r12.f83081c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83080b
            java.lang.Object r2 = r12.f83079a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto L108
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            gk.r r5 = p474x9.C6790d1.a.f83405a
            r5.getClass()
            fk.L r9 = new fk.L
            fk.o0 r10 = fk.o0.f58340a
            com.apple.android.music.mediaapi.models.internals.Attributes$Companion r11 = com.apple.android.music.mediaapi.models.internals.Attributes.Companion
            bk.c r11 = r11.serializer()
            r9.<init>(r10, r11)
            r10 = r27
            java.lang.String r5 = r5.d(r9, r10)
            java.util.regex.Pattern r9 = jk.w.f61470e
            jk.w r9 = jk.w.a.b(r25)
            jk.B r11 = jk.C.a.b(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r22 == 0) goto Lc4
            long r16 = r22.longValue()
            r18 = 0
            int r5 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r5 <= 0) goto Lc4
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r22.toString()
            r9.put(r5, r10)
        Lc4:
            if (r1 == 0) goto Ld2
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lcd
            goto Ld2
        Lcd:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Ld2:
            if (r2 == 0) goto Le0
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Ldb
            goto Le0
        Ldb:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Le0:
            r3.getClass()
            r12.f83079a = r3
            java.lang.String r1 = "PATCH"
            r12.f83080b = r1
            java.lang.String r2 = "PATCH /v1/me/social/profile"
            r12.f83081c = r2
            r12.f83084f = r7
            y9.k r5 = r0.f83356a
            r0 = r6
            java.lang.String r6 = "/v1/me/social/profile"
            r7 = r8
            r8 = 0
            r10 = r7
            r7 = r1
            r1 = r10
            r10 = r26
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto L103
            goto L1a3
        L103:
            r20 = r5
            r5 = r3
            r3 = r20
        L108:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L118
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L169 java.lang.Exception -> L16b
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L169 java.lang.Exception -> L16b
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L169 java.lang.Exception -> L16b
            goto L119
        L114:
            r2 = r7
            goto L177
        L116:
            r2 = r7
            goto L16d
        L118:
            r8 = r1
        L119:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L169 java.lang.Exception -> L16b
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L169 java.lang.Exception -> L16b
            x9.D1 r9 = new x9.D1     // Catch: java.lang.Throwable -> L169 java.lang.Exception -> L16b
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L169 java.lang.Exception -> L16b
            r12.f83079a = r5     // Catch: java.lang.Throwable -> L169 java.lang.Exception -> L16b
            r12.f83080b = r7     // Catch: java.lang.Throwable -> L169 java.lang.Exception -> L16b
            r12.f83081c = r3     // Catch: java.lang.Throwable -> L169 java.lang.Exception -> L16b
            r12.f83084f = r0     // Catch: java.lang.Throwable -> L169 java.lang.Exception -> L16b
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L169 java.lang.Exception -> L16b
            if (r0 != r4) goto L132
            goto L1a3
        L132:
            r2 = r7
        L133:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L163
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L163
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83079a = r0
            r12.f83080b = r1
            r12.f83081c = r1
            r12.f83084f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L160
            goto L1a3
        L160:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L163:
            if (r3 == 0) goto L168
            r3.close()
        L168:
            return r0
        L169:
            r0 = move-exception
            goto L114
        L16b:
            r0 = move-exception
            goto L116
        L16d:
            r5.getClass()     // Catch: java.lang.Throwable -> L176
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L176
            r0.getMessage()     // Catch: java.lang.Throwable -> L176
            throw r0     // Catch: java.lang.Throwable -> L176
        L176:
            r0 = move-exception
        L177:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L1a7
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L1a7
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83079a = r0
            r12.f83080b = r1
            r12.f83081c = r1
            r12.f83084f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L1a4
        L1a3:
            return r4
        L1a4:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1ac
        L1a7:
            if (r3 == 0) goto L1ac
            r3.close()
        L1ac:
            throw r0
    }

    @Override // p495y9.n
    public final java.lang.Object i(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.List r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.C6852y1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.y1 r4 = (p474x9.C6852y1) r4
            int r5 = r4.f83676f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83676f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.y1 r4 = new x9.y1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83674d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83676f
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
            java.lang.Object r0 = r12.f83671a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L191
        L4a:
            java.lang.Object r0 = r12.f83671a
            p020ai.r.b(r3)
            goto L14d
        L51:
            java.lang.Object r0 = r12.f83673c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83672b
            java.lang.Object r0 = r12.f83671a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L120
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L164
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L15a
        L6f:
            java.lang.Object r0 = r12.f83673c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83672b
            java.lang.Object r2 = r12.f83671a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Lf5
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = o(r26)
            java.util.regex.Pattern r9 = jk.w.f61470e
            jk.w r9 = jk.w.a.b(r25)
            jk.B r11 = jk.C.a.b(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r22 == 0) goto Lb0
            long r16 = r22.longValue()
            r18 = 0
            int r5 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r5 <= 0) goto Lb0
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r22.toString()
            r9.put(r5, r10)
        Lb0:
            if (r1 == 0) goto Lbe
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lbe:
            if (r2 == 0) goto Lcc
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc7
            goto Lcc
        Lc7:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lcc:
            r3.getClass()
            r12.f83671a = r3
            java.lang.String r1 = "POST"
            r12.f83672b = r1
            java.lang.String r2 = "POST /v1/me/social/profile/followers"
            r12.f83673c = r2
            r12.f83676f = r7
            y9.k r5 = r0.f83356a
            r7 = r8
            r8 = 0
            r10 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/social/profile/followers"
            r20 = r7
            r7 = r1
            r1 = r20
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Lf0
            goto L190
        Lf0:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf5:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L105
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            goto L106
        L101:
            r2 = r7
            goto L164
        L103:
            r2 = r7
            goto L15a
        L105:
            r8 = r1
        L106:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            x9.x1 r9 = new x9.x1     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83671a = r5     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83672b = r7     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83673c = r3     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83676f = r0     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            if (r0 != r4) goto L11f
            goto L190
        L11f:
            r2 = r7
        L120:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L150
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L150
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83671a = r0
            r12.f83672b = r1
            r12.f83673c = r1
            r12.f83676f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L14d
            goto L190
        L14d:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L150:
            if (r3 == 0) goto L155
            r3.close()
        L155:
            return r0
        L156:
            r0 = move-exception
            goto L101
        L158:
            r0 = move-exception
            goto L103
        L15a:
            r5.getClass()     // Catch: java.lang.Throwable -> L163
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L163
            r0.getMessage()     // Catch: java.lang.Throwable -> L163
            throw r0     // Catch: java.lang.Throwable -> L163
        L163:
            r0 = move-exception
        L164:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L194
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L194
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83671a = r0
            r12.f83672b = r1
            r12.f83673c = r1
            r12.f83676f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L191
        L190:
            return r4
        L191:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L199
        L194:
            if (r3 == 0) goto L199
            r3.close()
        L199:
            throw r0
    }

    @Override // p495y9.n
    public final java.lang.Object j(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.List r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.K1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.K1 r4 = (p474x9.K1) r4
            int r5 = r4.f83165f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83165f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.K1 r4 = new x9.K1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83163d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83165f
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
            java.lang.Object r0 = r12.f83160a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L191
        L4a:
            java.lang.Object r0 = r12.f83160a
            p020ai.r.b(r3)
            goto L14d
        L51:
            java.lang.Object r0 = r12.f83162c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83161b
            java.lang.Object r0 = r12.f83160a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L120
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L164
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L15a
        L6f:
            java.lang.Object r0 = r12.f83162c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83161b
            java.lang.Object r2 = r12.f83160a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Lf5
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = o(r26)
            java.util.regex.Pattern r9 = jk.w.f61470e
            jk.w r9 = jk.w.a.b(r25)
            jk.B r11 = jk.C.a.b(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r22 == 0) goto Lb0
            long r16 = r22.longValue()
            r18 = 0
            int r5 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r5 <= 0) goto Lb0
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r22.toString()
            r9.put(r5, r10)
        Lb0:
            if (r1 == 0) goto Lbe
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lb9
            goto Lbe
        Lb9:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lbe:
            if (r2 == 0) goto Lcc
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc7
            goto Lcc
        Lc7:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lcc:
            r3.getClass()
            r12.f83160a = r3
            java.lang.String r1 = "POST"
            r12.f83161b = r1
            java.lang.String r2 = "POST /v1/me/social/profile/followees"
            r12.f83162c = r2
            r12.f83165f = r7
            y9.k r5 = r0.f83356a
            r7 = r8
            r8 = 0
            r10 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/social/profile/followees"
            r20 = r7
            r7 = r1
            r1 = r20
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Lf0
            goto L190
        Lf0:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf5:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L105
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            goto L106
        L101:
            r2 = r7
            goto L164
        L103:
            r2 = r7
            goto L15a
        L105:
            r8 = r1
        L106:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            x9.J1 r9 = new x9.J1     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83160a = r5     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83161b = r7     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83162c = r3     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83165f = r0     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            if (r0 != r4) goto L11f
            goto L190
        L11f:
            r2 = r7
        L120:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L150
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L150
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83160a = r0
            r12.f83161b = r1
            r12.f83162c = r1
            r12.f83165f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L14d
            goto L190
        L14d:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L150:
            if (r3 == 0) goto L155
            r3.close()
        L155:
            return r0
        L156:
            r0 = move-exception
            goto L101
        L158:
            r0 = move-exception
            goto L103
        L15a:
            r5.getClass()     // Catch: java.lang.Throwable -> L163
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L163
            r0.getMessage()     // Catch: java.lang.Throwable -> L163
            throw r0     // Catch: java.lang.Throwable -> L163
        L163:
            r0 = move-exception
        L164:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L194
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L194
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83160a = r0
            r12.f83161b = r1
            r12.f83162c = r1
            r12.f83165f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L191
        L190:
            return r4
        L191:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L199
        L194:
            if (r3 == 0) goto L199
            r3.close()
        L199:
            throw r0
    }

    @Override // p495y9.n
    public final java.lang.Object k(java.lang.Long r24, java.lang.String r25, java.lang.String r26, byte[] r27, p150gi.c r28) {
            r23 = this;
            r0 = r23
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r28
            boolean r5 = r4 instanceof p474x9.I1
            if (r5 == 0) goto L1e
            r5 = r4
            x9.I1 r5 = (p474x9.I1) r5
            int r6 = r5.f83138f
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L1e
            int r6 = r6 - r7
            r5.f83138f = r6
        L1c:
            r13 = r5
            goto L24
        L1e:
            x9.I1 r5 = new x9.I1
            r5.<init>(r0, r4)
            goto L1c
        L24:
            java.lang.Object r4 = r13.f83136d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r13.f83138f
            java.lang.String r14 = "POST"
            r15 = 3
            r7 = 4
            r8 = 2
            r9 = 1
            if (r6 == 0) goto L8a
            if (r6 == r9) goto L73
            if (r6 == r8) goto L52
            if (r6 == r15) goto L4b
            if (r6 == r7) goto L42
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L42:
            java.lang.Object r0 = r13.f83133a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r4)
            goto L1ab
        L4b:
            java.lang.Object r0 = r13.f83133a
            p020ai.r.b(r4)
            goto L167
        L52:
            java.lang.Object r0 = r13.f83135c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r13.f83134b
            java.lang.Object r0 = r13.f83133a
            r3 = r0
            x9.d1 r3 = (p474x9.C6790d1) r3
            p020ai.r.b(r4)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6c
            r8 = r2
            r2 = 0
            goto L135
        L65:
            r0 = move-exception
            r8 = r2
            r4 = r3
            r3 = r7
            r2 = 0
            goto L17e
        L6c:
            r0 = move-exception
            r8 = r2
            r4 = r3
            r3 = r7
            r2 = 0
            goto L174
        L73:
            java.lang.Object r0 = r13.f83135c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r13.f83134b
            java.lang.Object r2 = r13.f83133a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r4)
            r3 = r1
            r1 = r0
            r0 = r8
            r8 = r3
            r6 = r4
            r3 = r7
            r4 = r2
            r2 = 0
            goto L107
        L8a:
            p020ai.r.b(r4)
            x9.d1 r4 = p474x9.C6790d1.f83404a
            java.util.regex.Pattern r6 = jk.w.f61470e
            java.lang.String r6 = "application/json"
            jk.w r6 = jk.w.a.b(r6)
            int r11 = r3.length
            java.lang.String r12 = "<this>"
            kotlin.jvm.internal.l.g(r3, r12)
            int r12 = r3.length
            long r7 = (long) r12
            r12 = 0
            long r9 = (long) r12
            r16 = r7
            long r7 = (long) r11
            r20 = r7
            r18 = r9
            kk.b.c(r16, r18, r20)
            jk.B r12 = new jk.B
            r12.<init>(r11, r6, r3)
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            if (r24 == 0) goto Lca
            long r6 = r24.longValue()
            r8 = 0
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 <= 0) goto Lca
            java.lang.String r3 = "X-Dsid"
            java.lang.String r6 = r24.toString()
            r10.put(r3, r6)
        Lca:
            if (r1 == 0) goto Ld8
            boolean r3 = Gj.A.Q(r1)
            if (r3 == 0) goto Ld3
            goto Ld8
        Ld3:
            java.lang.String r3 = "User-Agent"
            r10.put(r3, r1)
        Ld8:
            if (r2 == 0) goto Le6
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Le1
            goto Le6
        Le1:
            java.lang.String r1 = "Authorization"
            r10.put(r1, r2)
        Le6:
            r4.getClass()
            r13.f83133a = r4
            java.lang.String r8 = "POST"
            r13.f83134b = r8
            java.lang.String r1 = "POST /v1/me/social/recommended-friends/find"
            r13.f83135c = r1
            r2 = 1
            r13.f83138f = r2
            y9.k r6 = r0.f83356a
            r9 = 0
            r11 = 0
            java.lang.String r7 = "/v1/me/social/recommended-friends/find"
            r0 = 2
            r2 = 0
            r3 = 4
            java.lang.Object r6 = r6.a(r7, r8, r9, r10, r11, r12, r13)
            if (r6 != r5) goto L107
            goto L1aa
        L107:
            jk.D r6 = (jk.D) r6
            if (r6 == 0) goto L118
            int r7 = r6.f61296d     // Catch: java.lang.Throwable -> L170 java.lang.Exception -> L172
            java.lang.Integer r10 = new java.lang.Integer     // Catch: java.lang.Throwable -> L170 java.lang.Exception -> L172
            r10.<init>(r7)     // Catch: java.lang.Throwable -> L170 java.lang.Exception -> L172
            goto L119
        L113:
            r1 = r6
            goto L17e
        L116:
            r1 = r6
            goto L174
        L118:
            r10 = r2
        L119:
            Xj.c r7 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L170 java.lang.Exception -> L172
            Xj.b r7 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L170 java.lang.Exception -> L172
            x9.H1 r9 = new x9.H1     // Catch: java.lang.Throwable -> L170 java.lang.Exception -> L172
            r9.<init>(r6, r1, r10, r2)     // Catch: java.lang.Throwable -> L170 java.lang.Exception -> L172
            r13.f83133a = r4     // Catch: java.lang.Throwable -> L170 java.lang.Exception -> L172
            r13.f83134b = r8     // Catch: java.lang.Throwable -> L170 java.lang.Exception -> L172
            r13.f83135c = r6     // Catch: java.lang.Throwable -> L170 java.lang.Exception -> L172
            r13.f83138f = r0     // Catch: java.lang.Throwable -> L170 java.lang.Exception -> L172
            java.lang.Object r0 = Nj.C1699g.f(r7, r9, r13)     // Catch: java.lang.Throwable -> L170 java.lang.Exception -> L172
            if (r0 != r5) goto L132
            goto L1aa
        L132:
            r3 = r4
            r1 = r6
            r4 = r0
        L135:
            boolean r0 = r14.equals(r8)
            if (r0 == 0) goto L16a
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L16a
            r3.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r3 = new x9.e1
            r3.<init>(r1, r2)
            r13.f83133a = r4
            r13.f83134b = r2
            r13.f83135c = r2
            r13.f83138f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r3, r13)
            if (r0 != r5) goto L162
            goto L1aa
        L162:
            r22 = r4
            r4 = r0
            r0 = r22
        L167:
            kotlin.Unit r4 = (kotlin.Unit) r4
            return r0
        L16a:
            if (r1 == 0) goto L16f
            r1.close()
        L16f:
            return r4
        L170:
            r0 = move-exception
            goto L113
        L172:
            r0 = move-exception
            goto L116
        L174:
            r4.getClass()     // Catch: java.lang.Throwable -> L17d
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L17d
            r0.getMessage()     // Catch: java.lang.Throwable -> L17d
            throw r0     // Catch: java.lang.Throwable -> L17d
        L17d:
            r0 = move-exception
        L17e:
            boolean r6 = r14.equals(r8)
            if (r6 == 0) goto L1ae
            android.os.Looper r6 = android.os.Looper.myLooper()
            android.os.Looper r7 = android.os.Looper.getMainLooper()
            if (r6 != r7) goto L1ae
            r4.getClass()
            x9.d1 r4 = p474x9.C6790d1.f83404a
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            x9.e1 r6 = new x9.e1
            r6.<init>(r1, r2)
            r13.f83133a = r0
            r13.f83134b = r2
            r13.f83135c = r2
            r13.f83138f = r3
            java.lang.Object r4 = Nj.C1699g.f(r4, r6, r13)
            if (r4 != r5) goto L1ab
        L1aa:
            return r5
        L1ab:
            kotlin.Unit r4 = (kotlin.Unit) r4
            goto L1b3
        L1ae:
            if (r1 == 0) goto L1b3
            r1.close()
        L1b3:
            throw r0
    }

    @Override // p495y9.n
    public final java.lang.Object l(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, p150gi.c r26) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r26
            boolean r4 = r3 instanceof p474x9.O1
            if (r4 == 0) goto L1b
            r4 = r3
            x9.O1 r4 = (p474x9.O1) r4
            int r5 = r4.f83219f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83219f = r5
            goto L20
        L1b:
            x9.O1 r4 = new x9.O1
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83217d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83219f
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
            java.lang.Object r0 = r4.f83214a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L1b7
        L48:
            java.lang.Object r0 = r4.f83214a
            p020ai.r.b(r3)
            goto L177
        L4f:
            java.lang.Object r0 = r4.f83216c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83215b
            java.lang.Object r0 = r4.f83214a
            r6 = r0
            x9.d1 r6 = (p474x9.C6790d1) r6
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L144
        L60:
            r0 = move-exception
            goto L189
        L63:
            r0 = move-exception
            goto L180
        L66:
            java.lang.Object r0 = r4.f83216c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83215b
            java.lang.Object r2 = r4.f83214a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r6 = r2
        L74:
            r2 = r1
            goto L11c
        L77:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r6 = "/v1/social/"
            java.lang.String r13 = "/social-profiles"
            r14 = r23
            java.lang.String r6 = F9.j.c(r6, r14, r13)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r14 = "l"
            r15 = r25
            r13.<init>(r14, r15)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r15 = "ids"
            r8 = r24
            r14.<init>(r15, r8)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r15 = "extend"
            java.lang.String r9 = "followState"
            r8.<init>(r15, r9)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r15 = "include"
            java.lang.String r10 = "followers,followees,shared-playlists,listening-to"
            r9.<init>(r15, r10)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r13, r14, r8, r9}
            java.util.Map r8 = p042bi.H.s(r8)
            java.lang.String r9 = "GET "
            java.lang.String r9 = A.b.e(r9, r6)
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            if (r20 == 0) goto Ld2
            long r13 = r20.longValue()
            r16 = 0
            int r13 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r13 <= 0) goto Ld2
            java.lang.String r13 = "X-Dsid"
            java.lang.String r14 = r20.toString()
            r10.put(r13, r14)
        Ld2:
            if (r1 == 0) goto Le0
            boolean r13 = Gj.A.Q(r1)
            if (r13 == 0) goto Ldb
            goto Le0
        Ldb:
            java.lang.String r13 = "User-Agent"
            r10.put(r13, r1)
        Le0:
            if (r2 == 0) goto Lee
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Le9
            goto Lee
        Le9:
            java.lang.String r1 = "Authorization"
            r10.put(r1, r2)
        Lee:
            r3.getClass()
            r4.f83214a = r3
            java.lang.String r1 = "GET"
            r4.f83215b = r1
            r4.f83216c = r9
            r4.f83219f = r11
            y9.k r0 = r0.f83356a
            r2 = 0
            r11 = 0
            r19 = r0
            r21 = r1
            r22 = r2
            r26 = r4
            r20 = r6
            r24 = r8
            r23 = r10
            r25 = r11
            java.lang.Object r0 = r19.a(r20, r21, r22, r23, r24, r25, r26)
            if (r0 != r5) goto L117
            goto L1b6
        L117:
            r6 = r3
            r3 = r0
            r0 = r9
            goto L74
        L11c:
            r1 = r3
            jk.D r1 = (jk.D) r1
            if (r1 == 0) goto L129
            int r3 = r1.f61296d     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r8.<init>(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L12a
        L129:
            r8 = r12
        L12a:
            Xj.c r3 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            Xj.b r3 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            x9.N1 r9 = new x9.N1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r9.<init>(r1, r0, r8, r12)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83214a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83215b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83216c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r0 = 2
            r4.f83219f = r0     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Object r3 = Nj.C1699g.f(r3, r9, r4)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            if (r3 != r5) goto L144
            goto L1b6
        L144:
            boolean r0 = r7.equals(r2)
            if (r0 == 0) goto L17a
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            if (r0 != r2) goto L17a
            r6.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r2 = new x9.e1
            r2.<init>(r1, r12)
            r4.f83214a = r3
            r4.f83215b = r12
            r4.f83216c = r12
            r1 = 3
            r4.f83219f = r1
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r4)
            if (r0 != r5) goto L172
            goto L1b6
        L172:
            r18 = r3
            r3 = r0
            r0 = r18
        L177:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L17a:
            if (r1 == 0) goto L17f
            r1.close()
        L17f:
            return r3
        L180:
            r6.getClass()     // Catch: java.lang.Throwable -> L60
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L60
            r0.getMessage()     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L189:
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L1ba
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            if (r2 != r3) goto L1ba
            r6.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r3 = new x9.e1
            r3.<init>(r1, r12)
            r4.f83214a = r0
            r4.f83215b = r12
            r4.f83216c = r12
            r1 = 4
            r4.f83219f = r1
            java.lang.Object r3 = Nj.C1699g.f(r2, r3, r4)
            if (r3 != r5) goto L1b7
        L1b6:
            return r5
        L1b7:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1bf
        L1ba:
            if (r1 == 0) goto L1bf
            r1.close()
        L1bf:
            throw r0
    }

    @Override // p495y9.n
    public final java.lang.Object m(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.U1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.U1 r4 = (p474x9.U1) r4
            int r5 = r4.f83292f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83292f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.U1 r4 = new x9.U1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83290d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83292f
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
            java.lang.Object r0 = r12.f83287a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L195
        L4a:
            java.lang.Object r0 = r12.f83287a
            p020ai.r.b(r3)
            goto L151
        L51:
            java.lang.Object r0 = r12.f83289c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83288b
            java.lang.Object r0 = r12.f83287a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L124
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L168
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L15e
        L6f:
            java.lang.Object r0 = r12.f83289c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83288b
            java.lang.Object r2 = r12.f83287a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto Lf9
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.util.List r5 = Bd.c.l(r26)
            java.lang.String r5 = o(r5)
            java.util.regex.Pattern r9 = jk.w.f61470e
            jk.w r9 = jk.w.a.b(r25)
            jk.B r11 = jk.C.a.b(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r22 == 0) goto Lb4
            long r16 = r22.longValue()
            r18 = 0
            int r5 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r5 <= 0) goto Lb4
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r22.toString()
            r9.put(r5, r10)
        Lb4:
            if (r1 == 0) goto Lc2
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Lbd
            goto Lc2
        Lbd:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Lc2:
            if (r2 == 0) goto Ld0
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lcb
            goto Ld0
        Lcb:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Ld0:
            r3.getClass()
            r12.f83287a = r3
            java.lang.String r1 = "DELETE"
            r12.f83288b = r1
            java.lang.String r2 = "DELETE /v1/me/social/profile/followees"
            r12.f83289c = r2
            r12.f83292f = r7
            y9.k r5 = r0.f83356a
            r7 = r8
            r8 = 0
            r10 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/social/profile/followees"
            r20 = r7
            r7 = r1
            r1 = r20
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Lf4
            goto L194
        Lf4:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf9:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L109
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            goto L10a
        L105:
            r2 = r7
            goto L168
        L107:
            r2 = r7
            goto L15e
        L109:
            r8 = r1
        L10a:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            x9.T1 r9 = new x9.T1     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83287a = r5     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83288b = r7     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83289c = r3     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83292f = r0     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            if (r0 != r4) goto L123
            goto L194
        L123:
            r2 = r7
        L124:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L154
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L154
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83287a = r0
            r12.f83288b = r1
            r12.f83289c = r1
            r12.f83292f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L151
            goto L194
        L151:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L154:
            if (r3 == 0) goto L159
            r3.close()
        L159:
            return r0
        L15a:
            r0 = move-exception
            goto L105
        L15c:
            r0 = move-exception
            goto L107
        L15e:
            r5.getClass()     // Catch: java.lang.Throwable -> L167
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L167
            r0.getMessage()     // Catch: java.lang.Throwable -> L167
            throw r0     // Catch: java.lang.Throwable -> L167
        L167:
            r0 = move-exception
        L168:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L198
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L198
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83287a = r0
            r12.f83288b = r1
            r12.f83289c = r1
            r12.f83292f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L195
        L194:
            return r4
        L195:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L19d
        L198:
            if (r3 == 0) goto L19d
            r3.close()
        L19d:
            throw r0
    }

    @Override // p495y9.n
    public final java.lang.Object n(java.lang.Long r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.util.List r28, p150gi.c r29) {
            r23 = this;
            r0 = r23
            r1 = r25
            r2 = r26
            r3 = r29
            boolean r4 = r3 instanceof p474x9.W1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.W1 r4 = (p474x9.W1) r4
            int r5 = r4.f83319f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83319f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.W1 r4 = new x9.W1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83317d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83319f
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
            java.lang.Object r0 = r12.f83314a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L1ae
        L4a:
            java.lang.Object r0 = r12.f83314a
            p020ai.r.b(r3)
            goto L16a
        L51:
            java.lang.Object r0 = r12.f83316c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83315b
            java.lang.Object r0 = r12.f83314a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L13d
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L181
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L177
        L6f:
            java.lang.Object r0 = r12.f83316c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83315b
            java.lang.Object r2 = r12.f83314a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto L112
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            r16 = r28
            java.lang.Iterable r16 = (java.lang.Iterable) r16
            Fj.o r5 = new Fj.o
            r9 = 11
            r5.<init>(r9)
            r19 = 0
            r21 = 30
            java.lang.String r17 = ","
            r18 = 0
            r20 = r5
            java.lang.String r5 = p042bi.v.j0(r16, r17, r18, r19, r20, r21)
            java.lang.String r9 = "{\"data\":["
            java.lang.String r10 = "]}"
            java.lang.String r5 = F9.j.c(r9, r5, r10)
            java.util.regex.Pattern r9 = jk.w.f61470e
            jk.w r9 = jk.w.a.b(r27)
            jk.B r11 = jk.C.a.b(r5, r9)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r24 == 0) goto Lcd
            long r16 = r24.longValue()
            r18 = 0
            int r5 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r5 <= 0) goto Lcd
            java.lang.String r5 = "X-Dsid"
            java.lang.String r10 = r24.toString()
            r9.put(r5, r10)
        Lcd:
            if (r1 == 0) goto Ldb
            boolean r5 = Gj.A.Q(r1)
            if (r5 == 0) goto Ld6
            goto Ldb
        Ld6:
            java.lang.String r5 = "User-Agent"
            r9.put(r5, r1)
        Ldb:
            if (r2 == 0) goto Le9
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Le4
            goto Le9
        Le4:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Le9:
            r3.getClass()
            r12.f83314a = r3
            java.lang.String r1 = "PUT"
            r12.f83315b = r1
            java.lang.String r2 = "PUT /v1/me/social/profile/shared-playlists"
            r12.f83316c = r2
            r12.f83319f = r7
            y9.k r5 = r0.f83356a
            r7 = r8
            r8 = 0
            r10 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/social/profile/shared-playlists"
            r22 = r7
            r7 = r1
            r1 = r22
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto L10d
            goto L1ad
        L10d:
            r22 = r5
            r5 = r3
            r3 = r22
        L112:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L122
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L173 java.lang.Exception -> L175
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L173 java.lang.Exception -> L175
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L173 java.lang.Exception -> L175
            goto L123
        L11e:
            r2 = r7
            goto L181
        L120:
            r2 = r7
            goto L177
        L122:
            r8 = r1
        L123:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L173 java.lang.Exception -> L175
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L173 java.lang.Exception -> L175
            x9.V1 r9 = new x9.V1     // Catch: java.lang.Throwable -> L173 java.lang.Exception -> L175
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L173 java.lang.Exception -> L175
            r12.f83314a = r5     // Catch: java.lang.Throwable -> L173 java.lang.Exception -> L175
            r12.f83315b = r7     // Catch: java.lang.Throwable -> L173 java.lang.Exception -> L175
            r12.f83316c = r3     // Catch: java.lang.Throwable -> L173 java.lang.Exception -> L175
            r12.f83319f = r0     // Catch: java.lang.Throwable -> L173 java.lang.Exception -> L175
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L173 java.lang.Exception -> L175
            if (r0 != r4) goto L13c
            goto L1ad
        L13c:
            r2 = r7
        L13d:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L16d
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L16d
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83314a = r0
            r12.f83315b = r1
            r12.f83316c = r1
            r12.f83319f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L16a
            goto L1ad
        L16a:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L16d:
            if (r3 == 0) goto L172
            r3.close()
        L172:
            return r0
        L173:
            r0 = move-exception
            goto L11e
        L175:
            r0 = move-exception
            goto L120
        L177:
            r5.getClass()     // Catch: java.lang.Throwable -> L180
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L180
            r0.getMessage()     // Catch: java.lang.Throwable -> L180
            throw r0     // Catch: java.lang.Throwable -> L180
        L180:
            r0 = move-exception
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
            r12.f83314a = r0
            r12.f83315b = r1
            r12.f83316c = r1
            r12.f83319f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L1ae
        L1ad:
            return r4
        L1ae:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1b6
        L1b1:
            if (r3 == 0) goto L1b6
            r3.close()
        L1b6:
            throw r0
    }
}
