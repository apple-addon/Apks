package Re;

/* JADX INFO: renamed from: Re.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1919g2 extends Re.AbstractC1990v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.I1 f17843e;

    public C1919g2(Re.I1 r1, Re.InterfaceC1997w1 r2) {
            r0 = this;
            r0.f17843e = r1
            r0.<init>(r2)
            return
    }

    @Override // Re.AbstractC1990v
    public final void c() {
            r15 = this;
            Re.I1 r15 = r15.f17843e
            Re.R0 r1 = r15.f18141a
            java.lang.String r2 = "v118003."
            Re.O0 r0 = r1.f17601k
            Re.R0.h(r0)
            r0.g()
            Re.w2 r4 = r1.f17576T
            Re.R0.h(r4)
            Re.R0.h(r4)
            Re.b0 r0 = r1.o()
            java.lang.String r5 = r0.p()
            java.lang.String r0 = "google_analytics_adid_collection_enabled"
            Re.j r3 = r1.f17595g
            java.lang.Boolean r0 = r3.q(r0)
            r10 = 0
            r3 = 1
            if (r0 == 0) goto L33
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L31
            goto L33
        L31:
            r0 = r10
            goto L34
        L33:
            r0 = r3
        L34:
            Re.m0 r6 = r1.f17600j
            if (r0 != 0) goto L44
            Re.R0.h(r6)
            java.lang.String r0 = "ADID collection is disabled from Manifest. Skipping"
            Re.o0 r1 = r6.f17987H
            r1.b(r0)
            goto L2ac
        L44:
            Re.x0 r7 = r1.f17597h
            Re.R0.g(r7)
            r7.g()
            Re.y1 r0 = r7.s()
            Re.y1$a r8 = Re.C2007y1.a.zza
            boolean r0 = r0.i(r8)
            java.lang.String r8 = ""
            if (r0 != 0) goto L63
            android.util.Pair r0 = new android.util.Pair
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r0.<init>(r8, r9)
        L61:
            r8 = r0
            goto Lc5
        L63:
            Re.R0 r0 = r7.f18141a
            se.a r9 = r0.f17572H
            r9.getClass()
            long r11 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r9 = r7.f18203j
            if (r9 == 0) goto L86
            long r13 = r7.l
            int r9 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r9 >= 0) goto L86
            android.util.Pair r0 = new android.util.Pair
            java.lang.String r8 = r7.f18203j
            boolean r9 = r7.f18204k
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r0.<init>(r8, r9)
            goto L61
        L86:
            Re.j r9 = r0.f17595g
            r9.getClass()
            Re.S<java.lang.Long> r13 = Re.I.f17351b
            long r13 = r9.n(r5, r13)
            long r13 = r13 + r11
            r7.l = r13
            android.content.Context r0 = r0.f17583a     // Catch: java.lang.Exception -> La3
            Vd.a$a r0 = Vd.a.a(r0)     // Catch: java.lang.Exception -> La3
            r7.f18203j = r8     // Catch: java.lang.Exception -> La3
            java.lang.String r9 = r0.f24165a     // Catch: java.lang.Exception -> La3
            if (r9 == 0) goto La5
            r7.f18203j = r9     // Catch: java.lang.Exception -> La3
            goto La5
        La3:
            r0 = move-exception
            goto Laa
        La5:
            boolean r0 = r0.f24166b     // Catch: java.lang.Exception -> La3
            r7.f18204k = r0     // Catch: java.lang.Exception -> La3
            goto Lb7
        Laa:
            Re.m0 r9 = r7.j()
            java.lang.String r11 = "Unable to get advertising id"
            Re.o0 r9 = r9.f17997y
            r9.a(r0, r11)
            r7.f18203j = r8
        Lb7:
            android.util.Pair r0 = new android.util.Pair
            java.lang.String r8 = r7.f18203j
            boolean r9 = r7.f18204k
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r0.<init>(r8, r9)
            goto L61
        Lc5:
            java.lang.Object r0 = r8.second
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L2a2
            java.lang.Object r0 = r8.first
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Ldb
            goto L2a2
        Ldb:
            Re.R0.h(r4)
            r4.h()
            Re.R0 r0 = r4.f18141a
            android.content.Context r0 = r0.f17583a
            java.lang.String r9 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r9)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            r9 = 0
            if (r0 == 0) goto Lf5
            android.net.NetworkInfo r0 = r0.getActiveNetworkInfo()     // Catch: java.lang.SecurityException -> Lf5
            goto Lf6
        Lf5:
            r0 = r9
        Lf6:
            if (r0 == 0) goto L297
            boolean r0 = r0.isConnected()
            if (r0 == 0) goto L297
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            Re.K2 r0 = J3.C1344j.d(r1)
            boolean r12 = r0.y()
            if (r12 != 0) goto L10e
            goto L11b
        L10e:
            Re.o4 r0 = r0.e()
            int r0 = r0.n0()
            r12 = 234200(0x392d8, float:3.28184E-40)
            if (r0 < r12) goto L1dc
        L11b:
            Re.I1 r0 = r1.f17574M
            Re.R0.e(r0)
            r0.g()
            Re.R0 r0 = r0.f18141a
            Re.K2 r12 = J3.C1344j.d(r0)
            Re.U r0 = r12.f17447d
            if (r0 != 0) goto L13d
            r12.u()
            Re.m0 r0 = r12.j()
            java.lang.String r12 = "Failed to get consents; not connected to service yet."
            Re.o0 r0 = r0.f17997y
            r0.b(r12)
        L13b:
            r0 = r9
            goto L156
        L13d:
            Re.k4 r13 = r12.B(r10)
            Re.m r0 = r0.L0(r13)     // Catch: android.os.RemoteException -> L149
            r12.A()     // Catch: android.os.RemoteException -> L149
            goto L156
        L149:
            r0 = move-exception
            Re.m0 r12 = r12.j()
            java.lang.String r13 = "Failed to get consents; remote exception"
            Re.o0 r12 = r12.f17991f
            r12.a(r0, r13)
            goto L13b
        L156:
            if (r0 == 0) goto L15b
            android.os.Bundle r0 = r0.f17986a
            goto L15c
        L15b:
            r0 = r9
        L15c:
            if (r0 != 0) goto L188
            int r0 = r1.f17596g0
            int r2 = r0 + 1
            r1.f17596g0 = r2
            r2 = 10
            if (r0 >= r2) goto L169
            r10 = r3
        L169:
            Re.R0.h(r6)
            if (r10 == 0) goto L171
            java.lang.String r0 = "Retrying."
            goto L173
        L171:
            java.lang.String r0 = "Skipping."
        L173:
            java.lang.String r2 = "Failed to retrieve DMA consent from the service, "
            java.lang.String r3 = " retryCount"
            java.lang.String r0 = F9.j.c(r2, r0, r3)
            int r1 = r1.f17596g0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            Re.o0 r2 = r6.f17997y
            r2.a(r1, r0)
            goto L2ac
        L188:
            r12 = 100
            Re.y1 r13 = Re.C2007y1.b(r12, r0)
            java.lang.String r14 = "&gcs="
            r11.append(r14)
            java.lang.String r13 = r13.k()
            r11.append(r13)
            Re.y r12 = Re.C2005y.a(r12, r0)
            java.lang.String r13 = "&dma="
            r11.append(r13)
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            java.lang.Boolean r14 = r12.f18220c
            boolean r13 = java.util.Objects.equals(r14, r13)
            r13 = r13 ^ r3
            r11.append(r13)
            java.lang.String r12 = r12.f18221d
            boolean r13 = android.text.TextUtils.isEmpty(r12)
            if (r13 != 0) goto L1bf
            java.lang.String r13 = "&dma_cps="
            r11.append(r13)
            r11.append(r12)
        L1bf:
            java.lang.Boolean r0 = Re.C2005y.c(r0)
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            boolean r0 = java.util.Objects.equals(r0, r12)
            r0 = r0 ^ r3
            java.lang.String r3 = "&npa="
            r11.append(r3)
            r11.append(r0)
            Re.R0.h(r6)
            java.lang.String r0 = "Consent query parameters to Bow"
            Re.o0 r3 = r6.f17987H
            r3.a(r11, r0)
        L1dc:
            Re.o4 r3 = r1.f17602x
            Re.R0.g(r3)
            r1.o()
            java.lang.Object r0 = r8.first
            java.lang.String r0 = (java.lang.String) r0
            Re.y0 r6 = r7.f18192X
            long r6 = r6.a()
            r12 = 1
            long r6 = r6 - r12
            java.lang.String r8 = r11.toString()
            java.lang.String r11 = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version="
            p283ne.C5538m.e(r0)     // Catch: java.lang.Throwable -> L248
            p283ne.C5538m.e(r5)     // Catch: java.lang.Throwable -> L248
            int r12 = r3.n0()     // Catch: java.lang.Throwable -> L248
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L248
            r13.<init>(r2)     // Catch: java.lang.Throwable -> L248
            r13.append(r12)     // Catch: java.lang.Throwable -> L248
            java.lang.String r2 = r13.toString()     // Catch: java.lang.Throwable -> L248
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L248
            r12.<init>(r11)     // Catch: java.lang.Throwable -> L248
            r12.append(r2)     // Catch: java.lang.Throwable -> L248
            java.lang.String r2 = "&rdid="
            r12.append(r2)     // Catch: java.lang.Throwable -> L248
            r12.append(r0)     // Catch: java.lang.Throwable -> L248
            java.lang.String r0 = "&bundleid="
            r12.append(r0)     // Catch: java.lang.Throwable -> L248
            r12.append(r5)     // Catch: java.lang.Throwable -> L248
            java.lang.String r0 = "&retry="
            r12.append(r0)     // Catch: java.lang.Throwable -> L248
            r12.append(r6)     // Catch: java.lang.Throwable -> L248
            java.lang.String r0 = r12.toString()     // Catch: java.lang.Throwable -> L248
            Re.R0 r2 = r3.f18141a     // Catch: java.lang.Throwable -> L248
            Re.j r2 = r2.f17595g     // Catch: java.lang.Throwable -> L248
            java.lang.String r6 = "debug.deferred.deeplink"
            java.lang.String r2 = r2.i(r6)     // Catch: java.lang.Throwable -> L248
            boolean r2 = r5.equals(r2)     // Catch: java.lang.Throwable -> L248
            if (r2 == 0) goto L24a
            java.lang.String r2 = "&ddl_test=1"
            java.lang.String r0 = r0.concat(r2)     // Catch: java.lang.Throwable -> L248
            goto L24a
        L248:
            r0 = move-exception
            goto L269
        L24a:
            boolean r2 = r8.isEmpty()     // Catch: java.lang.Throwable -> L248
            if (r2 != 0) goto L262
            char r2 = r8.charAt(r10)     // Catch: java.lang.Throwable -> L248
            r6 = 38
            if (r2 == r6) goto L25e
            java.lang.String r2 = "&"
            java.lang.String r0 = r0.concat(r2)     // Catch: java.lang.Throwable -> L248
        L25e:
            java.lang.String r0 = r0.concat(r8)     // Catch: java.lang.Throwable -> L248
        L262:
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> L248
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L248
            r6 = r2
            goto L279
        L269:
            Re.m0 r2 = r3.j()
            java.lang.String r0 = r0.getMessage()
            Re.o0 r2 = r2.f17991f
            java.lang.String r3 = "Failed to create BOW URL for Deferred Deep Link. exception"
            r2.a(r0, r3)
            r6 = r9
        L279:
            if (r6 == 0) goto L2ac
            Re.R0.h(r4)
            G5.m r9 = new G5.m
            r9.<init>()
            r9.f5051a = r1
            r4.h()
            Re.O0 r0 = r4.k()
            Re.y2 r3 = new Re.y2
            r7 = 0
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r0.p(r3)
            goto L2ac
        L297:
            Re.R0.h(r6)
            java.lang.String r0 = "Network is not available for Deferred Deep Link request. Skipping"
            Re.o0 r1 = r6.f17994j
            r1.b(r0)
            goto L2ac
        L2a2:
            Re.R0.h(r6)
            java.lang.String r0 = "ADID unavailable to retrieve Deferred Deep Link. Skipping"
            Re.o0 r1 = r6.f17987H
            r1.b(r0)
        L2ac:
            if (r10 == 0) goto L2b5
            Re.g2 r15 = r15.f17421V
            r0 = 2000(0x7d0, double:9.88E-321)
            r15.b(r0)
        L2b5:
            return
    }
}
