package J6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9186d;

    public /* synthetic */ g(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f9183a = r4
            r0.f9184b = r1
            r0.f9185c = r2
            r0.f9186d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            int r0 = r5.f9183a
            switch(r0) {
                case 0: goto Ldc;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f9184b
            android.net.Network r0 = (android.net.Network) r0
            java.lang.Object r1 = r5.f9185c
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r5 = r5.f9186d
            com.apple.android.music.utils.y r5 = (com.apple.android.music.utils.C4184y) r5
            r2 = 0
            java.net.URL r3 = new java.net.URL     // Catch: java.lang.Throwable -> Lc0 java.lang.Exception -> Lc2
            r3.<init>(r1)     // Catch: java.lang.Throwable -> Lc0 java.lang.Exception -> Lc2
            java.net.URLConnection r0 = r0.openConnection(r3)     // Catch: java.lang.Throwable -> Lc0 java.lang.Exception -> Lc2
            java.lang.String r1 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            kotlin.jvm.internal.l.e(r0, r1)     // Catch: java.lang.Throwable -> Lc0 java.lang.Exception -> Lc2
            java.net.HttpURLConnection r0 = (java.net.HttpURLConnection) r0     // Catch: java.lang.Throwable -> Lc0 java.lang.Exception -> Lc2
            r1 = 1
            r0.setDoOutput(r1)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r1 = 4000(0xfa0, float:5.605E-42)
            r0.setConnectTimeout(r1)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r0.setReadTimeout(r1)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            java.lang.String r1 = "POST"
            r0.setRequestMethod(r1)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            java.lang.String r1 = "SOAPAction"
            java.lang.String r3 = "ValidateMobile"
            r0.setRequestProperty(r1, r3)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            java.lang.String r1 = "Content-Type"
            java.lang.String r3 = "text/xml; charset=utf-8"
            r0.setRequestProperty(r1, r3)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            java.lang.String r1 = r5.f51478q     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            java.io.BufferedOutputStream r1 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            java.io.OutputStream r3 = r0.getOutputStream()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            java.lang.String r3 = r5.f51478q     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            java.nio.charset.Charset r4 = Gj.C1150b.f5517b     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            byte[] r3 = r3.getBytes(r4)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            java.lang.String r4 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r3, r4)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r1.write(r3)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r1.flush()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            int r1 = r0.getResponseCode()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r5.f51477p = r1     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r3 = 200(0xc8, float:2.8E-43)
            if (r3 > r1) goto L85
            r3 = 299(0x12b, float:4.19E-43)
            if (r1 > r3) goto L85
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            java.io.InputStream r3 = r0.getInputStream()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            goto L99
        L7f:
            r5 = move-exception
            r2 = r0
            goto Ld6
        L82:
            r1 = move-exception
            r2 = r0
            goto Lc3
        L85:
            java.io.InputStream r1 = r0.getErrorStream()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            if (r1 == 0) goto L99
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            java.io.InputStream r3 = r0.getErrorStream()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
        L99:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r1.<init>()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            if (r2 == 0) goto Laa
        La0:
            java.lang.String r3 = r2.readLine()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            if (r3 == 0) goto Laa
            r1.append(r3)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            goto La0
        Laa:
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r5.f51478q = r1     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            android.os.Handler r1 = r5.f51468f     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            com.apple.android.music.utils.E r2 = new com.apple.android.music.utils.E     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r3 = 500(0x1f4, double:2.47E-321)
            r1.postDelayed(r2, r3)     // Catch: java.lang.Throwable -> L7f java.lang.Exception -> L82
            r0.disconnect()
            goto Ld5
        Lc0:
            r5 = move-exception
            goto Ld6
        Lc2:
            r1 = move-exception
        Lc3:
            r1.getMessage()     // Catch: java.lang.Throwable -> Lc0
            r5.getClass()     // Catch: java.lang.Throwable -> Lc0
            r0 = 900(0x384, float:1.261E-42)
            r5.f51477p = r0     // Catch: java.lang.Throwable -> Lc0
            r5.c()     // Catch: java.lang.Throwable -> Lc0
            if (r2 == 0) goto Ld5
            r2.disconnect()
        Ld5:
            return
        Ld6:
            if (r2 == 0) goto Ldb
            r2.disconnect()
        Ldb:
            throw r5
        Ldc:
            java.lang.Object r0 = r5.f9184b
            J6.q r0 = (J6.q) r0
            java.lang.Object r1 = r5.f9185c
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r5 = r5.f9186d
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r0.a(r1, r5)
            return
    }
}
