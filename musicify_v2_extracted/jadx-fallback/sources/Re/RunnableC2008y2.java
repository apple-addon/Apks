package Re;

/* JADX INFO: renamed from: Re.y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC2008y2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.net.URL f18231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f18232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Re.InterfaceC1988u2 f18233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f18234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashMap f18235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Re.C1998w2 f18236f;

    public RunnableC2008y2(Re.C1998w2 r1, java.lang.String r2, java.net.URL r3, byte[] r4, java.util.HashMap r5, Re.InterfaceC1988u2 r6) {
            r0 = this;
            r0.<init>()
            r0.f18236f = r1
            p283ne.C5538m.e(r2)
            r0.f18231a = r3
            r0.f18232b = r4
            r0.f18233c = r6
            r0.f18234d = r2
            r0.f18235e = r5
            return
    }

    public final void a(int r3, java.io.IOException r4, byte[] r5, java.util.Map r6) {
            r2 = this;
            Re.w2 r0 = r2.f18236f
            Re.O0 r0 = r0.k()
            Re.x2 r1 = new Re.x2
            r1.<init>()
            r1.f18208a = r2
            r1.f18209b = r3
            r1.f18210c = r4
            r1.f18211d = r5
            r1.f18212e = r6
            r0.r(r1)
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r11 = this;
            java.lang.String r0 = r11.f18234d
            java.lang.String r1 = "Error closing HTTP compressed POST connection output stream. appId"
            Re.w2 r2 = r11.f18236f
            Re.R0 r3 = r2.f18141a
            Re.O0 r3 = r3.f17601k
            Re.R0.h(r3)
            r3.u()
            r3 = 0
            r4 = 0
            java.net.URL r5 = r11.f18231a     // Catch: java.lang.Throwable -> Le8 java.io.IOException -> Led
            java.lang.Class<com.google.android.gms.internal.measurement.h0> r6 = com.google.android.gms.internal.measurement.C4609h0.class
            monitor-enter(r6)     // Catch: java.lang.Throwable -> Lfe java.io.IOException -> L100
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lfe java.io.IOException -> L100
            java.net.URLConnection r5 = r5.openConnection()     // Catch: java.lang.Throwable -> Le8 java.io.IOException -> Led
            boolean r6 = r5 instanceof java.net.HttpURLConnection     // Catch: java.lang.Throwable -> Le8 java.io.IOException -> Led
            if (r6 == 0) goto Lf2
            java.net.HttpURLConnection r5 = (java.net.HttpURLConnection) r5     // Catch: java.lang.Throwable -> Le8 java.io.IOException -> Led
            r5.setDefaultUseCaches(r4)     // Catch: java.lang.Throwable -> Le8 java.io.IOException -> Led
            r6 = 60000(0xea60, float:8.4078E-41)
            r5.setConnectTimeout(r6)     // Catch: java.lang.Throwable -> Le8 java.io.IOException -> Led
            r6 = 61000(0xee48, float:8.5479E-41)
            r5.setReadTimeout(r6)     // Catch: java.lang.Throwable -> Le8 java.io.IOException -> Led
            r5.setInstanceFollowRedirects(r4)     // Catch: java.lang.Throwable -> Le8 java.io.IOException -> Led
            r6 = 1
            r5.setDoInput(r6)     // Catch: java.lang.Throwable -> Le8 java.io.IOException -> Led
            java.util.HashMap r7 = r11.f18235e     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            if (r7 == 0) goto L6a
            java.util.Set r7 = r7.entrySet()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
        L44:
            boolean r8 = r7.hasNext()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            if (r8 == 0) goto L6a
            java.lang.Object r8 = r7.next()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.lang.Object r9 = r8.getKey()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.lang.Object r8 = r8.getValue()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            r5.addRequestProperty(r9, r8)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            goto L44
        L60:
            r6 = move-exception
            r7 = r3
        L62:
            r8 = r7
            goto L102
        L65:
            r6 = move-exception
            r7 = r3
        L67:
            r8 = r7
            goto L11f
        L6a:
            byte[] r7 = r11.f18232b     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            if (r7 == 0) goto Lcb
            java.io.ByteArrayOutputStream r8 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L60 java.io.IOException -> Lbe
            r8.<init>()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> Lbe
            java.util.zip.GZIPOutputStream r9 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L60 java.io.IOException -> Lbe
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> Lbe
            r9.write(r7)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> Lbe
            r9.close()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> Lbe
            r8.close()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> Lbe
            byte[] r7 = r8.toByteArray()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> Lbe
            Re.m0 r8 = r2.j()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            Re.o0 r8 = r8.f17987H     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.lang.String r9 = "Uploading data. size"
            int r10 = r7.length     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            r8.a(r10, r9)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            r5.setDoOutput(r6)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.lang.String r6 = "Content-Encoding"
            java.lang.String r8 = "gzip"
            r5.addRequestProperty(r6, r8)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            int r6 = r7.length     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            r5.setFixedLengthStreamingMode(r6)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            r5.connect()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.io.OutputStream r6 = r5.getOutputStream()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            r6.write(r7)     // Catch: java.lang.Throwable -> Lb1 java.io.IOException -> Lb7
            r6.close()     // Catch: java.lang.Throwable -> Lb1 java.io.IOException -> Lb7
            goto Lcb
        Lb1:
            r7 = move-exception
            r8 = r7
            r7 = r6
            r6 = r8
            r8 = r3
            goto L102
        Lb7:
            r7 = move-exception
            r8 = r7
            r7 = r6
            r6 = r8
            r8 = r3
            goto L11f
        Lbe:
            r6 = move-exception
            Re.m0 r7 = r2.j()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            Re.o0 r7 = r7.f17991f     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.lang.String r8 = "Failed to gzip post request content"
            r7.a(r6, r8)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            throw r6     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
        Lcb:
            int r4 = r5.getResponseCode()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.util.Map r6 = r5.getHeaderFields()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            byte[] r0 = Re.C1998w2.m(r5)     // Catch: java.lang.Throwable -> Lde java.io.IOException -> Le3
            r5.disconnect()
            r11.a(r4, r3, r0, r6)
            return
        Lde:
            r7 = move-exception
            r8 = r6
            r6 = r7
            r7 = r3
            goto L102
        Le3:
            r7 = move-exception
            r8 = r6
            r6 = r7
            r7 = r3
            goto L11f
        Le8:
            r6 = move-exception
        Le9:
            r5 = r3
            r7 = r5
            goto L62
        Led:
            r6 = move-exception
        Lee:
            r5 = r3
            r7 = r5
            goto L67
        Lf2:
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> Le8 java.io.IOException -> Led
            java.lang.String r6 = "Failed to obtain HTTP connection"
            r5.<init>(r6)     // Catch: java.lang.Throwable -> Le8 java.io.IOException -> Led
            throw r5     // Catch: java.lang.Throwable -> Le8 java.io.IOException -> Led
        Lfa:
            r6 = r5
            goto Le9
        Lfc:
            r6 = r5
            goto Lee
        Lfe:
            r5 = move-exception
            goto Lfa
        L100:
            r5 = move-exception
            goto Lfc
        L102:
            if (r7 == 0) goto L116
            r7.close()     // Catch: java.io.IOException -> L108
            goto L116
        L108:
            r7 = move-exception
            Re.m0 r2 = r2.j()
            Re.n0 r0 = Re.C1947m0.m(r0)
            Re.o0 r2 = r2.f17991f
            r2.c(r1, r0, r7)
        L116:
            if (r5 == 0) goto L11b
            r5.disconnect()
        L11b:
            r11.a(r4, r3, r3, r8)
            throw r6
        L11f:
            if (r7 == 0) goto L133
            r7.close()     // Catch: java.io.IOException -> L125
            goto L133
        L125:
            r7 = move-exception
            Re.m0 r2 = r2.j()
            Re.n0 r0 = Re.C1947m0.m(r0)
            Re.o0 r2 = r2.f17991f
            r2.c(r1, r0, r7)
        L133:
            if (r5 == 0) goto L138
            r5.disconnect()
        L138:
            r11.a(r4, r6, r3, r8)
            return
    }
}
