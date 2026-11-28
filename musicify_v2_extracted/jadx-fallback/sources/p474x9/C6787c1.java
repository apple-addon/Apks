package p474x9;

/* JADX INFO: renamed from: x9.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6787c1 implements p495y9.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p495y9.k f83394a;

    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<x9.c1> r1 = p474x9.C6787c1.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public C6787c1(p495y9.k r1) {
            r0 = this;
            r0.<init>()
            r0.f83394a = r1
            return
    }

    @Override // p495y9.j
    public final java.lang.Object a(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.util.LinkedHashMap r23, boolean r24, p150gi.c r25) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r25
            boolean r4 = r3 instanceof p474x9.R0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.R0 r4 = (p474x9.R0) r4
            int r5 = r4.f83247f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83247f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.R0 r4 = new x9.R0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83245d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83247f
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
            java.lang.Object r0 = r12.f83242a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L1c0
        L4a:
            java.lang.Object r0 = r12.f83242a
            p020ai.r.b(r3)
            goto L17c
        L51:
            java.lang.Object r0 = r12.f83244c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83243b
            java.lang.Object r0 = r12.f83242a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            r0 = r3
            r3 = r1
            r1 = r8
            goto L14f
        L65:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L193
        L6a:
            r0 = move-exception
            r3 = r1
            r1 = r8
            goto L189
        L6f:
            java.lang.Object r0 = r12.f83244c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83243b
            java.lang.Object r2 = r12.f83242a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r1 = r8
            r2 = r0
            r0 = r6
            goto L124
        L83:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            if (r24 == 0) goto L93
            java.lang.String r5 = "Cache-Control"
            java.lang.String r9 = "no-cache"
            java.util.Map r5 = F9.d.a(r5, r9)
            goto L94
        L93:
            r5 = r8
        L94:
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            if (r20 == 0) goto Lae
            long r10 = r20.longValue()
            r16 = 0
            int r10 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r10 <= 0) goto Lae
            java.lang.String r10 = "X-Dsid"
            java.lang.String r11 = r20.toString()
            r9.put(r10, r11)
        Lae:
            if (r1 == 0) goto Lbc
            boolean r10 = Gj.A.Q(r1)
            if (r10 == 0) goto Lb7
            goto Lbc
        Lb7:
            java.lang.String r10 = "User-Agent"
            r9.put(r10, r1)
        Lbc:
            if (r2 == 0) goto Lca
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lc5
            goto Lca
        Lc5:
            java.lang.String r1 = "Authorization"
            r9.put(r1, r2)
        Lca:
            if (r5 == 0) goto Lf9
            java.util.Set r1 = r5.entrySet()
            java.util.Iterator r1 = r1.iterator()
        Ld4:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lf9
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r5 = r2.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Ld4
            boolean r10 = Gj.A.Q(r2)
            if (r10 == 0) goto Lf5
            goto Ld4
        Lf5:
            r9.put(r5, r2)
            goto Ld4
        Lf9:
            r3.getClass()
            x9.d1 r1 = p474x9.C6790d1.f83404a
            r12.f83242a = r3
            java.lang.String r1 = "GET"
            r12.f83243b = r1
            java.lang.String r2 = "GET /v1/me/recent/played"
            r12.f83244c = r2
            r12.f83247f = r7
            y9.k r5 = r0.f83394a
            r7 = r8
            r8 = 0
            r11 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/recent/played"
            r10 = r7
            r7 = r1
            r1 = r10
            r10 = r23
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto L11f
            goto L1bf
        L11f:
            r18 = r5
            r5 = r3
            r3 = r18
        L124:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L134
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L185 java.lang.Exception -> L187
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L185 java.lang.Exception -> L187
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L185 java.lang.Exception -> L187
            goto L135
        L130:
            r2 = r7
            goto L193
        L132:
            r2 = r7
            goto L189
        L134:
            r8 = r1
        L135:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L185 java.lang.Exception -> L187
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L185 java.lang.Exception -> L187
            x9.Q0 r9 = new x9.Q0     // Catch: java.lang.Throwable -> L185 java.lang.Exception -> L187
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L185 java.lang.Exception -> L187
            r12.f83242a = r5     // Catch: java.lang.Throwable -> L185 java.lang.Exception -> L187
            r12.f83243b = r7     // Catch: java.lang.Throwable -> L185 java.lang.Exception -> L187
            r12.f83244c = r3     // Catch: java.lang.Throwable -> L185 java.lang.Exception -> L187
            r12.f83247f = r0     // Catch: java.lang.Throwable -> L185 java.lang.Exception -> L187
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L185 java.lang.Exception -> L187
            if (r0 != r4) goto L14e
            goto L1bf
        L14e:
            r2 = r7
        L14f:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L17f
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L17f
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83242a = r0
            r12.f83243b = r1
            r12.f83244c = r1
            r12.f83247f = r15
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L17c
            goto L1bf
        L17c:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L17f:
            if (r3 == 0) goto L184
            r3.close()
        L184:
            return r0
        L185:
            r0 = move-exception
            goto L130
        L187:
            r0 = move-exception
            goto L132
        L189:
            r5.getClass()     // Catch: java.lang.Throwable -> L192
            x9.d1 r6 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L192
            r0.getMessage()     // Catch: java.lang.Throwable -> L192
            throw r0     // Catch: java.lang.Throwable -> L192
        L192:
            r0 = move-exception
        L193:
            boolean r2 = r13.equals(r2)
            if (r2 == 0) goto L1c3
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r2 != r6) goto L1c3
            r5.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r3, r1)
            r12.f83242a = r0
            r12.f83243b = r1
            r12.f83244c = r1
            r12.f83247f = r14
            java.lang.Object r3 = Nj.C1699g.f(r2, r5, r12)
            if (r3 != r4) goto L1c0
        L1bf:
            return r4
        L1c0:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1c8
        L1c3:
            if (r3 == 0) goto L1c8
            r3.close()
        L1c8:
            throw r0
    }

    @Override // p495y9.j
    public final java.lang.Object b(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.util.LinkedHashMap r23, p150gi.c r24) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r24
            boolean r4 = r3 instanceof p474x9.X0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.X0 r4 = (p474x9.X0) r4
            int r5 = r4.f83328f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83328f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.X0 r4 = new x9.X0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83326d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83328f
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
            java.lang.Object r0 = r12.f83323a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L183
        L4a:
            java.lang.Object r0 = r12.f83323a
            p020ai.r.b(r3)
            goto L13f
        L51:
            java.lang.Object r0 = r12.f83325c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83324b
            java.lang.Object r0 = r12.f83323a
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
            java.lang.Object r0 = r12.f83325c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83324b
            java.lang.Object r2 = r12.f83323a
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
            r12.f83323a = r3
            java.lang.String r1 = "GET"
            r12.f83324b = r1
            java.lang.String r2 = "GET /v1/me/recommendations/modules"
            r12.f83325c = r2
            r12.f83328f = r7
            y9.k r5 = r0.f83394a
            r7 = r8
            r8 = 0
            r11 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/recommendations/modules"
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
            x9.W0 r9 = new x9.W0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83323a = r5     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83324b = r7     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83325c = r3     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83328f = r0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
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
            r12.f83323a = r0
            r12.f83324b = r1
            r12.f83325c = r1
            r12.f83328f = r15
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
            r12.f83323a = r0
            r12.f83324b = r1
            r12.f83325c = r1
            r12.f83328f = r14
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

    @Override // p495y9.j
    public final java.lang.Object c(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.util.LinkedHashMap r23, jk.B r24, p150gi.c r25) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r25
            boolean r4 = r3 instanceof p474x9.T0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.T0 r4 = (p474x9.T0) r4
            int r5 = r4.f83274f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83274f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.T0 r4 = new x9.T0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83272d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83274f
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
            java.lang.Object r0 = r12.f83269a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L184
        L4a:
            java.lang.Object r0 = r12.f83269a
            p020ai.r.b(r3)
            goto L140
        L51:
            java.lang.Object r0 = r12.f83271c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83270b
            java.lang.Object r0 = r12.f83269a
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
            java.lang.Object r0 = r12.f83271c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83270b
            java.lang.Object r2 = r12.f83269a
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
            r12.f83269a = r3
            java.lang.String r1 = "POST"
            r12.f83270b = r1
            java.lang.String r2 = "POST /v1/me/recommendations/suggested"
            r12.f83271c = r2
            r12.f83274f = r7
            y9.k r5 = r0.f83394a
            r0 = r6
            java.lang.String r6 = "/v1/me/recommendations/suggested"
            r7 = r8
            r8 = 0
            r10 = r7
            r7 = r1
            r1 = r10
            r10 = r23
            r11 = r24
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
            x9.S0 r9 = new x9.S0     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r12.f83269a = r5     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r12.f83270b = r7     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r12.f83271c = r3     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
            r12.f83274f = r0     // Catch: java.lang.Throwable -> L149 java.lang.Exception -> L14b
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
            r12.f83269a = r0
            r12.f83270b = r1
            r12.f83271c = r1
            r12.f83274f = r15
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
            r12.f83269a = r0
            r12.f83270b = r1
            r12.f83271c = r1
            r12.f83274f = r14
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

    @Override // p495y9.j
    public final java.lang.Object d(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.Z0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.Z0 r4 = (p474x9.Z0) r4
            int r5 = r4.f83355f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83355f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.Z0 r4 = new x9.Z0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83353d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83355f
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
            java.lang.Object r0 = r12.f83350a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L197
        L4a:
            java.lang.Object r0 = r12.f83350a
            p020ai.r.b(r3)
            goto L153
        L51:
            java.lang.Object r0 = r12.f83352c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83351b
            java.lang.Object r0 = r12.f83350a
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
            java.lang.Object r0 = r12.f83352c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83351b
            java.lang.Object r2 = r12.f83350a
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
            java.lang.String r5 = "/v1/me/recommendations/"
            java.lang.String r9 = "/view/see-all"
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
            r12.f83350a = r3
            java.lang.String r1 = "GET"
            r12.f83351b = r1
            r12.f83352c = r9
            r12.f83355f = r7
            y9.k r0 = r0.f83394a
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
            x9.Y0 r9 = new x9.Y0     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83350a = r5     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83351b = r7     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83352c = r3     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83355f = r0     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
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
            r12.f83350a = r3
            r12.f83351b = r2
            r12.f83352c = r2
            r12.f83355f = r15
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
            r12.f83350a = r0
            r12.f83351b = r2
            r12.f83352c = r2
            r12.f83355f = r14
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

    @Override // p495y9.j
    public final java.lang.Object e(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.C6784b1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.b1 r4 = (p474x9.C6784b1) r4
            int r5 = r4.f83384f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83384f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.b1 r4 = new x9.b1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83382d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83384f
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
            java.lang.Object r0 = r12.f83379a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L195
        L4a:
            java.lang.Object r0 = r12.f83379a
            p020ai.r.b(r3)
            goto L151
        L51:
            java.lang.Object r0 = r12.f83381c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83380b
            java.lang.Object r0 = r12.f83379a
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
            java.lang.Object r0 = r12.f83381c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83380b
            java.lang.Object r2 = r12.f83379a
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
            java.lang.String r5 = "/v1/me/recommendations/"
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
            r12.f83379a = r3
            java.lang.String r1 = "GET"
            r12.f83380b = r1
            r12.f83381c = r9
            r12.f83384f = r7
            y9.k r0 = r0.f83394a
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
            x9.a1 r9 = new x9.a1     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83379a = r5     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83380b = r7     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83381c = r3     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
            r12.f83384f = r0     // Catch: java.lang.Throwable -> L15a java.lang.Exception -> L15c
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
            r12.f83379a = r3
            r12.f83380b = r2
            r12.f83381c = r2
            r12.f83384f = r15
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
            r12.f83379a = r0
            r12.f83380b = r2
            r12.f83381c = r2
            r12.f83384f = r14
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

    @Override // p495y9.j
    public final java.lang.Object f(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.util.LinkedHashMap r23, p150gi.c r24) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r24
            boolean r4 = r3 instanceof p474x9.V0
            if (r4 == 0) goto L1c
            r4 = r3
            x9.V0 r4 = (p474x9.V0) r4
            int r5 = r4.f83301f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83301f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.V0 r4 = new x9.V0
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83299d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83301f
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
            java.lang.Object r0 = r12.f83296a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L183
        L4a:
            java.lang.Object r0 = r12.f83296a
            p020ai.r.b(r3)
            goto L13f
        L51:
            java.lang.Object r0 = r12.f83298c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83297b
            java.lang.Object r0 = r12.f83296a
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
            java.lang.Object r0 = r12.f83298c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83297b
            java.lang.Object r2 = r12.f83296a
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
            r12.f83296a = r3
            java.lang.String r1 = "GET"
            r12.f83297b = r1
            java.lang.String r2 = "GET /v1/me/recommendations"
            r12.f83298c = r2
            r12.f83301f = r7
            y9.k r5 = r0.f83394a
            r7 = r8
            r8 = 0
            r11 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/recommendations"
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
            x9.U0 r9 = new x9.U0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83296a = r5     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83297b = r7     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83298c = r3     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83301f = r0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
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
            r12.f83296a = r0
            r12.f83297b = r1
            r12.f83298c = r1
            r12.f83301f = r15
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
            r12.f83296a = r0
            r12.f83297b = r1
            r12.f83298c = r1
            r12.f83301f = r14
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
