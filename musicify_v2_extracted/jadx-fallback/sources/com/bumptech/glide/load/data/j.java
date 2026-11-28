package com.bumptech.glide.load.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements com.bumptech.glide.load.data.d<java.io.InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.j f52441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f52442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.net.HttpURLConnection f52443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.io.InputStream f52444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f52445e;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    static {
            return
    }

    public j(Oc.j r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f52441a = r1
            r0.f52442b = r2
            return
    }

    @Override // com.bumptech.glide.load.data.d
    public final java.lang.Class<java.io.InputStream> a() {
            r0 = this;
            java.lang.Class<java.io.InputStream> r0 = java.io.InputStream.class
            return r0
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
            r1 = this;
            java.io.InputStream r0 = r1.f52444d
            if (r0 == 0) goto L7
            r0.close()     // Catch: java.io.IOException -> L7
        L7:
            java.net.HttpURLConnection r0 = r1.f52443c
            if (r0 == 0) goto Le
            r0.disconnect()
        Le:
            r0 = 0
            r1.f52443c = r0
            return
    }

    public final java.io.InputStream c(java.net.URL r8, int r9, java.net.URL r10, java.util.Map<java.lang.String, java.lang.String> r11) throws Ic.e {
            r7 = this;
            java.lang.String r0 = "HttpUrlFetcher"
            r1 = 5
            r2 = -1
            r3 = 0
            if (r9 >= r1) goto L12f
            if (r10 == 0) goto L20
            java.net.URI r1 = r8.toURI()     // Catch: java.net.URISyntaxException -> L20
            java.net.URI r10 = r10.toURI()     // Catch: java.net.URISyntaxException -> L20
            boolean r10 = r1.equals(r10)     // Catch: java.net.URISyntaxException -> L20
            if (r10 != 0) goto L18
            goto L20
        L18:
            Ic.e r10 = new Ic.e     // Catch: java.net.URISyntaxException -> L20
            java.lang.String r1 = "In re-direct loop"
            r10.<init>(r2, r3, r1)     // Catch: java.net.URISyntaxException -> L20
            throw r10     // Catch: java.net.URISyntaxException -> L20
        L20:
            r10 = 0
            java.net.URLConnection r1 = r8.openConnection()     // Catch: java.io.IOException -> L126
            java.net.HttpURLConnection r1 = (java.net.HttpURLConnection) r1     // Catch: java.io.IOException -> L126
            java.util.Set r4 = r11.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L2f:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L4b
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r5.getValue()
            java.lang.String r5 = (java.lang.String) r5
            r1.addRequestProperty(r6, r5)
            goto L2f
        L4b:
            int r4 = r7.f52442b
            r1.setConnectTimeout(r4)
            r1.setReadTimeout(r4)
            r1.setUseCaches(r10)
            r4 = 1
            r1.setDoInput(r4)
            r1.setInstanceFollowRedirects(r10)
            r7.f52443c = r1
            r10 = 3
            r1.connect()     // Catch: java.io.IOException -> L113
            java.net.HttpURLConnection r1 = r7.f52443c     // Catch: java.io.IOException -> L113
            java.io.InputStream r1 = r1.getInputStream()     // Catch: java.io.IOException -> L113
            r7.f52444d = r1     // Catch: java.io.IOException -> L113
            boolean r1 = r7.f52445e
            if (r1 == 0) goto L70
            return r3
        L70:
            java.net.HttpURLConnection r1 = r7.f52443c
            int r1 = r1.getResponseCode()     // Catch: java.io.IOException -> L77
            goto L7b
        L77:
            android.util.Log.isLoggable(r0, r10)
            r1 = r2
        L7b:
            int r5 = r1 / 100
            r6 = 2
            if (r5 != r6) goto Lc1
            java.net.HttpURLConnection r8 = r7.f52443c
            java.lang.String r9 = r8.getContentEncoding()     // Catch: java.io.IOException -> L9d
            boolean r9 = android.text.TextUtils.isEmpty(r9)     // Catch: java.io.IOException -> L9d
            if (r9 == 0) goto L9f
            int r9 = r8.getContentLength()     // Catch: java.io.IOException -> L9d
            java.io.InputStream r11 = r8.getInputStream()     // Catch: java.io.IOException -> L9d
            long r3 = (long) r9     // Catch: java.io.IOException -> L9d
            ed.c r9 = new ed.c     // Catch: java.io.IOException -> L9d
            r9.<init>(r11, r3)     // Catch: java.io.IOException -> L9d
            r7.f52444d = r9     // Catch: java.io.IOException -> L9d
            goto Lae
        L9d:
            r7 = move-exception
            goto Lb1
        L9f:
            boolean r9 = android.util.Log.isLoggable(r0, r10)     // Catch: java.io.IOException -> L9d
            if (r9 == 0) goto La8
            r8.getContentEncoding()     // Catch: java.io.IOException -> L9d
        La8:
            java.io.InputStream r9 = r8.getInputStream()     // Catch: java.io.IOException -> L9d
            r7.f52444d = r9     // Catch: java.io.IOException -> L9d
        Lae:
            java.io.InputStream r7 = r7.f52444d
            return r7
        Lb1:
            Ic.e r9 = new Ic.e
            int r2 = r8.getResponseCode()     // Catch: java.io.IOException -> Lb8
            goto Lbb
        Lb8:
            android.util.Log.isLoggable(r0, r10)
        Lbb:
            java.lang.String r8 = "Failed to obtain InputStream"
            r9.<init>(r2, r7, r8)
            throw r9
        Lc1:
            if (r5 != r10) goto Lf4
            java.net.HttpURLConnection r10 = r7.f52443c
            java.lang.String r0 = "Location"
            java.lang.String r10 = r10.getHeaderField(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 != 0) goto Lec
            java.net.URL r0 = new java.net.URL     // Catch: java.net.MalformedURLException -> Ldf
            r0.<init>(r8, r10)     // Catch: java.net.MalformedURLException -> Ldf
            r7.b()
            int r9 = r9 + r4
            java.io.InputStream r7 = r7.c(r0, r9, r8, r11)
            return r7
        Ldf:
            r7 = move-exception
            Ic.e r8 = new Ic.e
            java.lang.String r9 = "Bad redirect url: "
            java.lang.String r9 = A.b.e(r9, r10)
            r8.<init>(r1, r7, r9)
            throw r8
        Lec:
            Ic.e r7 = new Ic.e
            java.lang.String r8 = "Received empty or null redirect url"
            r7.<init>(r1, r3, r8)
            throw r7
        Lf4:
            if (r1 != r2) goto Lfe
            Ic.e r7 = new Ic.e
            java.lang.String r8 = "Http request failed"
            r7.<init>(r1, r3, r8)
            throw r7
        Lfe:
            Ic.e r8 = new Ic.e     // Catch: java.io.IOException -> L10a
            java.net.HttpURLConnection r7 = r7.f52443c     // Catch: java.io.IOException -> L10a
            java.lang.String r7 = r7.getResponseMessage()     // Catch: java.io.IOException -> L10a
            r8.<init>(r1, r3, r7)     // Catch: java.io.IOException -> L10a
            throw r8     // Catch: java.io.IOException -> L10a
        L10a:
            r7 = move-exception
            Ic.e r8 = new Ic.e
            java.lang.String r9 = "Failed to get a response message"
            r8.<init>(r1, r7, r9)
            throw r8
        L113:
            r8 = move-exception
            Ic.e r9 = new Ic.e
            java.net.HttpURLConnection r7 = r7.f52443c
            int r2 = r7.getResponseCode()     // Catch: java.io.IOException -> L11d
            goto L120
        L11d:
            android.util.Log.isLoggable(r0, r10)
        L120:
            java.lang.String r7 = "Failed to connect or obtain data"
            r9.<init>(r2, r8, r7)
            throw r9
        L126:
            r7 = move-exception
            Ic.e r8 = new Ic.e
            java.lang.String r9 = "URL.openConnection threw"
            r8.<init>(r10, r7, r9)
            throw r8
        L12f:
            Ic.e r7 = new Ic.e
            java.lang.String r8 = "Too many (> 5) redirects!"
            r7.<init>(r2, r3, r8)
            throw r7
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
            r1 = this;
            r0 = 1
            r1.f52445e = r0
            return
    }

    @Override // com.bumptech.glide.load.data.d
    public final Ic.a d() {
            r0 = this;
            Ic.a r0 = Ic.a.REMOTE
            return r0
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(com.bumptech.glide.g r6, com.bumptech.glide.load.data.d.a<? super java.io.InputStream> r7) {
            r5 = this;
            Oc.j r6 = r5.f52441a
            java.lang.String r0 = "HttpUrlFetcher"
            int r1 = p103ed.h.f57232a
            android.os.SystemClock.elapsedRealtimeNanos()
            r1 = 2
            java.net.URL r2 = r6.f14955f     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            if (r2 != 0) goto L19
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            java.lang.String r3 = r6.d()     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            r6.f14955f = r2     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
        L19:
            java.net.URL r2 = r6.f14955f     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            Oc.m r6 = r6.f14951b     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            java.util.Map r6 = r6.b()     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            r3 = 0
            r4 = 0
            java.io.InputStream r5 = r5.c(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            r7.f(r5)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L36
            boolean r5 = android.util.Log.isLoggable(r0, r1)
            if (r5 == 0) goto L47
            android.os.SystemClock.elapsedRealtimeNanos()
            return
        L34:
            r5 = move-exception
            goto L48
        L36:
            r5 = move-exception
            r6 = 3
            android.util.Log.isLoggable(r0, r6)     // Catch: java.lang.Throwable -> L34
            r7.c(r5)     // Catch: java.lang.Throwable -> L34
            boolean r5 = android.util.Log.isLoggable(r0, r1)
            if (r5 == 0) goto L47
            android.os.SystemClock.elapsedRealtimeNanos()
        L47:
            return
        L48:
            boolean r6 = android.util.Log.isLoggable(r0, r1)
            if (r6 == 0) goto L51
            android.os.SystemClock.elapsedRealtimeNanos()
        L51:
            throw r5
    }
}
