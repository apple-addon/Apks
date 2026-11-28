package Re;

/* JADX INFO: renamed from: Re.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1984t3 extends Re.Y3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f18130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Re.C2006y0 f18131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Re.C2006y0 f18132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Re.C2006y0 f18133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Re.C2006y0 f18134h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Re.C2006y0 f18135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Re.C2006y0 f18136k;

    public C1984t3(Re.c4 r5) {
            r4 = this;
            r4.<init>(r5)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r4.f18130d = r5
            Re.y0 r5 = new Re.y0
            Re.x0 r0 = r4.d()
            java.lang.String r1 = "last_delete_stale"
            r2 = 0
            r5.<init>(r0, r1, r2)
            r4.f18131e = r5
            Re.y0 r5 = new Re.y0
            Re.x0 r0 = r4.d()
            java.lang.String r1 = "last_delete_stale_batch"
            r5.<init>(r0, r1, r2)
            r4.f18132f = r5
            Re.y0 r5 = new Re.y0
            Re.x0 r0 = r4.d()
            java.lang.String r1 = "backoff"
            r5.<init>(r0, r1, r2)
            r4.f18133g = r5
            Re.y0 r5 = new Re.y0
            Re.x0 r0 = r4.d()
            java.lang.String r1 = "last_upload"
            r5.<init>(r0, r1, r2)
            r4.f18134h = r5
            Re.y0 r5 = new Re.y0
            Re.x0 r0 = r4.d()
            java.lang.String r1 = "last_upload_attempt"
            r5.<init>(r0, r1, r2)
            r4.f18135j = r5
            Re.y0 r5 = new Re.y0
            Re.x0 r0 = r4.d()
            java.lang.String r1 = "midnight_offset"
            r5.<init>(r0, r1, r2)
            r4.f18136k = r5
            return
    }

    @Override // Re.Y3
    public final boolean o() {
            r0 = this;
            r0 = 0
            return r0
    }

    @java.lang.Deprecated
    public final java.lang.String p(java.lang.String r2, boolean r3) {
            r1 = this;
            r1.g()
            if (r3 == 0) goto Le
            android.util.Pair r1 = r1.q(r2)
            java.lang.Object r1 = r1.first
            java.lang.String r1 = (java.lang.String) r1
            goto L10
        Le:
            java.lang.String r1 = "00000000-0000-0000-0000-000000000000"
        L10:
            java.security.MessageDigest r2 = Re.o4.u0()
            if (r2 != 0) goto L18
            r1 = 0
            return r1
        L18:
            java.util.Locale r3 = java.util.Locale.US
            java.math.BigInteger r0 = new java.math.BigInteger
            byte[] r1 = r1.getBytes()
            byte[] r1 = r2.digest(r1)
            r2 = 1
            r0.<init>(r2, r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0}
            java.lang.String r2 = "%032X"
            java.lang.String r1 = java.lang.String.format(r3, r2, r1)
            return r1
    }

    @java.lang.Deprecated
    public final android.util.Pair<java.lang.String, java.lang.Boolean> q(java.lang.String r14) {
            r13 = this;
            java.lang.String r0 = ""
            r13.g()
            Re.R0 r1 = r13.f18141a
            se.a r2 = r1.f17572H
            r2.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            java.util.HashMap r4 = r13.f18130d
            java.lang.Object r5 = r4.get(r14)
            Re.r3 r5 = (Re.C1974r3) r5
            if (r5 == 0) goto L2e
            long r6 = r5.f18091c
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 >= 0) goto L2e
            android.util.Pair r13 = new android.util.Pair
            boolean r14 = r5.f18090b
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            java.lang.String r0 = r5.f18089a
            r13.<init>(r0, r14)
            return r13
        L2e:
            Re.j r6 = r1.f17595g
            r6.getClass()
            Re.S<java.lang.Long> r7 = Re.I.f17351b
            long r7 = r6.n(r14, r7)
            long r7 = r7 + r2
            android.content.Context r1 = r1.f17583a     // Catch: java.lang.Exception -> L41 android.content.pm.PackageManager.NameNotFoundException -> L43
            Vd.a$a r1 = Vd.a.a(r1)     // Catch: java.lang.Exception -> L41 android.content.pm.PackageManager.NameNotFoundException -> L43
            goto L61
        L41:
            r1 = move-exception
            goto L7f
        L43:
            if (r5 == 0) goto L60
            long r9 = r5.f18091c     // Catch: java.lang.Exception -> L41
            Re.S<java.lang.Long> r1 = Re.I.f17354c     // Catch: java.lang.Exception -> L41
            long r11 = r6.n(r14, r1)     // Catch: java.lang.Exception -> L41
            long r9 = r9 + r11
            int r1 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r1 >= 0) goto L60
            android.util.Pair r1 = new android.util.Pair     // Catch: java.lang.Exception -> L41
            java.lang.String r2 = r5.f18089a     // Catch: java.lang.Exception -> L41
            boolean r3 = r5.f18090b     // Catch: java.lang.Exception -> L41
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Exception -> L41
            r1.<init>(r2, r3)     // Catch: java.lang.Exception -> L41
            return r1
        L60:
            r1 = 0
        L61:
            if (r1 != 0) goto L6d
            android.util.Pair r1 = new android.util.Pair     // Catch: java.lang.Exception -> L41
            java.lang.String r2 = "00000000-0000-0000-0000-000000000000"
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L41
            r1.<init>(r2, r3)     // Catch: java.lang.Exception -> L41
            return r1
        L6d:
            java.lang.String r2 = r1.f24165a     // Catch: java.lang.Exception -> L41
            boolean r1 = r1.f24166b
            if (r2 == 0) goto L79
            Re.r3 r3 = new Re.r3     // Catch: java.lang.Exception -> L41
            r3.<init>(r1, r2, r7)     // Catch: java.lang.Exception -> L41
            goto L90
        L79:
            Re.r3 r3 = new Re.r3     // Catch: java.lang.Exception -> L41
            r3.<init>(r1, r0, r7)     // Catch: java.lang.Exception -> L41
            goto L90
        L7f:
            Re.m0 r13 = r13.j()
            java.lang.String r2 = "Unable to get advertising id"
            Re.o0 r13 = r13.f17997y
            r13.a(r1, r2)
            Re.r3 r3 = new Re.r3
            r13 = 0
            r3.<init>(r13, r0, r7)
        L90:
            r4.put(r14, r3)
            android.util.Pair r13 = new android.util.Pair
            boolean r14 = r3.f18090b
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            java.lang.String r0 = r3.f18089a
            r13.<init>(r0, r14)
            return r13
    }
}
