package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p146ge.C4993b f52909d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f52910e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f52911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map f52912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Map f52913c;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "ApplicationAnalyticsUtils"
            r0.<init>(r2, r1)
            com.google.android.gms.internal.cast.G2.f52909d = r0
            java.lang.String r0 = "22.2.0"
            com.google.android.gms.internal.cast.G2.f52910e = r0
            return
    }

    public G2(java.lang.String r1, android.os.Bundle r2) {
            r0 = this;
            r0.<init>()
            r0.f52911a = r1
            java.lang.String r1 = "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR"
            java.util.Map r1 = com.google.android.gms.internal.cast.H.a(r1, r2)
            r0.f52912b = r1
            java.lang.String r1 = "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"
            java.util.Map r1 = com.google.android.gms.internal.cast.H.a(r1, r2)
            r0.f52913c = r1
            return
    }

    public final com.google.android.gms.internal.cast.C4436k3 a(com.google.android.gms.internal.cast.C4506t2 r5, int r6) {
            r4 = this;
            com.google.android.gms.internal.cast.j3 r5 = r4.b(r5)
            com.google.android.gms.internal.cast.c3 r0 = r5.h()
            com.google.android.gms.internal.cast.b3 r0 = com.google.android.gms.internal.cast.C4372c3.q(r0)
            java.util.Map r1 = r4.f52913c
            if (r1 == 0) goto L29
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            boolean r3 = r1.containsKey(r2)
            if (r3 != 0) goto L1b
            goto L29
        L1b:
            java.lang.Object r1 = r1.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            p283ne.C5538m.h(r1)
            int r1 = r1.intValue()
            goto L2b
        L29:
            int r1 = r6 + 10000
        L2b:
            r0.e()
            com.google.android.gms.internal.cast.K6 r2 = r0.f52922b
            com.google.android.gms.internal.cast.c3 r2 = (com.google.android.gms.internal.cast.C4372c3) r2
            r2.v(r1)
            java.util.Map r4 = r4.f52912b
            if (r4 == 0) goto L52
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            boolean r2 = r4.containsKey(r1)
            if (r2 != 0) goto L44
            goto L52
        L44:
            java.lang.Object r4 = r4.get(r1)
            java.lang.Integer r4 = (java.lang.Integer) r4
            p283ne.C5538m.h(r4)
            int r4 = r4.intValue()
            goto L54
        L52:
            int r4 = r6 + 10000
        L54:
            r0.e()
            com.google.android.gms.internal.cast.K6 r6 = r0.f52922b
            com.google.android.gms.internal.cast.c3 r6 = (com.google.android.gms.internal.cast.C4372c3) r6
            r6.w(r4)
            com.google.android.gms.internal.cast.K6 r4 = r0.g()
            com.google.android.gms.internal.cast.c3 r4 = (com.google.android.gms.internal.cast.C4372c3) r4
            r5.i(r4)
            com.google.android.gms.internal.cast.K6 r4 = r5.g()
            com.google.android.gms.internal.cast.k3 r4 = (com.google.android.gms.internal.cast.C4436k3) r4
            return r4
    }

    public final com.google.android.gms.internal.cast.C4428j3 b(com.google.android.gms.internal.cast.C4506t2 r9) {
            r8 = this;
            com.google.android.gms.internal.cast.j3 r0 = com.google.android.gms.internal.cast.C4436k3.q()
            long r1 = r9.f53297d
            r0.e()
            com.google.android.gms.internal.cast.K6 r3 = r0.f52922b
            com.google.android.gms.internal.cast.k3 r3 = (com.google.android.gms.internal.cast.C4436k3) r3
            r3.s(r1)
            int r1 = r9.f53298e
            int r2 = r1 + 1
            r9.f53298e = r2
            r0.e()
            com.google.android.gms.internal.cast.K6 r2 = r0.f52922b
            com.google.android.gms.internal.cast.k3 r2 = (com.google.android.gms.internal.cast.C4436k3) r2
            r2.y(r1)
            java.lang.String r1 = r9.f53296c
            if (r1 == 0) goto L2e
            r0.e()
            com.google.android.gms.internal.cast.K6 r2 = r0.f52922b
            com.google.android.gms.internal.cast.k3 r2 = (com.google.android.gms.internal.cast.C4436k3) r2
            r2.x(r1)
        L2e:
            com.google.android.gms.internal.cast.e5 r1 = com.google.android.gms.internal.cast.C4398f5.p()
            java.lang.String r2 = r9.f53301h
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L52
            java.lang.String r2 = r9.f53301h
            r0.e()
            com.google.android.gms.internal.cast.K6 r3 = r0.f52922b
            com.google.android.gms.internal.cast.k3 r3 = (com.google.android.gms.internal.cast.C4436k3) r3
            r3.t(r2)
            java.lang.String r2 = r9.f53301h
            r1.e()
            com.google.android.gms.internal.cast.K6 r3 = r1.f52922b
            com.google.android.gms.internal.cast.f5 r3 = (com.google.android.gms.internal.cast.C4398f5) r3
            r3.q(r2)
        L52:
            java.lang.String r2 = r9.f53302i
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L66
            java.lang.String r2 = r9.f53302i
            r1.e()
            com.google.android.gms.internal.cast.K6 r3 = r1.f52922b
            com.google.android.gms.internal.cast.f5 r3 = (com.google.android.gms.internal.cast.C4398f5) r3
            r3.r(r2)
        L66:
            java.lang.String r2 = r9.f53303j
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L7a
            java.lang.String r2 = r9.f53303j
            r1.e()
            com.google.android.gms.internal.cast.K6 r3 = r1.f52922b
            com.google.android.gms.internal.cast.f5 r3 = (com.google.android.gms.internal.cast.C4398f5) r3
            r3.s(r2)
        L7a:
            java.lang.String r2 = r9.f53304k
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L8e
            java.lang.String r2 = r9.f53304k
            r1.e()
            com.google.android.gms.internal.cast.K6 r3 = r1.f52922b
            com.google.android.gms.internal.cast.f5 r3 = (com.google.android.gms.internal.cast.C4398f5) r3
            r3.t(r2)
        L8e:
            java.lang.String r2 = r9.l
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto La2
            java.lang.String r2 = r9.l
            r1.e()
            com.google.android.gms.internal.cast.K6 r3 = r1.f52922b
            com.google.android.gms.internal.cast.f5 r3 = (com.google.android.gms.internal.cast.C4398f5) r3
            r3.u(r2)
        La2:
            java.lang.String r2 = r9.f53305m
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto Lb6
            java.lang.String r2 = r9.f53305m
            r1.e()
            com.google.android.gms.internal.cast.K6 r3 = r1.f52922b
            com.google.android.gms.internal.cast.f5 r3 = (com.google.android.gms.internal.cast.C4398f5) r3
            r3.v(r2)
        Lb6:
            int r2 = r9.f53306n
            r3 = 2
            r4 = 1
            if (r2 == r4) goto Lcd
            r5 = 3
            if (r2 == r3) goto Lce
            r6 = 4
            if (r2 == r5) goto Lcb
            r5 = 5
            if (r2 == r6) goto Lce
            if (r2 == r5) goto Lc9
            r5 = r4
            goto Lce
        Lc9:
            r5 = 6
            goto Lce
        Lcb:
            r5 = r6
            goto Lce
        Lcd:
            r5 = r3
        Lce:
            r1.e()
            com.google.android.gms.internal.cast.K6 r2 = r1.f52922b
            com.google.android.gms.internal.cast.f5 r2 = (com.google.android.gms.internal.cast.C4398f5) r2
            r2.w(r5)
            com.google.android.gms.internal.cast.K6 r1 = r1.g()
            com.google.android.gms.internal.cast.f5 r1 = (com.google.android.gms.internal.cast.C4398f5) r1
            r0.e()
            com.google.android.gms.internal.cast.K6 r2 = r0.f52922b
            com.google.android.gms.internal.cast.k3 r2 = (com.google.android.gms.internal.cast.C4436k3) r2
            r2.D(r1)
            com.google.android.gms.internal.cast.Y2 r1 = com.google.android.gms.internal.cast.Z2.p()
            r1.e()
            com.google.android.gms.internal.cast.K6 r2 = r1.f52922b
            com.google.android.gms.internal.cast.Z2 r2 = (com.google.android.gms.internal.cast.Z2) r2
            java.lang.String r5 = com.google.android.gms.internal.cast.G2.f52910e
            r2.r(r5)
            r1.e()
            com.google.android.gms.internal.cast.K6 r2 = r1.f52922b
            com.google.android.gms.internal.cast.Z2 r2 = (com.google.android.gms.internal.cast.Z2) r2
            java.lang.String r8 = r8.f52911a
            r2.q(r8)
            com.google.android.gms.internal.cast.K6 r8 = r1.g()
            com.google.android.gms.internal.cast.Z2 r8 = (com.google.android.gms.internal.cast.Z2) r8
            r0.e()
            com.google.android.gms.internal.cast.K6 r1 = r0.f52922b
            com.google.android.gms.internal.cast.k3 r1 = (com.google.android.gms.internal.cast.C4436k3) r1
            r1.B(r8)
            com.google.android.gms.internal.cast.b3 r8 = com.google.android.gms.internal.cast.C4372c3.p()
            java.lang.String r1 = r9.f53295b
            if (r1 == 0) goto L13c
            com.google.android.gms.internal.cast.G3 r1 = com.google.android.gms.internal.cast.H3.p()
            java.lang.String r2 = r9.f53295b
            r1.e()
            com.google.android.gms.internal.cast.K6 r5 = r1.f52922b
            com.google.android.gms.internal.cast.H3 r5 = (com.google.android.gms.internal.cast.H3) r5
            r5.q(r2)
            com.google.android.gms.internal.cast.K6 r1 = r1.g()
            com.google.android.gms.internal.cast.H3 r1 = (com.google.android.gms.internal.cast.H3) r1
            r8.e()
            com.google.android.gms.internal.cast.K6 r2 = r8.f52922b
            com.google.android.gms.internal.cast.c3 r2 = (com.google.android.gms.internal.cast.C4372c3) r2
            r2.s(r1)
        L13c:
            r8.e()
            com.google.android.gms.internal.cast.K6 r1 = r8.f52922b
            com.google.android.gms.internal.cast.c3 r1 = (com.google.android.gms.internal.cast.C4372c3) r1
            r2 = 0
            r1.t(r2)
            java.lang.String r1 = r9.f53299f
            if (r1 == 0) goto L182
            java.lang.String r5 = "-"
            java.lang.String r6 = ""
            java.lang.String r5 = r1.replace(r5, r6)     // Catch: java.lang.NumberFormatException -> L16b
            int r6 = r5.length()     // Catch: java.lang.NumberFormatException -> L16b
            r7 = 16
            int r6 = java.lang.Math.min(r7, r6)     // Catch: java.lang.NumberFormatException -> L16b
            java.lang.String r5 = r5.substring(r2, r6)     // Catch: java.lang.NumberFormatException -> L16b
            java.math.BigInteger r6 = new java.math.BigInteger     // Catch: java.lang.NumberFormatException -> L16b
            r6.<init>(r5, r7)     // Catch: java.lang.NumberFormatException -> L16b
            long r5 = r6.longValue()     // Catch: java.lang.NumberFormatException -> L16b
            goto L178
        L16b:
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            ge.b r5 = com.google.android.gms.internal.cast.G2.f52909d
            java.lang.String r6 = "receiverSessionId %s is not valid for hash"
            r5.c(r6, r1)
            r5 = 0
        L178:
            r8.e()
            com.google.android.gms.internal.cast.K6 r1 = r8.f52922b
            com.google.android.gms.internal.cast.c3 r1 = (com.google.android.gms.internal.cast.C4372c3) r1
            r1.u(r5)
        L182:
            int r1 = r9.f53300g
            r8.e()
            com.google.android.gms.internal.cast.K6 r5 = r8.f52922b
            com.google.android.gms.internal.cast.c3 r5 = (com.google.android.gms.internal.cast.C4372c3) r5
            r5.x(r1)
            com.google.android.gms.internal.cast.F r1 = r9.f53294a
            int r1 = r1.f52899g
            if (r1 != r3) goto L195
            goto L196
        L195:
            r4 = r2
        L196:
            r8.e()
            com.google.android.gms.internal.cast.K6 r1 = r8.f52922b
            com.google.android.gms.internal.cast.c3 r1 = (com.google.android.gms.internal.cast.C4372c3) r1
            r1.y(r4)
            boolean r9 = r9.f53307o
            r8.e()
            com.google.android.gms.internal.cast.K6 r1 = r8.f52922b
            com.google.android.gms.internal.cast.c3 r1 = (com.google.android.gms.internal.cast.C4372c3) r1
            r1.B(r9)
            r0.e()
            com.google.android.gms.internal.cast.K6 r9 = r0.f52922b
            com.google.android.gms.internal.cast.k3 r9 = (com.google.android.gms.internal.cast.C4436k3) r9
            com.google.android.gms.internal.cast.K6 r8 = r8.g()
            com.google.android.gms.internal.cast.c3 r8 = (com.google.android.gms.internal.cast.C4372c3) r8
            r9.z(r8)
            return r0
    }
}
