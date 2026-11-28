package p474x9;

/* JADX INFO: renamed from: x9.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6808j1 implements p495y9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p495y9.k f83474a;

    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<x9.j1> r1 = p474x9.C6808j1.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public C6808j1(p495y9.k r1) {
            r0 = this;
            r0.<init>()
            r0.f83474a = r1
            return
    }

    @Override // p495y9.l
    public final java.lang.Object a(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.util.LinkedHashMap r23, p150gi.c r24) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r24
            boolean r4 = r3 instanceof p474x9.C6805i1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.i1 r4 = (p474x9.C6805i1) r4
            int r5 = r4.f83467f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83467f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.i1 r4 = new x9.i1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83465d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83467f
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
            java.lang.Object r0 = r12.f83462a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L183
        L4a:
            java.lang.Object r0 = r12.f83462a
            p020ai.r.b(r3)
            goto L13f
        L51:
            java.lang.Object r0 = r12.f83464c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83463b
            java.lang.Object r0 = r12.f83462a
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
            java.lang.Object r0 = r12.f83464c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83463b
            java.lang.Object r2 = r12.f83462a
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
            r12.f83462a = r3
            java.lang.String r1 = "GET"
            r12.f83463b = r1
            java.lang.String r2 = "GET /v1/me/recent/radio-stations"
            r12.f83464c = r2
            r12.f83467f = r7
            y9.k r5 = r0.f83474a
            r7 = r8
            r8 = 0
            r11 = 0
            r0 = r6
            java.lang.String r6 = "/v1/me/recent/radio-stations"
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
            x9.h1 r9 = new x9.h1     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r9.<init>(r3, r2, r8, r1)     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83462a = r5     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83463b = r7     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83464c = r3     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
            r12.f83467f = r0     // Catch: java.lang.Throwable -> L148 java.lang.Exception -> L14a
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
            r12.f83462a = r0
            r12.f83463b = r1
            r12.f83464c = r1
            r12.f83467f = r15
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
            r12.f83462a = r0
            r12.f83463b = r1
            r12.f83464c = r1
            r12.f83467f = r14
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

    @Override // p495y9.l
    public final java.lang.Object b(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, jk.C r26, java.util.Map r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.C6799g1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.g1 r4 = (p474x9.C6799g1) r4
            int r5 = r4.f83440f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83440f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.g1 r4 = new x9.g1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83438d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83440f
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
            java.lang.Object r0 = r12.f83435a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L196
        L4a:
            java.lang.Object r0 = r12.f83435a
            p020ai.r.b(r3)
            goto L152
        L51:
            java.lang.Object r0 = r12.f83437c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83436b
            java.lang.Object r0 = r12.f83435a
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
            java.lang.Object r0 = r12.f83437c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83436b
            java.lang.Object r2 = r12.f83435a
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
            java.lang.String r5 = "/v1/me/stations/next-tracks/"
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
            r12.f83435a = r3
            java.lang.String r1 = "POST"
            r12.f83436b = r1
            r12.f83437c = r9
            r12.f83440f = r7
            y9.k r0 = r0.f83474a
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
            x9.f1 r9 = new x9.f1     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            r12.f83435a = r5     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            r12.f83436b = r7     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            r12.f83437c = r3     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
            r12.f83440f = r0     // Catch: java.lang.Throwable -> L15b java.lang.Exception -> L15d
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
            r12.f83435a = r3
            r12.f83436b = r2
            r12.f83437c = r2
            r12.f83440f = r15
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
            r12.f83435a = r0
            r12.f83436b = r2
            r12.f83437c = r2
            r12.f83440f = r14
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
}
