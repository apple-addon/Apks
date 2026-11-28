package E8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Dh.e, p245le.InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f3284a;

    public /* synthetic */ g(java.lang.Object r1) {
            r0 = this;
            r0.f3284a = r1
            r0.<init>()
            return
    }

    public java.lang.Object a(java.lang.Long r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.util.LinkedHashMap r24, p150gi.c r25) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r25
            boolean r4 = r3 instanceof p474x9.C6797g
            if (r4 == 0) goto L1c
            r4 = r3
            x9.g r4 = (p474x9.C6797g) r4
            int r5 = r4.f83428f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83428f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.g r4 = new x9.g
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83426d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83428f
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
            java.lang.Object r0 = r12.f83423a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L191
        L4a:
            java.lang.Object r0 = r12.f83423a
            p020ai.r.b(r3)
            goto L14d
        L51:
            java.lang.Object r0 = r12.f83425c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83424b
            java.lang.Object r0 = r12.f83423a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L11b
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L164
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L15a
        L6e:
            java.lang.Object r0 = r12.f83425c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83424b
            java.lang.Object r2 = r12.f83423a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lee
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
            r12.f83423a = r3
            java.lang.String r1 = "GET"
            r12.f83424b = r1
            r12.f83425c = r5
            r12.f83428f = r7
            java.lang.Object r0 = r0.f3284a
            y9.k r0 = (p495y9.k) r0
            r2 = r8
            r8 = 0
            r11 = 0
            r10 = r24
            r7 = r1
            r1 = r5
            r5 = r0
            r0 = r6
            r6 = r23
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Le9
            goto L190
        Le9:
            r18 = r5
            r5 = r3
            r3 = r18
        Lee:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lff
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            goto L100
        Lfa:
            r1 = r3
            goto L164
        Lfd:
            r1 = r3
            goto L15a
        Lff:
            r8 = r2
        L100:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            x9.f r9 = new x9.f     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83423a = r5     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83424b = r7     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83425c = r3     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            r12.f83428f = r0     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L156 java.lang.Exception -> L158
            if (r0 != r4) goto L119
            goto L190
        L119:
            r1 = r3
            r3 = r0
        L11b:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L150
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L150
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83423a = r3
            r12.f83424b = r2
            r12.f83425c = r2
            r12.f83428f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L148
            goto L190
        L148:
            r18 = r3
            r3 = r0
            r0 = r18
        L14d:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L150:
            if (r1 == 0) goto L155
            r1.close()
        L155:
            return r3
        L156:
            r0 = move-exception
            goto Lfa
        L158:
            r0 = move-exception
            goto Lfd
        L15a:
            r5.getClass()     // Catch: java.lang.Throwable -> L163
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L163
            r0.getMessage()     // Catch: java.lang.Throwable -> L163
            throw r0     // Catch: java.lang.Throwable -> L163
        L163:
            r0 = move-exception
        L164:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L194
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L194
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83423a = r0
            r12.f83424b = r2
            r12.f83425c = r2
            r12.f83428f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L191
        L190:
            return r4
        L191:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L199
        L194:
            if (r1 == 0) goto L199
            r1.close()
        L199:
            throw r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r5) {
            r4 = this;
            z8.h r5 = (p514z8.h) r5
            java.lang.String r0 = "queueItemDownloadables"
            kotlin.jvm.internal.l.g(r5, r0)
            H8.b r0 = r5.f87278a
            long r0 = r0.f6179a
            java.util.ArrayList r0 = r5.f87279b
            r0.size()
            java.lang.Object r4 = r4.f3284a
            E8.e r4 = (E8.e) r4
            r4.getClass()
            H8.b r0 = r5.f87278a
            java.util.ArrayList r1 = r5.f87279b
            boolean r1 = r1.isEmpty()
            java.lang.String r2 = r0.f6183e
            if (r1 != 0) goto L39
            C8.f r1 = new C8.f
            java.util.ArrayList r2 = r5.f87279b
            r1.<init>(r0, r2)
            r4.f(r1)
            Xh.b<w8.c> r1 = r4.f3277k
            w8.d r2 = new w8.d
            r2.<init>(r5)
            r1.c(r2)
            goto Ld4
        L39:
            F8.h r1 = r5.f87281d
            int[] r2 = E8.e.a.f3282c
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            r3 = 3
            if (r1 == r2) goto Lbb
            r5 = 2
            if (r1 == r5) goto Lb0
            if (r1 == r3) goto L9b
            r5 = 4
            r2 = 0
            if (r1 == r5) goto L82
            r5 = 5
            if (r1 == r5) goto L55
            goto Ld4
        L55:
            r0.f6189x = r3
            r4.e()
            w8.a r5 = new w8.a
            w8.c$a r1 = w8.c.a.CANCELALL
            r5.<init>(r1)
            Xh.b<w8.c> r1 = r4.f3277k
            r1.c(r5)
            G8.x r5 = r4.f3273f
            C8.b r1 = new C8.b
            r1.<init>(r0)
            r5.i(r1)
            s8.a r5 = r4.f3271d
            B8.a r1 = new B8.a
            B8.a$a r3 = B8.a.EnumC0014a.ERROR_LOW_SPACE
            r1.<init>(r3, r2)
            r5.b(r1)
            G8.x r5 = r4.f3273f
            r5.a()
            goto Ld4
        L82:
            r0.f6189x = r3
            G8.x r5 = r4.f3273f
            C8.b r1 = new C8.b
            r1.<init>(r0)
            r5.i(r1)
            s8.a r5 = r4.f3271d
            B8.a r1 = new B8.a
            B8.a$a r3 = B8.a.EnumC0014a.SERVER_CONSTRAINT_ERROR
            r1.<init>(r3, r2)
            r5.b(r1)
            goto Ld4
        L9b:
            r4.e()
            w8.a r5 = new w8.a
            w8.c$a r1 = w8.c.a.CANCELALL
            r5.<init>(r1)
            Xh.b<w8.c> r1 = r4.f3277k
            r1.c(r5)
            G8.x r5 = r4.f3273f
            r5.a()
            goto Ld4
        Lb0:
            G8.x r5 = r4.f3273f
            C8.b r1 = new C8.b
            r1.<init>(r0)
            r5.i(r1)
            goto Ld4
        Lbb:
            r0.f6189x = r3
            G8.x r1 = r4.f3273f
            C8.b r3 = new C8.b
            r3.<init>(r0)
            r1.i(r3)
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r5 = r5.f87282e
            if (r5 == 0) goto Lcf
            com.apple.android.music.playback.player.mediasource.PurchaseResponse$ErrorCode r1 = com.apple.android.music.playback.player.mediasource.PurchaseResponse.ErrorCode.ITUNES_STORE_ERROR
            if (r5 == r1) goto Ld4
        Lcf:
            int r5 = r4.f3266L
            int r5 = r5 + r2
            r4.f3266L = r5
        Ld4:
            java.util.LinkedHashMap r5 = r4.f3278x
            monitor-enter(r5)
            java.util.LinkedHashMap r4 = r4.f3278x     // Catch: java.lang.Throwable -> Le7
            long r0 = r0.f6179a     // Catch: java.lang.Throwable -> Le7
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> Le7
            java.lang.Object r4 = r4.remove(r0)     // Catch: java.lang.Throwable -> Le7
            Ah.b r4 = (Ah.b) r4     // Catch: java.lang.Throwable -> Le7
            monitor-exit(r5)
            return
        Le7:
            r4 = move-exception
            monitor-exit(r5)
            throw r4
    }

    @Override // p245le.InterfaceC5409n
    public void accept(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            Ve.l r5 = (Ve.l) r5
            pe.d r4 = (p324pe.d) r4
            ke.a r0 = p324pe.c.l
            android.os.IInterface r4 = r4.z()
            pe.a r4 = (p324pe.a) r4
            android.os.Parcel r0 = android.os.Parcel.obtain()
            java.lang.String r1 = r4.f5397g
            r0.writeInterfaceToken(r1)
            int r1 = Ge.c.f5398a
            r1 = 1
            java.lang.Object r3 = r3.f3284a
            ne.p r3 = (p283ne.C5541p) r3
            r2 = 0
            if (r3 != 0) goto L23
            r0.writeInt(r2)
            goto L29
        L23:
            r0.writeInt(r1)
            r3.writeToParcel(r0, r2)
        L29:
            android.os.IBinder r3 = r4.f5396f     // Catch: java.lang.Throwable -> L36
            r4 = 0
            r3.transact(r1, r0, r4, r1)     // Catch: java.lang.Throwable -> L36
            r0.recycle()
            r5.b(r4)
            return
        L36:
            r3 = move-exception
            r0.recycle()
            throw r3
    }

    public java.lang.Object b(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.util.Map r28, p150gi.c r29) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r29
            boolean r4 = r3 instanceof p474x9.C6803i
            if (r4 == 0) goto L1b
            r4 = r3
            x9.i r4 = (p474x9.C6803i) r4
            int r5 = r4.f83455f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83455f = r5
            goto L20
        L1b:
            x9.i r4 = new x9.i
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83453d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83455f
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
            java.lang.Object r0 = r4.f83450a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L1ab
        L48:
            java.lang.Object r0 = r4.f83450a
            p020ai.r.b(r3)
            goto L16b
        L4f:
            java.lang.Object r0 = r4.f83452c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83451b
            java.lang.Object r0 = r4.f83450a
            r6 = r0
            x9.d1 r6 = (p474x9.C6790d1) r6
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L138
        L60:
            r0 = move-exception
            goto L17d
        L63:
            r0 = move-exception
            goto L174
        L66:
            java.lang.Object r0 = r4.f83452c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83451b
            java.lang.Object r2 = r4.f83450a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r6 = r2
            r2 = r1
            goto L111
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
            r4.f83450a = r6
            java.lang.String r1 = "GET"
            r4.f83451b = r1
            r4.f83452c = r14
            r4.f83455f = r11
            java.lang.Object r0 = r0.f3284a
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
            if (r3 != r5) goto L10f
            goto L1aa
        L10f:
            r2 = r0
            r0 = r14
        L111:
            r1 = r3
            jk.D r1 = (jk.D) r1
            if (r1 == 0) goto L11e
            int r3 = r1.f61296d     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r8.<init>(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L11f
        L11e:
            r8 = r12
        L11f:
            Xj.c r3 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            Xj.b r3 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            x9.h r9 = new x9.h     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r9.<init>(r1, r0, r8, r12)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83450a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83451b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83452c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83455f = r10     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Object r3 = Nj.C1699g.f(r3, r9, r4)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            if (r3 != r5) goto L138
            goto L1aa
        L138:
            boolean r0 = r7.equals(r2)
            if (r0 == 0) goto L16e
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            if (r0 != r2) goto L16e
            r6.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r2 = new x9.e1
            r2.<init>(r1, r12)
            r4.f83450a = r3
            r4.f83451b = r12
            r4.f83452c = r12
            r1 = 3
            r4.f83455f = r1
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r4)
            if (r0 != r5) goto L166
            goto L1aa
        L166:
            r20 = r3
            r3 = r0
            r0 = r20
        L16b:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L16e:
            if (r1 == 0) goto L173
            r1.close()
        L173:
            return r3
        L174:
            r6.getClass()     // Catch: java.lang.Throwable -> L60
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L60
            r0.getMessage()     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L17d:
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
            r4.f83450a = r0
            r4.f83451b = r12
            r4.f83452c = r12
            r1 = 4
            r4.f83455f = r1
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

    public java.lang.Object c(java.lang.Long r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.Map r27, p150gi.c r28) {
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r23
            r3 = r28
            boolean r4 = r3 instanceof p474x9.C6809k
            if (r4 == 0) goto L1b
            r4 = r3
            x9.k r4 = (p474x9.C6809k) r4
            int r5 = r4.f83480f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f83480f = r5
            goto L20
        L1b:
            x9.k r4 = new x9.k
            r4.<init>(r0, r3)
        L20:
            java.lang.Object r3 = r4.f83478d
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f83480f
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
            java.lang.Object r0 = r4.f83475a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L19c
        L48:
            java.lang.Object r0 = r4.f83475a
            p020ai.r.b(r3)
            goto L15c
        L4f:
            java.lang.Object r0 = r4.f83477c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r4.f83476b
            java.lang.Object r0 = r4.f83475a
            r6 = r0
            x9.d1 r6 = (p474x9.C6790d1) r6
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L129
        L60:
            r0 = move-exception
            goto L16e
        L63:
            r0 = move-exception
            goto L165
        L66:
            java.lang.Object r0 = r4.f83477c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r4.f83476b
            java.lang.Object r2 = r4.f83475a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r6 = r2
            r2 = r1
            goto L102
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
            java.lang.String r14 = "/groupings/"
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
            r4.f83475a = r6
            java.lang.String r1 = "GET"
            r4.f83476b = r1
            r4.f83477c = r13
            r4.f83480f = r11
            java.lang.Object r0 = r0.f3284a
            y9.k r0 = (p495y9.k) r0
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
            if (r3 != r5) goto L100
            goto L19b
        L100:
            r2 = r0
            r0 = r13
        L102:
            r1 = r3
            jk.D r1 = (jk.D) r1
            if (r1 == 0) goto L10f
            int r3 = r1.f61296d     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r8.<init>(r3)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            goto L110
        L10f:
            r8 = r12
        L110:
            Xj.c r3 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            Xj.b r3 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            x9.j r9 = new x9.j     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r9.<init>(r1, r0, r8, r12)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83475a = r6     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83476b = r2     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83477c = r1     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            r4.f83480f = r10     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            java.lang.Object r3 = Nj.C1699g.f(r3, r9, r4)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L63
            if (r3 != r5) goto L129
            goto L19b
        L129:
            boolean r0 = r7.equals(r2)
            if (r0 == 0) goto L15f
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            if (r0 != r2) goto L15f
            r6.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r2 = new x9.e1
            r2.<init>(r1, r12)
            r4.f83475a = r3
            r4.f83476b = r12
            r4.f83477c = r12
            r1 = 3
            r4.f83480f = r1
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r4)
            if (r0 != r5) goto L157
            goto L19b
        L157:
            r19 = r3
            r3 = r0
            r0 = r19
        L15c:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L15f:
            if (r1 == 0) goto L164
            r1.close()
        L164:
            return r3
        L165:
            r6.getClass()     // Catch: java.lang.Throwable -> L60
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L60
            r0.getMessage()     // Catch: java.lang.Throwable -> L60
            throw r0     // Catch: java.lang.Throwable -> L60
        L16e:
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L19f
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            if (r2 != r3) goto L19f
            r6.getClass()
            x9.d1 r2 = p474x9.C6790d1.f83404a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            x9.e1 r3 = new x9.e1
            r3.<init>(r1, r12)
            r4.f83475a = r0
            r4.f83476b = r12
            r4.f83477c = r12
            r1 = 4
            r4.f83480f = r1
            java.lang.Object r3 = Nj.C1699g.f(r2, r3, r4)
            if (r3 != r5) goto L19c
        L19b:
            return r5
        L19c:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1a4
        L19f:
            if (r1 == 0) goto L1a4
            r1.close()
        L1a4:
            throw r0
    }

    public java.lang.Object d(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.C6815m
            if (r4 == 0) goto L1c
            r4 = r3
            x9.m r4 = (p474x9.C6815m) r4
            int r5 = r4.f83507f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83507f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.m r4 = new x9.m
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83505d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83507f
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
            java.lang.Object r0 = r12.f83502a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L19b
        L4a:
            java.lang.Object r0 = r12.f83502a
            p020ai.r.b(r3)
            goto L157
        L51:
            java.lang.Object r0 = r12.f83504c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83503b
            java.lang.Object r0 = r12.f83502a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L125
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L16e
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L164
        L6e:
            java.lang.Object r0 = r12.f83504c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83503b
            java.lang.Object r2 = r12.f83502a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lf8
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/editorial/"
            java.lang.String r9 = "/multiplex/"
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
            r12.f83502a = r3
            java.lang.String r1 = "GET"
            r12.f83503b = r1
            r12.f83504c = r9
            r12.f83507f = r7
            java.lang.Object r0 = r0.f3284a
            y9.k r0 = (p495y9.k) r0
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
            if (r5 != r4) goto Lf3
            goto L19a
        Lf3:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf8:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L109
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            goto L10a
        L104:
            r1 = r3
            goto L16e
        L107:
            r1 = r3
            goto L164
        L109:
            r8 = r2
        L10a:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            x9.l r9 = new x9.l     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            r12.f83502a = r5     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            r12.f83503b = r7     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            r12.f83504c = r3     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            r12.f83507f = r0     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            if (r0 != r4) goto L123
            goto L19a
        L123:
            r1 = r3
            r3 = r0
        L125:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L15a
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L15a
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83502a = r3
            r12.f83503b = r2
            r12.f83504c = r2
            r12.f83507f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L152
            goto L19a
        L152:
            r20 = r3
            r3 = r0
            r0 = r20
        L157:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L15a:
            if (r1 == 0) goto L15f
            r1.close()
        L15f:
            return r3
        L160:
            r0 = move-exception
            goto L104
        L162:
            r0 = move-exception
            goto L107
        L164:
            r5.getClass()     // Catch: java.lang.Throwable -> L16d
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L16d
            r0.getMessage()     // Catch: java.lang.Throwable -> L16d
            throw r0     // Catch: java.lang.Throwable -> L16d
        L16d:
            r0 = move-exception
        L16e:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L19e
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L19e
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83502a = r0
            r12.f83503b = r2
            r12.f83504c = r2
            r12.f83507f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L19b
        L19a:
            return r4
        L19b:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1a3
        L19e:
            if (r1 == 0) goto L1a3
            r1.close()
        L1a3:
            throw r0
    }

    public java.lang.Object e(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.util.LinkedHashMap r27, p150gi.c r28) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r28
            boolean r4 = r3 instanceof p474x9.C6821o
            if (r4 == 0) goto L1c
            r4 = r3
            x9.o r4 = (p474x9.C6821o) r4
            int r5 = r4.f83529f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83529f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.o r4 = new x9.o
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83527d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83529f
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
            java.lang.Object r0 = r12.f83524a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L19b
        L4a:
            java.lang.Object r0 = r12.f83524a
            p020ai.r.b(r3)
            goto L157
        L51:
            java.lang.Object r0 = r12.f83526c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83525b
            java.lang.Object r0 = r12.f83524a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L125
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L16e
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L164
        L6e:
            java.lang.Object r0 = r12.f83526c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83525b
            java.lang.Object r2 = r12.f83524a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Lf8
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/editorial/"
            java.lang.String r9 = "/multirooms/"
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
            r12.f83524a = r3
            java.lang.String r1 = "GET"
            r12.f83525b = r1
            r12.f83526c = r9
            r12.f83529f = r7
            java.lang.Object r0 = r0.f3284a
            y9.k r0 = (p495y9.k) r0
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
            if (r5 != r4) goto Lf3
            goto L19a
        Lf3:
            r20 = r5
            r5 = r3
            r3 = r20
        Lf8:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto L109
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            goto L10a
        L104:
            r1 = r3
            goto L16e
        L107:
            r1 = r3
            goto L164
        L109:
            r8 = r2
        L10a:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            x9.n r9 = new x9.n     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            r12.f83524a = r5     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            r12.f83525b = r7     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            r12.f83526c = r3     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            r12.f83529f = r0     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L160 java.lang.Exception -> L162
            if (r0 != r4) goto L123
            goto L19a
        L123:
            r1 = r3
            r3 = r0
        L125:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L15a
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L15a
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83524a = r3
            r12.f83525b = r2
            r12.f83526c = r2
            r12.f83529f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L152
            goto L19a
        L152:
            r20 = r3
            r3 = r0
            r0 = r20
        L157:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L15a:
            if (r1 == 0) goto L15f
            r1.close()
        L15f:
            return r3
        L160:
            r0 = move-exception
            goto L104
        L162:
            r0 = move-exception
            goto L107
        L164:
            r5.getClass()     // Catch: java.lang.Throwable -> L16d
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L16d
            r0.getMessage()     // Catch: java.lang.Throwable -> L16d
            throw r0     // Catch: java.lang.Throwable -> L16d
        L16d:
            r0 = move-exception
        L16e:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L19e
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L19e
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83524a = r0
            r12.f83525b = r2
            r12.f83526c = r2
            r12.f83529f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L19b
        L19a:
            return r4
        L19b:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L1a3
        L19e:
            if (r1 == 0) goto L1a3
            r1.close()
        L1a3:
            throw r0
    }

    public java.lang.Object f(java.lang.Long r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.LinkedHashMap r26, p150gi.c r27) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r27
            boolean r4 = r3 instanceof p474x9.C6827q
            if (r4 == 0) goto L1c
            r4 = r3
            x9.q r4 = (p474x9.C6827q) r4
            int r5 = r4.f83556f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83556f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.q r4 = new x9.q
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83554d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83556f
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
            java.lang.Object r0 = r12.f83551a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L199
        L4a:
            java.lang.Object r0 = r12.f83551a
            p020ai.r.b(r3)
            goto L155
        L51:
            java.lang.Object r0 = r12.f83553c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83552b
            java.lang.Object r0 = r12.f83551a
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
            java.lang.Object r0 = r12.f83553c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83552b
            java.lang.Object r2 = r12.f83551a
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
            java.lang.String r5 = "/v1/editorial/"
            java.lang.String r9 = "/groupings"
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
            r12.f83551a = r3
            java.lang.String r1 = "GET"
            r12.f83552b = r1
            r12.f83553c = r9
            r12.f83556f = r7
            java.lang.Object r0 = r0.f3284a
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
            x9.p r9 = new x9.p     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83551a = r5     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83552b = r7     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83553c = r3     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
            r12.f83556f = r0     // Catch: java.lang.Throwable -> L15e java.lang.Exception -> L160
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
            r12.f83551a = r3
            r12.f83552b = r2
            r12.f83553c = r2
            r12.f83556f = r15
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
            r12.f83551a = r0
            r12.f83552b = r2
            r12.f83553c = r2
            r12.f83556f = r14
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

    public java.lang.Object g(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.util.Map r22, p150gi.c r23) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r23
            boolean r4 = r3 instanceof p474x9.C6832s
            if (r4 == 0) goto L1c
            r4 = r3
            x9.s r4 = (p474x9.C6832s) r4
            int r5 = r4.f83583f
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.f83583f = r5
        L1a:
            r12 = r4
            goto L22
        L1c:
            x9.s r4 = new x9.s
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r12.f83581d
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r12.f83583f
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
            java.lang.Object r0 = r12.f83578a
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            p020ai.r.b(r3)
            goto L187
        L4a:
            java.lang.Object r0 = r12.f83578a
            p020ai.r.b(r3)
            goto L143
        L51:
            java.lang.Object r0 = r12.f83580c
            r1 = r0
            jk.D r1 = (jk.D) r1
            java.lang.String r2 = r12.f83579b
            java.lang.Object r0 = r12.f83578a
            r5 = r0
            x9.d1 r5 = (p474x9.C6790d1) r5
            p020ai.r.b(r3)     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L69
            r7 = r2
            r2 = r8
            goto L111
        L64:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L15a
        L69:
            r0 = move-exception
            r7 = r2
            r2 = r8
            goto L150
        L6e:
            java.lang.Object r0 = r12.f83580c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = r12.f83579b
            java.lang.Object r2 = r12.f83578a
            x9.d1 r2 = (p474x9.C6790d1) r2
            p020ai.r.b(r3)
            r7 = r1
            r5 = r2
            r2 = r8
            r1 = r0
            r0 = r6
            goto Le4
        L82:
            p020ai.r.b(r3)
            x9.d1 r3 = p474x9.C6790d1.f83404a
            java.lang.String r5 = "/v1/editorial/"
            java.lang.String r9 = "/rooms/"
            r10 = r20
            r11 = r21
            java.lang.String r5 = J4.C1480w1.d(r5, r10, r9, r11)
            java.lang.String r9 = "GET "
            java.lang.String r9 = A.b.e(r9, r5)
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            if (r1 == 0) goto Lac
            boolean r11 = Gj.A.Q(r1)
            if (r11 == 0) goto La7
            goto Lac
        La7:
            java.lang.String r11 = "User-Agent"
            r10.put(r11, r1)
        Lac:
            if (r2 == 0) goto Lba
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto Lb5
            goto Lba
        Lb5:
            java.lang.String r1 = "Authorization"
            r10.put(r1, r2)
        Lba:
            r3.getClass()
            r12.f83578a = r3
            java.lang.String r1 = "GET"
            r12.f83579b = r1
            r12.f83580c = r9
            r12.f83583f = r7
            java.lang.Object r0 = r0.f3284a
            y9.k r0 = (p495y9.k) r0
            r2 = r8
            r8 = 0
            r11 = 0
            r7 = r5
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r1
            r1 = r9
            r9 = r10
            r10 = r22
            java.lang.Object r5 = r5.a(r6, r7, r8, r9, r10, r11, r12)
            if (r5 != r4) goto Ldf
            goto L186
        Ldf:
            r16 = r5
            r5 = r3
            r3 = r16
        Le4:
            jk.D r3 = (jk.D) r3
            if (r3 == 0) goto Lf5
            int r6 = r3.f61296d     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L14e
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L14e
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L14e
            goto Lf6
        Lf0:
            r1 = r3
            goto L15a
        Lf3:
            r1 = r3
            goto L150
        Lf5:
            r8 = r2
        Lf6:
            Xj.c r6 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L14e
            Xj.b r6 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L14e
            x9.r r9 = new x9.r     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L14e
            r9.<init>(r3, r1, r8, r2)     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L14e
            r12.f83578a = r5     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L14e
            r12.f83579b = r7     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L14e
            r12.f83580c = r3     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L14e
            r12.f83583f = r0     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L14e
            java.lang.Object r0 = Nj.C1699g.f(r6, r9, r12)     // Catch: java.lang.Throwable -> L14c java.lang.Exception -> L14e
            if (r0 != r4) goto L10f
            goto L186
        L10f:
            r1 = r3
            r3 = r0
        L111:
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L146
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r0 != r6) goto L146
            r5.getClass()
            x9.d1 r0 = p474x9.C6790d1.f83404a
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83578a = r3
            r12.f83579b = r2
            r12.f83580c = r2
            r12.f83583f = r15
            java.lang.Object r0 = Nj.C1699g.f(r0, r5, r12)
            if (r0 != r4) goto L13e
            goto L186
        L13e:
            r16 = r3
            r3 = r0
            r0 = r16
        L143:
            kotlin.Unit r3 = (kotlin.Unit) r3
            return r0
        L146:
            if (r1 == 0) goto L14b
            r1.close()
        L14b:
            return r3
        L14c:
            r0 = move-exception
            goto Lf0
        L14e:
            r0 = move-exception
            goto Lf3
        L150:
            r5.getClass()     // Catch: java.lang.Throwable -> L159
            x9.d1 r3 = p474x9.C6790d1.f83404a     // Catch: java.lang.Throwable -> L159
            r0.getMessage()     // Catch: java.lang.Throwable -> L159
            throw r0     // Catch: java.lang.Throwable -> L159
        L159:
            r0 = move-exception
        L15a:
            boolean r3 = r13.equals(r7)
            if (r3 == 0) goto L18a
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            if (r3 != r6) goto L18a
            r5.getClass()
            x9.d1 r3 = p474x9.C6790d1.f83404a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            x9.e1 r5 = new x9.e1
            r5.<init>(r1, r2)
            r12.f83578a = r0
            r12.f83579b = r2
            r12.f83580c = r2
            r12.f83583f = r14
            java.lang.Object r3 = Nj.C1699g.f(r3, r5, r12)
            if (r3 != r4) goto L187
        L186:
            return r4
        L187:
            kotlin.Unit r3 = (kotlin.Unit) r3
            goto L18f
        L18a:
            if (r1 == 0) goto L18f
            r1.close()
        L18f:
            throw r0
    }
}
