package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4401g0 implements Ve.g, p245le.InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f53136a;

    public /* synthetic */ C4401g0(java.lang.Object r1) {
            r0 = this;
            r0.f53136a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C4401g0(p499ye.a r1, p519ze.C7094j r2) {
            r0 = this;
            r0.<init>()
            r0.f53136a = r2
            return
    }

    public java.lang.Object a(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.C6840u1
            if (r4 == 0) goto L1c
            r4 = r3
            x9.u1 r4 = (p474x9.C6840u1) r4
            int r5 = r4.f83622f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83622f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.u1 r4 = new x9.u1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83620d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83622f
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
            java.lang.Object r0 = r12.f83617a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L197
        L4a:
            java.lang.Object r0 = r12.f83617a
            p020ai.r.b(r3)
            goto L153
        L51:
            java.lang.Object r0 = r12.f83619c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83618b
            java.lang.Object r0 = r12.f83617a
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
            java.lang.Object r0 = r12.f83619c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83618b
            java.lang.Object r2 = r12.f83617a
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
            java.lang.String r5 = "/v1/recommendations/"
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
            r12.f83617a = r3
            java.lang.String r1 = "GET"
            r12.f83618b = r1
            r12.f83619c = r9
            r12.f83622f = r7
            java.lang.Object r0 = r0.f53136a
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
            x9.t1 r9 = new x9.t1     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83617a = r5     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83618b = r7     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83619c = r3     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
            r12.f83622f = r0     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L15e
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
            r12.f83617a = r3
            r12.f83618b = r2
            r12.f83619c = r2
            r12.f83622f = r15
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
            r12.f83617a = r0
            r12.f83618b = r2
            r12.f83619c = r2
            r12.f83622f = r14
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

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            Je.V r3 = (Je.V) r3
            Ve.l r4 = (Ve.l) r4
            ye.b r0 = new ye.b
            r0.<init>(r4)
            android.os.IInterface r3 = r3.z()
            Je.X r3 = (Je.X) r3
            android.os.Parcel r4 = android.os.Parcel.obtain()
            java.lang.String r1 = r3.f9350g
            r4.writeInterfaceToken(r1)
            int r1 = Je.C1513p.f9361a
            r4.writeStrongBinder(r0)
            java.lang.Object r2 = r2.f53136a
            ze.j r2 = (p519ze.C7094j) r2
            r0 = 1
            r4.writeInt(r0)
            r1 = 0
            r2.writeToParcel(r4, r1)
            android.os.Parcel r2 = android.os.Parcel.obtain()
            android.os.IBinder r3 = r3.f9349f     // Catch: java.lang.Throwable -> L3c
            r3.transact(r0, r4, r2, r1)     // Catch: java.lang.Throwable -> L3c
            r2.readException()     // Catch: java.lang.Throwable -> L3c
            r4.recycle()
            r2.recycle()
            return
        L3c:
            r3 = move-exception
            r4.recycle()
            r2.recycle()
            throw r3
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r3) {
            r2 = this;
            java.lang.Void r3 = (java.lang.Void) r3
            ge.b r3 = p060ce.C3205e.f37257n
            com.google.android.gms.common.api.Status r3 = new com.google.android.gms.common.api.Status
            r0 = 0
            r1 = 0
            r3.<init>(r1, r0, r0, r0)
            java.lang.Object r2 = r2.f53136a
            com.google.android.gms.internal.cast.e0 r2 = (com.google.android.gms.internal.cast.C4385e0) r2
            r2.g(r3)
            return
    }
}
