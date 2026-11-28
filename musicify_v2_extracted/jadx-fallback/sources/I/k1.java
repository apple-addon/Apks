package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k1 implements I.InterfaceC1264t, Rf.q, com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f6792a;

    public k1(float r6, float r7, I.AbstractC1262s r8) {
            r5 = this;
            r5.<init>()
            int r0 = r8.b()
            I.I[] r1 = new I.I[r0]
            r2 = 0
        La:
            if (r2 >= r0) goto L1a
            I.I r3 = new I.I
            float r4 = r8.a(r2)
            r3.<init>(r6, r7, r4)
            r1[r2] = r3
            int r2 = r2 + 1
            goto La
        L1a:
            r5.f6792a = r1
            return
    }

    public k1(int r3, java.util.concurrent.TimeUnit r4) {
            r2 = this;
            java.lang.String r0 = "timeUnit"
            kotlin.jvm.internal.l.g(r4, r0)
            nk.k r0 = new nk.k
            mk.d r1 = mk.d.f65635h
            r0.<init>(r1, r3, r4)
            r2.<init>()
            r2.f6792a = r0
            return
    }

    public /* synthetic */ k1(java.lang.Object r1) {
            r0 = this;
            r0.f6792a = r1
            r0.<init>()
            return
    }

    public java.lang.Object a(p150gi.c r18, java.lang.String r19, java.util.Map r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof p222k9.d
            if (r2 == 0) goto L18
            r2 = r1
            k9.d r2 = (p222k9.d) r2
            int r3 = r2.f62600f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f62600f = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            k9.d r2 = new k9.d
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f62598d
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r10.f62600f
            java.lang.String r11 = "POST"
            r12 = 4
            r13 = 3
            r14 = 2
            r4 = 1
            r15 = 0
            if (r3 == 0) goto L74
            if (r3 == r4) goto L64
            if (r3 == r14) goto L4d
            if (r3 == r13) goto L46
            if (r3 == r12) goto L3d
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3d:
            java.lang.Object r0 = r10.f62595a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r1)
            goto L153
        L46:
            java.lang.Object r0 = r10.f62595a
            p020ai.r.b(r1)
            goto L114
        L4d:
            java.lang.Object r0 = r10.f62597c
            r3 = r0
            jk.D r3 = (jk.D) r3
            java.lang.String r4 = r10.f62596b
            java.lang.Object r0 = r10.f62595a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            goto Le2
        L5e:
            r0 = move-exception
            goto L126
        L61:
            r0 = move-exception
            goto L11d
        L64:
            java.lang.Object r0 = r10.f62597c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r3 = r10.f62596b
            java.lang.Object r4 = r10.f62595a
            x9.d1 r4 = (p474x9.C6790d1) r4
            p020ai.r.b(r1)
            r5 = r4
            r4 = r3
            goto Lbb
        L74:
            p020ai.r.b(r1)
            x9.d1 r1 = p474x9.C6790d1.f83404a
            java.lang.String r3 = "Bearer "
            r5 = r19
            java.lang.String r3 = A.b.e(r3, r5)
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            if (r3 == 0) goto L94
            boolean r5 = Gj.A.Q(r3)
            if (r5 == 0) goto L8f
            goto L94
        L8f:
            java.lang.String r5 = "Authorization"
            r7.put(r5, r3)
        L94:
            r1.getClass()
            r10.f62595a = r1
            java.lang.String r5 = "GET"
            r10.f62596b = r5
            java.lang.String r3 = "GET /v1/token"
            r10.f62597c = r3
            r10.f62600f = r4
            java.lang.Object r0 = r0.f6792a
            y9.k r0 = (p495y9.k) r0
            r6 = 0
            r9 = 0
            java.lang.String r4 = "/v1/token"
            r8 = r3
            r3 = r0
            r0 = r8
            r8 = r20
            java.lang.Object r3 = r3.a(r4, r5, r6, r7, r8, r9, r10)
            if (r3 != r2) goto Lb8
            goto L152
        Lb8:
            r4 = r5
            r5 = r1
            r1 = r3
        Lbb:
            r3 = r1
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lc8
            int r1 = r3.f61296d     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.Integer r6 = new java.lang.Integer     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            goto Lc9
        Lc8:
            r6 = r15
        Lc9:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            k9.c r7 = new k9.c     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r7.<init>(r3, r0, r6, r15)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62595a = r5     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62596b = r4     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62597c = r3     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62600f = r14     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.Object r1 = Nj.C1699g.f(r1, r7, r10)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r1 != r2) goto Le2
            goto L152
        Le2:
            boolean r0 = r11.equals(r4)
            if (r0 == 0) goto L117
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r0 != r4) goto L117
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r4 = new x9.e1
            r4.<init>(r3, r15)
            r10.f62595a = r1
            r10.f62596b = r15
            r10.f62597c = r15
            r10.f62600f = r13
            java.lang.Object r0 = Nj.C1699g.f(r0, r4, r10)
            if (r0 != r2) goto L10f
            goto L152
        L10f:
            r16 = r1
            r1 = r0
            r0 = r16
        L114:
            kotlin.Unit r1 = (kotlin.Unit) r1
            return r0
        L117:
            if (r3 == 0) goto L11c
            r3.close()
        L11c:
            return r1
        L11d:
            r5.getClass()     // Catch: java.lang.Throwable -> L5e
            x9.d1 r1 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L5e
            r0.getMessage()     // Catch: java.lang.Throwable -> L5e
            throw r0     // Catch: java.lang.Throwable -> L5e
        L126:
            boolean r1 = r11.equals(r4)
            if (r1 == 0) goto L156
            android.os.Looper r1 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r1 != r4) goto L156
            r5.getClass()
            x9.d1 r1 = p474x9.C6790d1.f83404a
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            x9.e1 r4 = new x9.e1
            r4.<init>(r3, r15)
            r10.f62595a = r0
            r10.f62596b = r15
            r10.f62597c = r15
            r10.f62600f = r12
            java.lang.Object r1 = Nj.C1699g.f(r1, r4, r10)
            if (r1 != r2) goto L153
        L152:
            return r2
        L153:
            kotlin.Unit r1 = (kotlin.Unit) r1
            goto L15b
        L156:
            if (r3 == 0) goto L15b
            r3.close()
        L15b:
            throw r0
    }

    public java.lang.Object b(p150gi.c r18, java.lang.String r19, java.lang.String r20, java.util.Map r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof p222k9.f
            if (r2 == 0) goto L18
            r2 = r1
            k9.f r2 = (p222k9.f) r2
            int r3 = r2.f62609f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f62609f = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            k9.f r2 = new k9.f
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f62607d
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r10.f62609f
            java.lang.String r11 = "POST"
            r12 = 4
            r13 = 3
            r14 = 2
            r4 = 1
            r15 = 0
            if (r3 == 0) goto L74
            if (r3 == r4) goto L64
            if (r3 == r14) goto L4d
            if (r3 == r13) goto L46
            if (r3 == r12) goto L3d
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3d:
            java.lang.Object r0 = r10.f62604a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r1)
            goto L175
        L46:
            java.lang.Object r0 = r10.f62604a
            p020ai.r.b(r1)
            goto L136
        L4d:
            java.lang.Object r0 = r10.f62606c
            r3 = r0
            jk.D r3 = (jk.D) r3
            java.lang.String r4 = r10.f62605b
            java.lang.Object r0 = r10.f62604a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            goto L104
        L5e:
            r0 = move-exception
            goto L148
        L61:
            r0 = move-exception
            goto L13f
        L64:
            java.lang.Object r0 = r10.f62606c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r3 = r10.f62605b
            java.lang.Object r4 = r10.f62604a
            x9.d1 r4 = (p474x9.C6790d1) r4
            p020ai.r.b(r1)
            r5 = r4
            r4 = r3
            goto Ldd
        L74:
            p020ai.r.b(r1)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r3 = "locations"
            r5 = r20
            r1.<init>(r3, r5)
            r3 = r21
            java.util.Map r1 = p042bi.H.w(r3, r1)
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r3 = r3.toLanguageTag()
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "lang"
            r5.<init>(r6, r3)
            java.util.Map r8 = p042bi.H.w(r1, r5)
            x9.d1 r1 = p474x9.C6790d1.f83404a
            java.lang.String r3 = "Bearer "
            r5 = r19
            java.lang.String r3 = A.b.e(r3, r5)
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            if (r3 == 0) goto Lb6
            boolean r5 = Gj.A.Q(r3)
            if (r5 == 0) goto Lb1
            goto Lb6
        Lb1:
            java.lang.String r5 = "Authorization"
            r7.put(r5, r3)
        Lb6:
            r1.getClass()
            r10.f62604a = r1
            java.lang.String r5 = "GET"
            r10.f62605b = r5
            java.lang.String r3 = "GET /v1/bulkReverseGeocode"
            r10.f62606c = r3
            r10.f62609f = r4
            java.lang.Object r0 = r0.f6792a
            y9.k r0 = (p495y9.k) r0
            r6 = 0
            r9 = 0
            java.lang.String r4 = "/v1/bulkReverseGeocode"
            r16 = r3
            r3 = r0
            r0 = r16
            java.lang.Object r3 = r3.a(r4, r5, r6, r7, r8, r9, r10)
            if (r3 != r2) goto Lda
            goto L174
        Lda:
            r4 = r5
            r5 = r1
            r1 = r3
        Ldd:
            r3 = r1
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lea
            int r1 = r3.f61296d     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.Integer r6 = new java.lang.Integer     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            goto Leb
        Lea:
            r6 = r15
        Leb:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            k9.e r7 = new k9.e     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r7.<init>(r3, r0, r6, r15)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62604a = r5     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62605b = r4     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62606c = r3     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62609f = r14     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.Object r1 = Nj.C1699g.f(r1, r7, r10)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r1 != r2) goto L104
            goto L174
        L104:
            boolean r0 = r11.equals(r4)
            if (r0 == 0) goto L139
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r0 != r4) goto L139
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r4 = new x9.e1
            r4.<init>(r3, r15)
            r10.f62604a = r1
            r10.f62605b = r15
            r10.f62606c = r15
            r10.f62609f = r13
            java.lang.Object r0 = Nj.C1699g.f(r0, r4, r10)
            if (r0 != r2) goto L131
            goto L174
        L131:
            r16 = r1
            r1 = r0
            r0 = r16
        L136:
            kotlin.Unit r1 = (kotlin.Unit) r1
            return r0
        L139:
            if (r3 == 0) goto L13e
            r3.close()
        L13e:
            return r1
        L13f:
            r5.getClass()     // Catch: java.lang.Throwable -> L5e
            x9.d1 r1 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L5e
            r0.getMessage()     // Catch: java.lang.Throwable -> L5e
            throw r0     // Catch: java.lang.Throwable -> L5e
        L148:
            boolean r1 = r11.equals(r4)
            if (r1 == 0) goto L178
            android.os.Looper r1 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r1 != r4) goto L178
            r5.getClass()
            x9.d1 r1 = p474x9.C6790d1.f83404a
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            x9.e1 r4 = new x9.e1
            r4.<init>(r3, r15)
            r10.f62604a = r0
            r10.f62605b = r15
            r10.f62606c = r15
            r10.f62609f = r12
            java.lang.Object r1 = Nj.C1699g.f(r1, r4, r10)
            if (r1 != r2) goto L175
        L174:
            return r2
        L175:
            kotlin.Unit r1 = (kotlin.Unit) r1
            goto L17d
        L178:
            if (r3 == 0) goto L17d
            r3.close()
        L17d:
            throw r0
    }

    public java.lang.Object c(p150gi.c r18, java.lang.String r19, java.lang.String r20, java.util.Map r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof p222k9.h
            if (r2 == 0) goto L18
            r2 = r1
            k9.h r2 = (p222k9.h) r2
            int r3 = r2.f62618f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f62618f = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            k9.h r2 = new k9.h
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f62616d
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r10.f62618f
            java.lang.String r11 = "POST"
            r12 = 4
            r13 = 3
            r14 = 2
            r4 = 1
            r15 = 0
            if (r3 == 0) goto L74
            if (r3 == r4) goto L64
            if (r3 == r14) goto L4d
            if (r3 == r13) goto L46
            if (r3 == r12) goto L3d
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3d:
            java.lang.Object r0 = r10.f62613a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r1)
            goto L175
        L46:
            java.lang.Object r0 = r10.f62613a
            p020ai.r.b(r1)
            goto L136
        L4d:
            java.lang.Object r0 = r10.f62615c
            r3 = r0
            jk.D r3 = (jk.D) r3
            java.lang.String r4 = r10.f62614b
            java.lang.Object r0 = r10.f62613a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            goto L104
        L5e:
            r0 = move-exception
            goto L148
        L61:
            r0 = move-exception
            goto L13f
        L64:
            java.lang.Object r0 = r10.f62615c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r3 = r10.f62614b
            java.lang.Object r4 = r10.f62613a
            x9.d1 r4 = (p474x9.C6790d1) r4
            p020ai.r.b(r1)
            r5 = r4
            r4 = r3
            goto Ldd
        L74:
            p020ai.r.b(r1)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r3 = "loc"
            r5 = r20
            r1.<init>(r3, r5)
            r3 = r21
            java.util.Map r1 = p042bi.H.w(r3, r1)
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r3 = r3.toLanguageTag()
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "lang"
            r5.<init>(r6, r3)
            java.util.Map r8 = p042bi.H.w(r1, r5)
            x9.d1 r1 = p474x9.C6790d1.f83404a
            java.lang.String r3 = "Bearer "
            r5 = r19
            java.lang.String r3 = A.b.e(r3, r5)
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            if (r3 == 0) goto Lb6
            boolean r5 = Gj.A.Q(r3)
            if (r5 == 0) goto Lb1
            goto Lb6
        Lb1:
            java.lang.String r5 = "Authorization"
            r7.put(r5, r3)
        Lb6:
            r1.getClass()
            r10.f62613a = r1
            java.lang.String r5 = "GET"
            r10.f62614b = r5
            java.lang.String r3 = "GET /v1/reverseGeocode"
            r10.f62615c = r3
            r10.f62618f = r4
            java.lang.Object r0 = r0.f6792a
            y9.k r0 = (p495y9.k) r0
            r6 = 0
            r9 = 0
            java.lang.String r4 = "/v1/reverseGeocode"
            r16 = r3
            r3 = r0
            r0 = r16
            java.lang.Object r3 = r3.a(r4, r5, r6, r7, r8, r9, r10)
            if (r3 != r2) goto Lda
            goto L174
        Lda:
            r4 = r5
            r5 = r1
            r1 = r3
        Ldd:
            r3 = r1
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lea
            int r1 = r3.f61296d     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.Integer r6 = new java.lang.Integer     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            goto Leb
        Lea:
            r6 = r15
        Leb:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            k9.g r7 = new k9.g     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r7.<init>(r3, r0, r6, r15)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62613a = r5     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62614b = r4     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62615c = r3     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62618f = r14     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.Object r1 = Nj.C1699g.f(r1, r7, r10)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r1 != r2) goto L104
            goto L174
        L104:
            boolean r0 = r11.equals(r4)
            if (r0 == 0) goto L139
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r0 != r4) goto L139
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r4 = new x9.e1
            r4.<init>(r3, r15)
            r10.f62613a = r1
            r10.f62614b = r15
            r10.f62615c = r15
            r10.f62618f = r13
            java.lang.Object r0 = Nj.C1699g.f(r0, r4, r10)
            if (r0 != r2) goto L131
            goto L174
        L131:
            r16 = r1
            r1 = r0
            r0 = r16
        L136:
            kotlin.Unit r1 = (kotlin.Unit) r1
            return r0
        L139:
            if (r3 == 0) goto L13e
            r3.close()
        L13e:
            return r1
        L13f:
            r5.getClass()     // Catch: java.lang.Throwable -> L5e
            x9.d1 r1 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L5e
            r0.getMessage()     // Catch: java.lang.Throwable -> L5e
            throw r0     // Catch: java.lang.Throwable -> L5e
        L148:
            boolean r1 = r11.equals(r4)
            if (r1 == 0) goto L178
            android.os.Looper r1 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r1 != r4) goto L178
            r5.getClass()
            x9.d1 r1 = p474x9.C6790d1.f83404a
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            x9.e1 r4 = new x9.e1
            r4.<init>(r3, r15)
            r10.f62613a = r0
            r10.f62614b = r15
            r10.f62615c = r15
            r10.f62618f = r12
            java.lang.Object r1 = Nj.C1699g.f(r1, r4, r10)
            if (r1 != r2) goto L175
        L174:
            return r2
        L175:
            kotlin.Unit r1 = (kotlin.Unit) r1
            goto L17d
        L178:
            if (r3 == 0) goto L17d
            r3.close()
        L17d:
            throw r0
    }

    public java.lang.Object d(p150gi.c r18, java.lang.String r19, java.lang.String r20, java.util.Map r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof p222k9.j
            if (r2 == 0) goto L18
            r2 = r1
            k9.j r2 = (p222k9.j) r2
            int r3 = r2.f62627f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f62627f = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            k9.j r2 = new k9.j
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f62625d
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r10.f62627f
            java.lang.String r11 = "POST"
            r12 = 4
            r13 = 3
            r14 = 2
            r4 = 1
            r15 = 0
            if (r3 == 0) goto L74
            if (r3 == r4) goto L64
            if (r3 == r14) goto L4d
            if (r3 == r13) goto L46
            if (r3 == r12) goto L3d
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3d:
            java.lang.Object r0 = r10.f62622a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r1)
            goto L175
        L46:
            java.lang.Object r0 = r10.f62622a
            p020ai.r.b(r1)
            goto L136
        L4d:
            java.lang.Object r0 = r10.f62624c
            r3 = r0
            jk.D r3 = (jk.D) r3
            java.lang.String r4 = r10.f62623b
            java.lang.Object r0 = r10.f62622a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r1)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            goto L104
        L5e:
            r0 = move-exception
            goto L148
        L61:
            r0 = move-exception
            goto L13f
        L64:
            java.lang.Object r0 = r10.f62624c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r3 = r10.f62623b
            java.lang.Object r4 = r10.f62622a
            x9.d1 r4 = (p474x9.C6790d1) r4
            p020ai.r.b(r1)
            r5 = r4
            r4 = r3
            goto Ldd
        L74:
            p020ai.r.b(r1)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r3 = "q"
            r5 = r20
            r1.<init>(r3, r5)
            r3 = r21
            java.util.Map r1 = p042bi.H.w(r3, r1)
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r3 = r3.toLanguageTag()
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "lang"
            r5.<init>(r6, r3)
            java.util.Map r8 = p042bi.H.w(r1, r5)
            x9.d1 r1 = p474x9.C6790d1.f83404a
            java.lang.String r3 = "Bearer "
            r5 = r19
            java.lang.String r3 = A.b.e(r3, r5)
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            if (r3 == 0) goto Lb6
            boolean r5 = Gj.A.Q(r3)
            if (r5 == 0) goto Lb1
            goto Lb6
        Lb1:
            java.lang.String r5 = "Authorization"
            r7.put(r5, r3)
        Lb6:
            r1.getClass()
            r10.f62622a = r1
            java.lang.String r5 = "GET"
            r10.f62623b = r5
            java.lang.String r3 = "GET /v1/searchAutocomplete"
            r10.f62624c = r3
            r10.f62627f = r4
            java.lang.Object r0 = r0.f6792a
            y9.k r0 = (p495y9.k) r0
            r6 = 0
            r9 = 0
            java.lang.String r4 = "/v1/searchAutocomplete"
            r16 = r3
            r3 = r0
            r0 = r16
            java.lang.Object r3 = r3.a(r4, r5, r6, r7, r8, r9, r10)
            if (r3 != r2) goto Lda
            goto L174
        Lda:
            r4 = r5
            r5 = r1
            r1 = r3
        Ldd:
            r3 = r1
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lea
            int r1 = r3.f61296d     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.Integer r6 = new java.lang.Integer     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            goto Leb
        Lea:
            r6 = r15
        Leb:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            k9.i r7 = new k9.i     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r7.<init>(r3, r0, r6, r15)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62622a = r5     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62623b = r4     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62624c = r3     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r10.f62627f = r14     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            java.lang.Object r1 = Nj.C1699g.f(r1, r7, r10)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            if (r1 != r2) goto L104
            goto L174
        L104:
            boolean r0 = r11.equals(r4)
            if (r0 == 0) goto L139
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r0 != r4) goto L139
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r4 = new x9.e1
            r4.<init>(r3, r15)
            r10.f62622a = r1
            r10.f62623b = r15
            r10.f62624c = r15
            r10.f62627f = r13
            java.lang.Object r0 = Nj.C1699g.f(r0, r4, r10)
            if (r0 != r2) goto L131
            goto L174
        L131:
            r16 = r1
            r1 = r0
            r0 = r16
        L136:
            kotlin.Unit r1 = (kotlin.Unit) r1
            return r0
        L139:
            if (r3 == 0) goto L13e
            r3.close()
        L13e:
            return r1
        L13f:
            r5.getClass()     // Catch: java.lang.Throwable -> L5e
            x9.d1 r1 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L5e
            r0.getMessage()     // Catch: java.lang.Throwable -> L5e
            throw r0     // Catch: java.lang.Throwable -> L5e
        L148:
            boolean r1 = r11.equals(r4)
            if (r1 == 0) goto L178
            android.os.Looper r1 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r1 != r4) goto L178
            r5.getClass()
            x9.d1 r1 = p474x9.C6790d1.f83404a
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            x9.e1 r4 = new x9.e1
            r4.<init>(r3, r15)
            r10.f62622a = r0
            r10.f62623b = r15
            r10.f62624c = r15
            r10.f62627f = r12
            java.lang.Object r1 = Nj.C1699g.f(r1, r4, r10)
            if (r1 != r2) goto L175
        L174:
            return r2
        L175:
            kotlin.Unit r1 = (kotlin.Unit) r1
            goto L17d
        L178:
            if (r3 == 0) goto L17d
            r3.close()
        L17d:
            throw r0
    }

    @Override // I.InterfaceC1264t
    public I.F get(int r1) {
            r0 = this;
            java.lang.Object r0 = r0.f6792a
            I.I[] r0 = (I.I[]) r0
            r0 = r0[r1]
            return r0
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider
    public int getDeviceType() {
            r0 = this;
            java.lang.Object r0 = r0.f6792a
            com.apple.android.music.foothill.impl.c r0 = (com.apple.android.music.foothill.impl.c) r0
            int r0 = r0.a()
            return r0
    }

    @Override // Rf.s
    public java.lang.Object o() {
            r0 = this;
            Mf.d r0 = new Mf.d
            r0.<init>()
            return r0
    }
}
