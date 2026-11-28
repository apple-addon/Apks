package androidx.media3.exoplayer.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements androidx.media3.exoplayer.drm.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F3.f.a f31965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f31966b;

    public u(java.lang.String r1, boolean r2, F3.f.a r3) {
            r0 = this;
            r0.<init>()
            if (r2 == 0) goto Le
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto Lc
            goto Le
        Lc:
            r1 = 0
            goto Lf
        Le:
            r1 = 1
        Lf:
            F3.m.n(r1)
            r0.f31965a = r3
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f31966b = r1
            return
    }

    @Override // androidx.media3.exoplayer.drm.x
    public final androidx.media3.exoplayer.drm.x.a executeProvisionRequest(java.util.UUID r29, androidx.media3.exoplayer.drm.p.b r30) throws androidx.media3.exoplayer.drm.y {
            r28 = this;
            r0 = r30
            java.util.Objects.toString(r29)
            java.util.Objects.toString(r0)
            java.lang.String r1 = r0.f31955b
            int r1 = C3.d0.f1720a
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r3 = r0.f31954a
            r1.<init>(r3, r2)
            java.lang.String r1 = "{\"signedRequest\":\""
            byte[] r1 = r1.getBytes(r2)
            java.lang.String r4 = "\"}"
            byte[] r2 = r4.getBytes(r2)
            byte[][] r1 = new byte[][]{r1, r3, r2}
            r2 = 0
            r3 = r2
            r4 = r3
        L28:
            r5 = 3
            if (r3 >= r5) goto L32
            r5 = r1[r3]
            int r5 = r5.length
            int r4 = r4 + r5
            int r3 = r3 + 1
            goto L28
        L32:
            byte[] r8 = new byte[r4]
            r3 = r2
            r6 = r3
        L36:
            if (r3 >= r5) goto L43
            r7 = r1[r3]
            int r9 = r7.length
            java.lang.System.arraycopy(r7, r2, r8, r6, r9)
            int r7 = r7.length
            int r6 = r6 + r7
            int r3 = r3 + 1
            goto L36
        L43:
            r3 = r28
            F3.f$a r1 = r3.f31965a
            F3.f r1 = r1.createDataSource()
            Xf.a r3 = Xf.a.f26377i
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r5 = "Content-Type"
            Fi.i.c(r5, r3)
            java.lang.String r6 = "Content-Length"
            Fi.i.c(r6, r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r5, r3, r6, r4}
            r4 = 2
            r5 = 0
            Uf.m0 r17 = Uf.m0.j(r4, r3, r5)
            F3.A r3 = new F3.A
            r3.<init>(r1)
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            java.lang.String r0 = r0.f31955b
            android.net.Uri r6 = android.net.Uri.parse(r0)
            java.lang.String r0 = "The uri must be set."
            F3.m.u(r6, r0)
            F3.n r19 = new F3.n
            r13 = -1
            r15 = 0
            r9 = 0
            r7 = 2
            r11 = 0
            r16 = 1
            r1 = r5
            r5 = r19
            r5.<init>(r6, r7, r8, r9, r11, r13, r15, r16, r17)
            r5 = r2
            r4 = r19
        L90:
            F3.l r6 = new F3.l     // Catch: java.lang.Exception -> Lc2
            r6.<init>(r3, r4)     // Catch: java.lang.Exception -> Lc2
            byte[] r0 = Vf.b.b(r6)     // Catch: java.lang.Throwable -> Lc5 F3.w -> Lc7
            R3.q r18 = new R3.q     // Catch: java.lang.Throwable -> Lc5 F3.w -> Lc7
            android.net.Uri r7 = r3.f3706c     // Catch: java.lang.Throwable -> Lc5 F3.w -> Lc7
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r8 = r3.f3707d     // Catch: java.lang.Throwable -> Lc5 F3.w -> Lc7
            long r22 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Lc5 F3.w -> Lc7
            int r9 = r0.length     // Catch: java.lang.Throwable -> Lc5 F3.w -> Lc7
            long r9 = (long) r9     // Catch: java.lang.Throwable -> Lc5 F3.w -> Lc7
            r24 = 0
            r20 = r7
            r21 = r8
            r26 = r9
            r18.<init>(r19, r20, r21, r22, r24, r26)     // Catch: java.lang.Throwable -> Lc5 F3.w -> Lc7
            r7 = r18
            androidx.media3.exoplayer.drm.x$a$a r8 = new androidx.media3.exoplayer.drm.x$a$a     // Catch: java.lang.Throwable -> Lc5 F3.w -> Lc7
            r8.<init>(r0)     // Catch: java.lang.Throwable -> Lc5 F3.w -> Lc7
            r8.f31972b = r7     // Catch: java.lang.Throwable -> Lc5 F3.w -> Lc7
            androidx.media3.exoplayer.drm.x$a r0 = new androidx.media3.exoplayer.drm.x$a     // Catch: java.lang.Throwable -> Lc5 F3.w -> Lc7
            r0.<init>(r8)     // Catch: java.lang.Throwable -> Lc5 F3.w -> Lc7
            C3.d0.h(r6)     // Catch: java.lang.Exception -> Lc2
            return r0
        Lc2:
            r0 = move-exception
            r15 = r0
            goto L10c
        Lc5:
            r0 = move-exception
            goto L108
        Lc7:
            r0 = move-exception
            int r7 = r0.f3811c     // Catch: java.lang.Throwable -> Lc5
            r8 = 307(0x133, float:4.3E-43)
            if (r7 == r8) goto Ld2
            r8 = 308(0x134, float:4.32E-43)
            if (r7 != r8) goto Lf0
        Ld2:
            r7 = 5
            if (r5 >= r7) goto Lf0
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r7 = r0.f3812d     // Catch: java.lang.Throwable -> Lc5
            if (r7 == 0) goto Lf0
            java.lang.String r8 = "Location"
            java.lang.Object r7 = r7.get(r8)     // Catch: java.lang.Throwable -> Lc5
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> Lc5
            if (r7 == 0) goto Lf0
            boolean r8 = r7.isEmpty()     // Catch: java.lang.Throwable -> Lc5
            if (r8 != 0) goto Lf0
            java.lang.Object r7 = r7.get(r2)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> Lc5
            goto Lf1
        Lf0:
            r7 = r1
        Lf1:
            if (r7 == 0) goto L107
            int r5 = r5 + 1
            F3.n$a r0 = r4.a()     // Catch: java.lang.Throwable -> Lc5
            android.net.Uri r4 = android.net.Uri.parse(r7)     // Catch: java.lang.Throwable -> Lc5
            r0.f3768a = r4     // Catch: java.lang.Throwable -> Lc5
            F3.n r4 = r0.a()     // Catch: java.lang.Throwable -> Lc5
            C3.d0.h(r6)     // Catch: java.lang.Exception -> Lc2
            goto L90
        L107:
            throw r0     // Catch: java.lang.Throwable -> Lc5
        L108:
            C3.d0.h(r6)     // Catch: java.lang.Exception -> Lc2
            throw r0     // Catch: java.lang.Exception -> Lc2
        L10c:
            r15.getMessage()
            android.net.Uri r0 = r3.f3706c
            java.util.Objects.toString(r0)
            androidx.media3.exoplayer.drm.y r9 = new androidx.media3.exoplayer.drm.y
            android.net.Uri r11 = r3.f3706c
            F3.f r0 = r3.f3704a
            java.util.Map r12 = r0.getResponseHeaders()
            long r13 = r3.f3705b
            r10 = r19
            r9.<init>(r10, r11, r12, r13, r15)
            throw r9
    }
}
