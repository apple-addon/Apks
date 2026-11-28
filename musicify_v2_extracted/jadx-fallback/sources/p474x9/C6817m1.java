package p474x9;

/* JADX INFO: renamed from: x9.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6817m1 implements p495y9.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p495y9.k f83514a;

    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<x9.m1> r1 = p474x9.C6817m1.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public C6817m1(p495y9.k r1) {
            r0 = this;
            r0.<init>()
            r0.f83514a = r1
            return
    }

    @Override // p495y9.m
    public final java.lang.Object a(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.C6814l1
            if (r4 == 0) goto L1b
            r4 = r3
            x9.l1 r4 = (p474x9.C6814l1) r4
            int r5 = r4.f83501f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83501f = r5
            goto L20
        L1b:
            x9.l1 r4 = new x9.l1
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83499d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83501f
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
            java.lang.Object r0 = r4.f83496a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L198
        L48:
            java.lang.Object r0 = r4.f83496a
            p020ai.r.b(r3)
            goto L158
        L4f:
            java.lang.Object r0 = r4.f83498c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83497b
            java.lang.Object r0 = r4.f83496a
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
            java.lang.Object r0 = r4.f83498c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83497b
            java.lang.Object r2 = r4.f83496a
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
            java.lang.String r13 = "/v1/catalog/"
            java.lang.String r14 = "/search/suggestions"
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
            r4.f83496a = r6
            java.lang.String r1 = "GET"
            r4.f83497b = r1
            r4.f83498c = r14
            r4.f83501f = r11
            y9.k r0 = r0.f83514a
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
            x9.k1 r9 = new x9.k1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r9.<init>(r1, r0, r8, r12)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83496a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83497b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83498c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83501f = r10     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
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
            r4.f83496a = r3
            r4.f83497b = r12
            r4.f83498c = r12
            r1 = 3
            r4.f83501f = r1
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
            r4.f83496a = r0
            r4.f83497b = r12
            r4.f83498c = r12
            r1 = 4
            r4.f83501f = r1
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
}
