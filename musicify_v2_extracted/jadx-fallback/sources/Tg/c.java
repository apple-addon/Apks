package Tg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.regex.Pattern f21527d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.nio.charset.Charset f21528e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f21529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Pg.b<Ng.g> f21530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Tg.e f21531c;

    static {
            java.lang.String r0 = "[0-9]+s"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            Tg.c.f21527d = r0
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            Tg.c.f21528e = r0
            return
    }

    public c(android.content.Context r1, Pg.b<Ng.g> r2) {
            r0 = this;
            r0.<init>()
            r0.f21529a = r1
            r0.f21530b = r2
            Tg.e r1 = new Tg.e
            r1.<init>()
            r0.f21531c = r1
            return
    }

    public static java.net.URL a(java.lang.String r3) throws Qg.h {
            java.lang.String r0 = "https://firebaseinstallations.googleapis.com/v1/"
            java.net.URL r1 = new java.net.URL     // Catch: java.net.MalformedURLException -> L14
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.net.MalformedURLException -> L14
            r2.<init>(r0)     // Catch: java.net.MalformedURLException -> L14
            r2.append(r3)     // Catch: java.net.MalformedURLException -> L14
            java.lang.String r3 = r2.toString()     // Catch: java.net.MalformedURLException -> L14
            r1.<init>(r3)     // Catch: java.net.MalformedURLException -> L14
            return r1
        L14:
            r3 = move-exception
            Qg.h r0 = new Qg.h
            java.lang.String r3 = r3.getMessage()
            r0.<init>(r3)
            throw r0
    }

    public static void b(java.net.HttpURLConnection r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            java.io.InputStream r5 = r3.getErrorStream()
            r6 = 0
            if (r5 != 0) goto L8
            goto L48
        L8:
            java.io.BufferedReader r0 = new java.io.BufferedReader
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            java.nio.charset.Charset r2 = Tg.c.f21528e
            r1.<init>(r5, r2)
            r0.<init>(r1)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L40
            r5.<init>()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L40
        L19:
            java.lang.String r1 = r0.readLine()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L40
            if (r1 == 0) goto L2a
            r5.append(r1)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L40
            r1 = 10
            r5.append(r1)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L40
            goto L19
        L28:
            r3 = move-exception
            goto L44
        L2a:
            java.lang.String r1 = "Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]"
            int r2 = r3.getResponseCode()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L40
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L40
            java.lang.String r3 = r3.getResponseMessage()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L40
            java.lang.Object[] r3 = new java.lang.Object[]{r2, r3, r5}     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L40
            java.lang.String r6 = java.lang.String.format(r1, r3)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L40
        L40:
            r0.close()     // Catch: java.io.IOException -> L48
            goto L48
        L44:
            r0.close()     // Catch: java.io.IOException -> L47
        L47:
            throw r3
        L48:
            boolean r3 = android.text.TextUtils.isEmpty(r6)
            if (r3 != 0) goto L5f
            boolean r3 = android.text.TextUtils.isEmpty(r4)
            if (r3 == 0) goto L55
            goto L5f
        L55:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = ", "
            r3.<init>(r5)
            r3.append(r4)
        L5f:
            return
    }

    public static long d(java.lang.String r2) {
            java.util.regex.Pattern r0 = Tg.c.f21527d
            java.util.regex.Matcher r0 = r0.matcher(r2)
            boolean r0 = r0.matches()
            java.lang.String r1 = "Invalid Expiration Timestamp."
            p283ne.C5538m.a(r1, r0)
            if (r2 == 0) goto L28
            int r0 = r2.length()
            if (r0 != 0) goto L18
            goto L28
        L18:
            int r0 = r2.length()
            int r0 = r0 + (-1)
            r1 = 0
            java.lang.String r2 = r2.substring(r1, r0)
            long r0 = java.lang.Long.parseLong(r2)
            return r0
        L28:
            r0 = 0
            return r0
    }

    public static Tg.a e(java.net.HttpURLConnection r9) throws java.lang.AssertionError, java.io.IOException {
            java.io.InputStream r9 = r9.getInputStream()
            android.util.JsonReader r0 = new android.util.JsonReader
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            java.nio.charset.Charset r2 = Tg.c.f21528e
            r1.<init>(r9, r2)
            r0.<init>(r1)
            Tg.b$a r1 = Tg.f.a()
            r0.beginObject()
            r2 = 0
            r4 = r2
            r5 = r4
            r6 = r5
            r7 = r6
        L1c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L9c
            java.lang.String r2 = r0.nextName()
            java.lang.String r3 = "name"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L34
            java.lang.String r2 = r0.nextString()
            r4 = r2
            goto L1c
        L34:
            java.lang.String r3 = "fid"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L42
            java.lang.String r2 = r0.nextString()
            r5 = r2
            goto L1c
        L42:
            java.lang.String r3 = "refreshToken"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L50
            java.lang.String r2 = r0.nextString()
            r6 = r2
            goto L1c
        L50:
            java.lang.String r3 = "authToken"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L98
            r0.beginObject()
        L5b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L8f
            java.lang.String r2 = r0.nextName()
            java.lang.String r3 = "token"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L74
            java.lang.String r2 = r0.nextString()
            r1.f21524a = r2
            goto L5b
        L74:
            java.lang.String r3 = "expiresIn"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L8b
            java.lang.String r2 = r0.nextString()
            long r2 = d(r2)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r1.f21525b = r2
            goto L5b
        L8b:
            r0.skipValue()
            goto L5b
        L8f:
            Tg.b r2 = r1.a()
            r0.endObject()
            r7 = r2
            goto L1c
        L98:
            r0.skipValue()
            goto L1c
        L9c:
            r0.endObject()
            r0.close()
            r9.close()
            Tg.d$a r8 = Tg.d.a.OK
            Tg.a r3 = new Tg.a
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
    }

    public static Tg.b f(java.net.HttpURLConnection r4) throws java.lang.AssertionError, java.io.IOException {
            java.io.InputStream r4 = r4.getInputStream()
            android.util.JsonReader r0 = new android.util.JsonReader
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            java.nio.charset.Charset r2 = Tg.c.f21528e
            r1.<init>(r4, r2)
            r0.<init>(r1)
            Tg.b$a r1 = Tg.f.a()
            r0.beginObject()
        L17:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L4b
            java.lang.String r2 = r0.nextName()
            java.lang.String r3 = "token"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L30
            java.lang.String r2 = r0.nextString()
            r1.f21524a = r2
            goto L17
        L30:
            java.lang.String r3 = "expiresIn"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L47
            java.lang.String r2 = r0.nextString()
            long r2 = d(r2)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r1.f21525b = r2
            goto L17
        L47:
            r0.skipValue()
            goto L17
        L4b:
            r0.endObject()
            r0.close()
            r4.close()
            Tg.f$b r4 = Tg.f.b.OK
            r1.f21526c = r4
            Tg.b r4 = r1.a()
            return r4
    }

    public static void g(java.net.HttpURLConnection r2, java.lang.String r3, java.lang.String r4) throws java.io.IOException {
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L2b
            r0.<init>()     // Catch: org.json.JSONException -> L2b
            java.lang.String r1 = "fid"
            r0.put(r1, r3)     // Catch: org.json.JSONException -> L2b
            java.lang.String r3 = "appId"
            r0.put(r3, r4)     // Catch: org.json.JSONException -> L2b
            java.lang.String r3 = "authVersion"
            java.lang.String r4 = "FIS_v2"
            r0.put(r3, r4)     // Catch: org.json.JSONException -> L2b
            java.lang.String r3 = "sdkVersion"
            java.lang.String r4 = "a:18.0.0"
            r0.put(r3, r4)     // Catch: org.json.JSONException -> L2b
            java.lang.String r3 = r0.toString()
            java.lang.String r4 = "UTF-8"
            byte[] r3 = r3.getBytes(r4)
            i(r2, r3)
            return
        L2b:
            r2 = move-exception
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>(r2)
            throw r3
    }

    public static void h(java.net.HttpURLConnection r3) throws java.io.IOException {
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L24
            r0.<init>()     // Catch: org.json.JSONException -> L24
            java.lang.String r1 = "sdkVersion"
            java.lang.String r2 = "a:18.0.0"
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L24
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L24
            r1.<init>()     // Catch: org.json.JSONException -> L24
            java.lang.String r2 = "installation"
            r1.put(r2, r0)     // Catch: org.json.JSONException -> L24
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "UTF-8"
            byte[] r0 = r0.getBytes(r1)
            i(r3, r0)
            return
        L24:
            r3 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r3)
            throw r0
    }

    public static void i(java.net.HttpURLConnection r1, byte[] r2) throws java.io.IOException {
            java.io.OutputStream r1 = r1.getOutputStream()
            if (r1 == 0) goto L1d
            java.util.zip.GZIPOutputStream r0 = new java.util.zip.GZIPOutputStream
            r0.<init>(r1)
            r0.write(r2)     // Catch: java.lang.Throwable -> L15
            r0.close()     // Catch: java.io.IOException -> L14
            r1.close()     // Catch: java.io.IOException -> L14
        L14:
            return
        L15:
            r2 = move-exception
            r0.close()     // Catch: java.io.IOException -> L1c
            r1.close()     // Catch: java.io.IOException -> L1c
        L1c:
            throw r2
        L1d:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "Cannot send request to FIS servers. No OutputStream available."
            r1.<init>(r2)
            throw r1
    }

    public final java.net.HttpURLConnection c(java.net.URL r8, java.lang.String r9) throws Qg.h {
            r7 = this;
            java.net.URLConnection r8 = r8.openConnection()     // Catch: java.io.IOException -> Lcc
            java.net.HttpURLConnection r8 = (java.net.HttpURLConnection) r8     // Catch: java.io.IOException -> Lcc
            r0 = 10000(0x2710, float:1.4013E-41)
            r8.setConnectTimeout(r0)
            r1 = 0
            r8.setUseCaches(r1)
            r8.setReadTimeout(r0)
            java.lang.String r0 = "Content-Type"
            java.lang.String r2 = "application/json"
            r8.addRequestProperty(r0, r2)
            java.lang.String r0 = "Accept"
            r8.addRequestProperty(r0, r2)
            java.lang.String r0 = "Content-Encoding"
            java.lang.String r2 = "gzip"
            r8.addRequestProperty(r0, r2)
            java.lang.String r0 = "Cache-Control"
            java.lang.String r2 = "no-cache"
            r8.addRequestProperty(r0, r2)
            android.content.Context r0 = r7.f21529a
            java.lang.String r2 = r0.getPackageName()
            java.lang.String r3 = "X-Android-Package"
            r8.addRequestProperty(r3, r2)
            Pg.b<Ng.g> r7 = r7.f21530b
            java.lang.Object r7 = r7.get()
            Ng.g r7 = (Ng.g) r7
            if (r7 == 0) goto L58
            java.lang.String r2 = "x-firebase-client"
            Ve.F r7 = r7.a()     // Catch: java.lang.InterruptedException -> L51 java.util.concurrent.ExecutionException -> L58
            java.lang.Object r7 = Ve.n.a(r7)     // Catch: java.lang.InterruptedException -> L51 java.util.concurrent.ExecutionException -> L58
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.InterruptedException -> L51 java.util.concurrent.ExecutionException -> L58
            r8.addRequestProperty(r2, r7)     // Catch: java.lang.InterruptedException -> L51 java.util.concurrent.ExecutionException -> L58
            goto L58
        L51:
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            r7.interrupt()
        L58:
            r7 = 0
            java.lang.String r2 = r0.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            ue.b r3 = p423ue.c.a(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            r4 = 64
            android.content.pm.PackageInfo r2 = r3.b(r4, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            android.content.pm.Signature[] r3 = r2.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            if (r3 == 0) goto L8f
            int r3 = r3.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            r4 = 1
            if (r3 != r4) goto L8f
            java.lang.String r3 = "SHA1"
            r4 = r1
        L72:
            r5 = 2
            if (r4 >= r5) goto L7e
            java.security.MessageDigest r5 = java.security.MessageDigest.getInstance(r3)     // Catch: java.security.NoSuchAlgorithmException -> L7b android.content.pm.PackageManager.NameNotFoundException -> Lbe
            if (r5 != 0) goto L7f
        L7b:
            int r4 = r4 + 1
            goto L72
        L7e:
            r5 = r7
        L7f:
            if (r5 != 0) goto L82
            goto L8f
        L82:
            android.content.pm.Signature[] r2 = r2.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            r2 = r2[r1]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            byte[] r2 = r2.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            byte[] r2 = r5.digest(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            goto L90
        L8f:
            r2 = r7
        L90:
            if (r2 != 0) goto L96
            r0.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            goto Lc1
        L96:
            int r3 = r2.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            int r4 = r3 + r3
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            r5.<init>(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
        L9e:
            if (r1 >= r3) goto Lb9
            char[] r4 = p384se.c.f75680a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            r6 = r2[r1]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            r6 = r6 & 240(0xf0, float:3.36E-43)
            int r6 = r6 >>> 4
            char r6 = r4[r6]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            r5.append(r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            r6 = r2[r1]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            r6 = r6 & 15
            char r4 = r4[r6]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            r5.append(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            int r1 = r1 + 1
            goto L9e
        Lb9:
            java.lang.String r7 = r5.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lbe
            goto Lc1
        Lbe:
            r0.getPackageName()
        Lc1:
            java.lang.String r0 = "X-Android-Cert"
            r8.addRequestProperty(r0, r7)
            java.lang.String r7 = "x-goog-api-key"
            r8.addRequestProperty(r7, r9)
            return r8
        Lcc:
            Qg.h r7 = new Qg.h
            java.lang.String r8 = "Firebase Installations Service is unavailable. Please try again later."
            r7.<init>(r8)
            throw r7
    }
}
