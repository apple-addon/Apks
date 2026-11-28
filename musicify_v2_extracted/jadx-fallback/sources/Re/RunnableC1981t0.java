package Re;

/* JADX INFO: renamed from: Re.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1981t0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.net.URL f18116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f18117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Re.InterfaceC1976s0 f18118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f18119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.Map<java.lang.String, java.lang.String> f18120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Re.C1962p0 f18121f;

    public RunnableC1981t0(Re.C1962p0 r1, java.lang.String r2, java.net.URL r3, byte[] r4, java.util.Map<java.lang.String, java.lang.String> r5, Re.InterfaceC1976s0 r6) {
            r0 = this;
            r0.<init>()
            r0.f18121f = r1
            p283ne.C5538m.e(r2)
            p283ne.C5538m.h(r3)
            r0.f18116a = r3
            r0.f18117b = r4
            r0.f18118c = r6
            r0.f18119d = r2
            r0.f18120e = r5
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r17 = this;
            r1 = r17
            java.lang.String r2 = r1.f18119d
            java.lang.String r3 = "Error closing HTTP compressed POST connection output stream. appId"
            Re.p0 r4 = r1.f18121f
            Re.R0 r0 = r4.f18141a
            Re.O0 r0 = r0.f17601k
            Re.R0.h(r0)
            r0.u()
            r5 = 0
            r6 = 0
            java.net.URL r0 = r1.f18116a     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
            java.lang.Class<com.google.android.gms.internal.measurement.h0> r7 = com.google.android.gms.internal.measurement.C4609h0.class
            monitor-enter(r7)     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
            java.net.URLConnection r0 = r0.openConnection()     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
            boolean r7 = r0 instanceof java.net.HttpURLConnection     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
            if (r7 == 0) goto Lf5
            r7 = r0
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
            r7.setDefaultUseCaches(r6)     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
            r0 = 60000(0xea60, float:8.4078E-41)
            r7.setConnectTimeout(r0)     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
            r0 = 61000(0xee48, float:8.5479E-41)
            r7.setReadTimeout(r0)     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
            r7.setInstanceFollowRedirects(r6)     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
            r0 = 1
            r7.setDoInput(r0)     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
            java.util.Map<java.lang.String, java.lang.String> r8 = r1.f18120e     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            if (r8 == 0) goto L71
            java.util.Set r8 = r8.entrySet()     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
        L47:
            boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            if (r9 == 0) goto L71
            java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            java.lang.Object r10 = r9.getKey()     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            java.lang.Object r9 = r9.getValue()     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            r7.addRequestProperty(r10, r9)     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            goto L47
        L63:
            r0 = move-exception
            r9 = r5
        L65:
            r16 = r9
        L67:
            r13 = r6
        L68:
            r5 = r0
            goto Lfd
        L6b:
            r0 = move-exception
            r11 = r0
            r13 = r5
        L6e:
            r10 = r6
            goto L129
        L71:
            byte[] r8 = r1.f18117b
            if (r8 == 0) goto Lb4
            Re.j4 r9 = r4.h()     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            byte[] r8 = r9.T(r8)     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            Re.m0 r9 = r4.j()     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            Re.o0 r9 = r9.f17987H     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            java.lang.String r10 = "Uploading data. size"
            int r11 = r8.length     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            r9.a(r11, r10)     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            r7.setDoOutput(r0)     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            java.lang.String r0 = "Content-Encoding"
            java.lang.String r9 = "gzip"
            r7.addRequestProperty(r0, r9)     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            int r0 = r8.length     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            r7.setFixedLengthStreamingMode(r0)     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            r7.connect()     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            java.io.OutputStream r9 = r7.getOutputStream()     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            r9.write(r8)     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lad
            r9.close()     // Catch: java.lang.Throwable -> La9 java.io.IOException -> Lad
            goto Lb4
        La9:
            r0 = move-exception
            r16 = r5
            goto L67
        Lad:
            r0 = move-exception
            r11 = r0
            r13 = r5
            r10 = r6
            r5 = r9
            goto L129
        Lb4:
            int r11 = r7.getResponseCode()     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L6b
            java.util.Map r14 = r7.getHeaderFields()     // Catch: java.lang.Throwable -> Le0 java.io.IOException -> Le6
            byte[] r13 = Re.C1962p0.q(r7)     // Catch: java.lang.Throwable -> Ld5 java.io.IOException -> Ldb
            r7.disconnect()
            Re.O0 r0 = r4.k()
            Re.r0 r8 = new Re.r0
            java.lang.String r9 = r1.f18119d
            Re.s0 r10 = r1.f18118c
            r12 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14)
            r0.r(r8)
            return
        Ld5:
            r0 = move-exception
            r9 = r5
            r13 = r11
            r16 = r14
            goto L68
        Ldb:
            r0 = move-exception
            r10 = r11
            r13 = r14
        Lde:
            r11 = r0
            goto L129
        Le0:
            r0 = move-exception
            r9 = r5
            r16 = r9
            r13 = r11
            goto L68
        Le6:
            r0 = move-exception
            r13 = r5
            r10 = r11
            goto Lde
        Lea:
            r0 = move-exception
            r7 = r5
            r9 = r7
            goto L65
        Lef:
            r0 = move-exception
            r11 = r0
            r7 = r5
            r13 = r7
            goto L6e
        Lf5:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
            java.lang.String r7 = "Failed to obtain HTTP connection"
            r0.<init>(r7)     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
            throw r0     // Catch: java.lang.Throwable -> Lea java.io.IOException -> Lef
        Lfd:
            if (r9 == 0) goto L111
            r9.close()     // Catch: java.io.IOException -> L103
            goto L111
        L103:
            r0 = move-exception
            Re.m0 r6 = r4.j()
            Re.n0 r2 = Re.C1947m0.m(r2)
            Re.o0 r6 = r6.f17991f
            r6.c(r3, r2, r0)
        L111:
            if (r7 == 0) goto L116
            r7.disconnect()
        L116:
            Re.O0 r0 = r4.k()
            Re.r0 r10 = new Re.r0
            java.lang.String r11 = r1.f18119d
            Re.s0 r12 = r1.f18118c
            r14 = 0
            r15 = 0
            r10.<init>(r11, r12, r13, r14, r15, r16)
            r0.r(r10)
            throw r5
        L129:
            if (r5 == 0) goto L13d
            r5.close()     // Catch: java.io.IOException -> L12f
            goto L13d
        L12f:
            r0 = move-exception
            Re.m0 r5 = r4.j()
            Re.n0 r2 = Re.C1947m0.m(r2)
            Re.o0 r5 = r5.f17991f
            r5.c(r3, r2, r0)
        L13d:
            if (r7 == 0) goto L142
            r7.disconnect()
        L142:
            Re.O0 r0 = r4.k()
            Re.r0 r7 = new Re.r0
            java.lang.String r8 = r1.f18119d
            Re.s0 r9 = r1.f18118c
            r12 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r0.r(r7)
            return
    }
}
