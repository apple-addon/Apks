package p474x9;

/* JADX INFO: renamed from: x9.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6791e implements p495y9.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p495y9.k f83406a;

    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<x9.e> r1 = p474x9.C6791e.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public C6791e(p495y9.k r1) {
            r0 = this;
            r0.<init>()
            r0.f83406a = r1
            return
    }

    public static java.util.Map c(java.util.LinkedHashMap r4) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        Ld:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            if (r1 == 0) goto L29
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r2, r1)
            goto L2a
        L29:
            r3 = 0
        L2a:
            if (r3 == 0) goto Ld
            r0.add(r3)
            goto Ld
        L30:
            java.util.Map r4 = p042bi.H.y(r0)
            return r4
    }

    @Override // p495y9.g
    public final java.lang.Object a(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r27
            boolean r4 = r3 instanceof p474x9.C6782b
            if (r4 == 0) goto L1b
            r4 = r3
            x9.b r4 = (p474x9.C6782b) r4
            int r5 = r4.f83375f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83375f = r5
            goto L20
        L1b:
            x9.b r4 = new x9.b
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83373d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83375f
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
            java.lang.Object r0 = r4.f83370a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L1ab
        L48:
            java.lang.Object r0 = r4.f83370a
            p020ai.r.b(r3)
            goto L16c
        L4f:
            java.lang.Object r0 = r4.f83372c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83371b
            java.lang.Object r0 = r4.f83370a
            r6 = r0
            x9.d1 r6 = (p474x9.C6790d1) r6
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L13a
        L60:
            r0 = move-exception
            goto L17e
        L63:
            r0 = move-exception
            goto L175
        L66:
            java.lang.Object r0 = r4.f83372c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83371b
            java.lang.Object r2 = r4.f83370a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r6 = r2
            r2 = r1
            goto L113
        L77:
            p020ai.r.b(r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r6 = "timezone"
            r13 = r23
            r3.<init>(r6, r13)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r13 = "platform"
            r14 = r24
            r6.<init>(r13, r14)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r14 = "limit"
            r15 = r25
            r13.<init>(r14, r15)
            kotlin.Pair[] r3 = new kotlin.Pair[]{r3, r6, r13}
            java.util.Map r3 = p042bi.H.s(r3)
            r6 = r26
            java.util.LinkedHashMap r3 = p042bi.H.v(r3, r6)
            x9.d1 r6 = p474x9.C6790d1.f83404a
            java.util.Map r3 = c(r3)
            java.util.LinkedHashMap r13 = new java.util.LinkedHashMap
            r13.<init>()
            if (r20 == 0) goto Lc3
            long r14 = r20.longValue()
            r16 = 0
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 <= 0) goto Lc3
            java.lang.String r14 = "X-Dsid"
            java.lang.String r15 = r20.toString()
            r13.put(r14, r15)
        Lc3:
            if (r1 == 0) goto Ld1
            boolean r14 = Gj.A.Q(r1)
            if (r14 == 0) goto Lcc
            goto Ld1
        Lcc:
            java.lang.String r14 = "User-Agent"
            r13.put(r14, r1)
        Ld1:
            if (r2 == 0) goto Ldf
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lda
            goto Ldf
        Lda:
            java.lang.String r1 = "Authorization"
            r13.put(r1, r2)
        Ldf:
            r6.getClass()
            r4.f83370a = r6
            java.lang.String r1 = "GET"
            r4.f83371b = r1
            java.lang.String r2 = "GET /v1/intelligence/playlists/ideas"
            r4.f83372c = r2
            r4.f83375f = r11
            y9.k r0 = r0.f83406a
            r11 = 0
            r14 = 0
            java.lang.String r15 = "/v1/intelligence/playlists/ideas"
            r19 = r0
            r21 = r1
            r24 = r3
            r26 = r4
            r22 = r11
            r23 = r13
            r25 = r14
            r20 = r15
            java.lang.Object r3 = r19.a(r20, r21, r22, r23, r24, r25, r26)
            r0 = r21
            if (r3 != r5) goto L10e
            goto L1aa
        L10e:
            r18 = r2
            r2 = r0
            r0 = r18
        L113:
            r1 = r3
            jk.D r1 = (jk.D) r1
            if (r1 == 0) goto L120
            int r3 = r1.f61296d     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Integer r11 = new java.lang.Integer     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r11.<init>(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L121
        L120:
            r11 = r12
        L121:
            Xj.c r3 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            Xj.b r3 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            x9.a r13 = new x9.a     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r13.<init>(r1, r0, r11, r12)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83370a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83371b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83372c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83375f = r10     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Object r3 = Nj.C1699g.f(r3, r13, r4)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            if (r3 != r5) goto L13a
            goto L1aa
        L13a:
            boolean r0 = r7.equals(r2)
            if (r0 == 0) goto L16f
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            if (r0 != r2) goto L16f
            r6.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r2 = new x9.e1
            r2.<init>(r1, r12)
            r4.f83370a = r3
            r4.f83371b = r12
            r4.f83372c = r12
            r4.f83375f = r9
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r4)
            if (r0 != r5) goto L167
            goto L1aa
        L167:
            r18 = r3
            r3 = r0
            r0 = r18
        L16c:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L16f:
            if (r1 == 0) goto L174
            r1.close()
        L174:
            return r3
        L175:
            r6.getClass()     // Catch: java.lang.Throwable -> L60
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L60
            r0.getMessage()     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L17e:
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L1ae
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            if (r2 != r3) goto L1ae
            r6.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r3 = new x9.e1
            r3.<init>(r1, r12)
            r4.f83370a = r0
            r4.f83371b = r12
            r4.f83372c = r12
            r4.f83375f = r8
            java.lang.Object r3 = Nj.C1699g.f(r2, r3, r4)
            if (r3 != r5) goto L1ab
        L1aa:
            return r5
        L1ab:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1b3
        L1ae:
            if (r1 == 0) goto L1b3
            r1.close()
        L1b3:
            throw r0
    }

    @Override // p495y9.g
    public final java.lang.Object b(java.lang.Long r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.Integer r30, java.lang.String r31, java.util.Map r32, jk.B r33, p150gi.c r34) {
            r23 = this;
            r0 = r23
            r1 = r25
            r2 = r26
            r3 = r34
            boolean r4 = r3 instanceof p474x9.C6788d
            if (r4 == 0) goto L1b
            r4 = r3
            x9.d r4 = (p474x9.C6788d) r4
            int r5 = r4.f83400f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83400f = r5
            goto L20
        L1b:
            x9.d r4 = new x9.d
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83398d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83400f
            r7 = 0
            java.lang.String r8 = "POST"
            r9 = 4
            r10 = 3
            r11 = 2
            r12 = 1
            if (r6 == 0) goto L77
            if (r6 == r12) goto L66
            if (r6 == r11) goto L4f
            if (r6 == r10) goto L48
            if (r6 == r9) goto L3f
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r4.f83395a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L1ef
        L48:
            java.lang.Object r0 = r4.f83395a
            p020ai.r.b(r3)
            goto L1ae
        L4f:
            java.lang.Object r0 = r4.f83397c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83396b
            java.lang.Object r0 = r4.f83395a
            r6 = r0
            x9.d1 r6 = (p474x9.C6790d1) r6
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L17a
        L60:
            r0 = move-exception
            goto L1c0
        L63:
            r0 = move-exception
            goto L1b7
        L66:
            java.lang.Object r0 = r4.f83397c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83396b
            java.lang.Object r2 = r4.f83395a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r6 = r2
            r2 = r1
            goto L151
        L77:
            p020ai.r.b(r3)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r3 = "action"
            r6 = r27
            r13.<init>(r3, r6)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r3 = "types"
            r6 = r28
            r14.<init>(r3, r6)
            java.lang.String r3 = java.lang.String.valueOf(r29)
            kotlin.Pair r15 = new kotlin.Pair
            java.lang.String r6 = "with"
            r15.<init>(r6, r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r6 = "id "
            r3.<init>(r6, r7)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r9 = "session"
            r6.<init>(r9, r7)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r10 = "revision"
            r9.<init>(r10, r7)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r11 = "positionUUID"
            r10.<init>(r11, r7)
            java.lang.String r11 = java.lang.String.valueOf(r30)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r12 = "sparseLimit"
            r7.<init>(r12, r11)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r12 = "platform"
            r16 = r3
            r3 = r31
            r11.<init>(r12, r3)
            r17 = r6
            r20 = r7
            r18 = r9
            r19 = r10
            r21 = r11
            kotlin.Pair[] r3 = new kotlin.Pair[]{r13, r14, r15, r16, r17, r18, r19, r20, r21}
            java.util.Map r3 = p042bi.H.s(r3)
            r6 = r32
            java.util.LinkedHashMap r3 = p042bi.H.v(r3, r6)
            x9.d1 r6 = p474x9.C6790d1.f83404a
            java.util.Map r3 = c(r3)
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            if (r24 == 0) goto L101
            long r9 = r24.longValue()
            r11 = 0
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 <= 0) goto L101
            java.lang.String r9 = "X-Dsid"
            java.lang.String r10 = r24.toString()
            r7.put(r9, r10)
        L101:
            if (r1 == 0) goto L10f
            boolean r9 = Gj.A.Q(r1)
            if (r9 == 0) goto L10a
            goto L10f
        L10a:
            java.lang.String r9 = "User-Agent"
            r7.put(r9, r1)
        L10f:
            if (r2 == 0) goto L11d
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto L118
            goto L11d
        L118:
            java.lang.String r1 = "Authorization"
            r7.put(r1, r2)
        L11d:
            r6.getClass()
            r4.f83395a = r6
            java.lang.String r1 = "POST"
            r4.f83396b = r1
            java.lang.String r2 = "POST /v1/intelligence/playlists/edit"
            r4.f83397c = r2
            r9 = 1
            r4.f83400f = r9
            y9.k r0 = r0.f83406a
            java.lang.String r9 = "/v1/intelligence/playlists/edit"
            r10 = 0
            r29 = r33
            r23 = r0
            r25 = r1
            r28 = r3
            r30 = r4
            r27 = r7
            r24 = r9
            r26 = r10
            java.lang.Object r3 = r23.a(r24, r25, r26, r27, r28, r29, r30)
            r0 = r25
            if (r3 != r5) goto L14c
            goto L1ee
        L14c:
            r22 = r2
            r2 = r0
            r0 = r22
        L151:
            r1 = r3
            jk.D r1 = (jk.D) r1
            if (r1 == 0) goto L15e
            int r3 = r1.f61296d     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Integer r7 = new java.lang.Integer     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r7.<init>(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L15f
        L15e:
            r7 = 0
        L15f:
            Xj.c r3 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            Xj.b r3 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            x9.c r9 = new x9.c     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r10 = 0
            r9.<init>(r1, r0, r7, r10)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83395a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83396b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83397c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r0 = 2
            r4.f83400f = r0     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Object r3 = Nj.C1699g.f(r3, r9, r4)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            if (r3 != r5) goto L17a
            goto L1ee
        L17a:
            boolean r0 = r8.equals(r2)
            if (r0 == 0) goto L1b1
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            if (r0 != r2) goto L1b1
            r6.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r2 = new x9.e1
            r10 = 0
            r2.<init>(r1, r10)
            r4.f83395a = r3
            r4.f83396b = r10
            r4.f83397c = r10
            r1 = 3
            r4.f83400f = r1
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r4)
            if (r0 != r5) goto L1a9
            goto L1ee
        L1a9:
            r22 = r3
            r3 = r0
            r0 = r22
        L1ae:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L1b1:
            if (r1 == 0) goto L1b6
            r1.close()
        L1b6:
            return r3
        L1b7:
            r6.getClass()     // Catch: java.lang.Throwable -> L60
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L60
            r0.getMessage()     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L1c0:
            boolean r2 = r8.equals(r2)
            if (r2 == 0) goto L1f2
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            if (r2 != r3) goto L1f2
            r6.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r3 = new x9.e1
            r10 = 0
            r3.<init>(r1, r10)
            r4.f83395a = r0
            r4.f83396b = r10
            r4.f83397c = r10
            r1 = 4
            r4.f83400f = r1
            java.lang.Object r3 = Nj.C1699g.f(r2, r3, r4)
            if (r3 != r5) goto L1ef
        L1ee:
            return r5
        L1ef:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1f7
        L1f2:
            if (r1 == 0) goto L1f7
            r1.close()
        L1f7:
            throw r0
    }
}
