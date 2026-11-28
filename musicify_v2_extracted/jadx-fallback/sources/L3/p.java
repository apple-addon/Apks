package L3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Ve.InterfaceC2603f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f11556a;

    public /* synthetic */ p(java.lang.Object r1) {
            r0 = this;
            r0.f11556a = r1
            r0.<init>()
            return
    }

    public Ei.InterfaceC1072e a(Ui.g r4) {
            r3 = this;
            dj.c r0 = r4.c()
            r1 = 0
            if (r0 == 0) goto Lc
            Ui.B r2 = Ui.B.SOURCE
            if (r2 != 0) goto Lc
            goto L5a
        Lc:
            Ki.t r2 = r4.k()
            if (r2 == 0) goto L33
            Ei.e r3 = r3.a(r2)
            if (r3 == 0) goto L1d
            nj.l r3 = r3.S()
            goto L1e
        L1d:
            r3 = r1
        L1e:
            if (r3 == 0) goto L2b
            dj.f r4 = r4.getName()
            Mi.c r0 = Mi.c.FROM_JAVA_LOADER
            Ei.h r3 = r3.g(r4, r0)
            goto L2c
        L2b:
            r3 = r1
        L2c:
            boolean r4 = r3 instanceof Ei.InterfaceC1072e
            if (r4 == 0) goto L5a
            Ei.e r3 = (Ei.InterfaceC1072e) r3
            return r3
        L33:
            if (r0 != 0) goto L36
            goto L5a
        L36:
            dj.c r0 = r0.b()
            java.lang.Object r3 = r3.f11556a
            Qi.h r3 = (Qi.h) r3
            java.util.List r3 = r3.b(r0)
            java.lang.Object r3 = p042bi.v.d0(r3)
            Ri.z r3 = (Ri.z) r3
            if (r3 == 0) goto L5a
            Ri.e r3 = r3.l
            Ri.C r3 = r3.f18379d
            r3.getClass()
            dj.f r0 = r4.getName()
            Ei.e r3 = r3.v(r0, r4)
            return r3
        L5a:
            return r1
    }

    public java.lang.Object b(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.C6846w1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.w1 r4 = (p474x9.C6846w1) r4
            int r5 = r4.f83649f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83649f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.w1 r4 = new x9.w1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83647d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83649f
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
            java.lang.Object r0 = r12.f83644a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L199
        L4a:
            java.lang.Object r0 = r12.f83644a
            p020ai.r.b(r3)
            goto L155
        L51:
            java.lang.Object r0 = r12.f83646c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83645b
            java.lang.Object r0 = r12.f83644a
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
            java.lang.Object r0 = r12.f83646c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83645b
            java.lang.Object r2 = r12.f83644a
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
            r12.f83644a = r3
            java.lang.String r1 = "GET"
            r12.f83645b = r1
            r12.f83646c = r9
            r12.f83649f = r7
            java.lang.Object r0 = r0.f11556a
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
            x9.v1 r9 = new x9.v1     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83644a = r5     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83645b = r7     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83646c = r3     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83649f = r0     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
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
            r12.f83644a = r3
            r12.f83645b = r2
            r12.f83646c = r2
            r12.f83649f = r15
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
            r12.f83644a = r0
            r12.f83645b = r2
            r12.f83646c = r2
            r12.f83649f = r14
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

    @Override // Ve.InterfaceC2603f
    public /* synthetic */ void onFailure(java.lang.Exception r3) {
            r2 = this;
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            ge.b r0 = com.google.android.gms.internal.cast.C4417i0.f53157d
            java.lang.String r1 = "get checkbox consent failed"
            r0.b(r1, r3)
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            java.lang.Object r2 = r2.f11556a
            Ve.l r2 = (Ve.l) r2
            r2.d(r3)
            return
    }
}
