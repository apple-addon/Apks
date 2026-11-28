package Ag;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap f488c;

    public a(java.lang.String r1, java.util.HashMap r2) {
            r0 = this;
            r0.<init>()
            r0.f486a = r1
            r0.f487b = r2
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f488c = r1
            return
    }

    public static java.lang.String a(java.lang.String r6, java.util.HashMap r7) throws java.io.UnsupportedEncodingException {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
            java.lang.Object r1 = r7.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            r0.append(r2)
            java.lang.String r2 = "="
            r0.append(r2)
            java.lang.Object r3 = r1.getValue()
            java.lang.String r4 = ""
            java.lang.String r5 = "UTF-8"
            if (r3 == 0) goto L36
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = java.net.URLEncoder.encode(r1, r5)
            goto L37
        L36:
            r1 = r4
        L37:
            r0.append(r1)
        L3a:
            boolean r1 = r7.hasNext()
            java.lang.String r3 = "&"
            if (r1 == 0) goto L6d
            java.lang.Object r1 = r7.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            r0.append(r3)
            java.lang.Object r3 = r1.getKey()
            java.lang.String r3 = (java.lang.String) r3
            r0.append(r3)
            r0.append(r2)
            java.lang.Object r3 = r1.getValue()
            if (r3 == 0) goto L68
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = java.net.URLEncoder.encode(r1, r5)
            goto L69
        L68:
            r1 = r4
        L69:
            r0.append(r1)
            goto L3a
        L6d:
            java.lang.String r7 = r0.toString()
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L78
            return r6
        L78:
            java.lang.String r0 = "?"
            boolean r1 = r6.contains(r0)
            if (r1 == 0) goto L8f
            boolean r0 = r6.endsWith(r3)
            if (r0 != 0) goto L8a
            java.lang.String r7 = r3.concat(r7)
        L8a:
            java.lang.String r6 = A.c.d(r6, r7)
            return r6
        L8f:
            java.lang.String r6 = J3.C1334e.a(r6, r0, r7)
            return r6
    }

    public final Ag.b b() throws java.io.IOException {
            r7 = this;
            wg.i$a r2 = p462wg.i.f82337d
            r2.getClass()
            wg.e r0 = new wg.e
            java.lang.Class<wg.i$a> r3 = wg.i.a.class
            java.lang.String r4 = "isBlockingThread"
            r1 = 0
            java.lang.String r5 = "isBlockingThread()Z"
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            wg.f r1 = p462wg.f.f82335a
            wg.i.a.a(r0, r1)
            r1 = 0
            java.lang.String r0 = r7.f486a     // Catch: java.lang.Throwable -> Lb1
            java.util.HashMap r2 = r7.f487b     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r0 = a(r0, r2)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r2 = "FirebaseCrashlytics"
            r3 = 2
            android.util.Log.isLoggable(r2, r3)     // Catch: java.lang.Throwable -> Lb1
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> Lb1
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Lb1
            java.net.URLConnection r0 = r2.openConnection()     // Catch: java.lang.Throwable -> Lb1
            r2 = r0
            javax.net.ssl.HttpsURLConnection r2 = (javax.net.ssl.HttpsURLConnection) r2     // Catch: java.lang.Throwable -> Lb1
            r0 = 10000(0x2710, float:1.4013E-41)
            r2.setReadTimeout(r0)     // Catch: java.lang.Throwable -> L65
            r2.setConnectTimeout(r0)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = "GET"
            r2.setRequestMethod(r0)     // Catch: java.lang.Throwable -> L65
            java.util.HashMap r7 = r7.f488c     // Catch: java.lang.Throwable -> L65
            java.util.Set r7 = r7.entrySet()     // Catch: java.lang.Throwable -> L65
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L65
        L49:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L68
            java.lang.Object r0 = r7.next()     // Catch: java.lang.Throwable -> L65
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L65
            java.lang.Object r3 = r0.getKey()     // Catch: java.lang.Throwable -> L65
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L65
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L65
            r2.addRequestProperty(r3, r0)     // Catch: java.lang.Throwable -> L65
            goto L49
        L65:
            r0 = move-exception
            r7 = r0
            goto Lb4
        L68:
            r2.connect()     // Catch: java.lang.Throwable -> L65
            int r7 = r2.getResponseCode()     // Catch: java.lang.Throwable -> L65
            java.io.InputStream r3 = r2.getInputStream()     // Catch: java.lang.Throwable -> L65
            if (r3 == 0) goto L9f
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L9b
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L9b
            java.lang.String r4 = "UTF-8"
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L9b
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L9b
            r1 = 8192(0x2000, float:1.148E-41)
            char[] r1 = new char[r1]     // Catch: java.lang.Throwable -> L9b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9b
            r4.<init>()     // Catch: java.lang.Throwable -> L9b
        L8a:
            int r5 = r0.read(r1)     // Catch: java.lang.Throwable -> L9b
            r6 = -1
            if (r5 == r6) goto L96
            r6 = 0
            r4.append(r1, r6, r5)     // Catch: java.lang.Throwable -> L9b
            goto L8a
        L96:
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L9b
            goto L9f
        L9b:
            r0 = move-exception
            r7 = r0
            r1 = r3
            goto Lb4
        L9f:
            if (r3 == 0) goto La4
            r3.close()
        La4:
            r2.disconnect()
            Ag.b r0 = new Ag.b
            r0.<init>()
            r0.f489a = r7
            r0.f490b = r1
            return r0
        Lb1:
            r0 = move-exception
            r7 = r0
            r2 = r1
        Lb4:
            if (r1 == 0) goto Lb9
            r1.close()
        Lb9:
            if (r2 == 0) goto Lbe
            r2.disconnect()
        Lbe:
            throw r7
    }

    public final void c(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            java.util.HashMap r0 = r0.f488c
            r0.put(r1, r2)
            return
    }
}
