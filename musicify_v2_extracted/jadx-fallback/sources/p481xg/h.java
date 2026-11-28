package p481xg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.nio.charset.Charset f83867b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bg.g f83868a;

    static {
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            p481xg.h.f83867b = r0
            return
    }

    public h(Bg.g r1) {
            r0 = this;
            r0.<init>()
            r0.f83868a = r1
            return
    }

    public static java.util.HashMap a(java.lang.String r5) throws org.json.JSONException {
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r5)
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.Iterator r1 = r0.keys()
        Le:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L29
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = r0.isNull(r2)
            r4 = 0
            if (r3 != 0) goto L25
            java.lang.String r4 = r0.optString(r2, r4)
        L25:
            r5.put(r2, r4)
            goto Le
        L29:
            return r5
    }

    public static java.util.ArrayList b(java.lang.String r3) throws org.json.JSONException {
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r3)
            java.lang.String r3 = "rolloutsState"
            org.json.JSONArray r3 = r0.getJSONArray(r3)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L11:
            int r2 = r3.length()
            if (r1 >= r2) goto L25
            java.lang.String r2 = r3.getString(r1)
            xg.b r2 = p481xg.l.a(r2)     // Catch: java.lang.Exception -> L22
            r0.add(r2)     // Catch: java.lang.Exception -> L22
        L22:
            int r1 = r1 + 1
            goto L11
        L25:
            return r0
    }

    public static java.lang.String e(java.util.List<p481xg.l> r5) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
            r2 = 0
        Lb:
            int r3 = r5.size()
            if (r2 >= r3) goto L26
            Ck.q0 r3 = p481xg.l.f83891a
            java.lang.Object r4 = r5.get(r2)
            java.lang.String r3 = r3.b(r4)
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L23
            r4.<init>(r3)     // Catch: org.json.JSONException -> L23
            r1.put(r4)     // Catch: org.json.JSONException -> L23
        L23:
            int r2 = r2 + 1
            goto Lb
        L26:
            java.lang.String r5 = "rolloutsState"
            r0.put(r5, r1)
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>(r0)
            java.lang.String r5 = r5.toString()
            return r5
    }

    public static void f(java.io.File r1) {
            boolean r0 = r1.exists()
            if (r0 == 0) goto Lf
            boolean r0 = r1.delete()
            if (r0 == 0) goto Lf
            r1.getAbsolutePath()
        Lf:
            return
    }

    public final java.util.Map<java.lang.String, java.lang.String> c(java.lang.String r3, boolean r4) {
            r2 = this;
            Bg.g r2 = r2.f83868a
            if (r4 == 0) goto Lb
            java.lang.String r4 = "internal-keys"
            java.io.File r2 = r2.c(r3, r4)
            goto L11
        Lb:
            java.lang.String r4 = "keys"
            java.io.File r2 = r2.c(r3, r4)
        L11:
            boolean r3 = r2.exists()
            if (r3 == 0) goto L48
            long r3 = r2.length()
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L22
            goto L48
        L22:
            r3 = 0
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3b
            java.lang.String r3 = p443vg.C6353h.j(r4)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L37
            java.util.HashMap r2 = a(r3)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L37
            p443vg.C6353h.b(r4)
            return r2
        L34:
            r2 = move-exception
            r3 = r4
            goto L44
        L37:
            r3 = r4
            goto L3b
        L39:
            r2 = move-exception
            goto L44
        L3b:
            f(r2)     // Catch: java.lang.Throwable -> L39
            p443vg.C6353h.b(r3)
            java.util.Map r2 = java.util.Collections.EMPTY_MAP
            return r2
        L44:
            p443vg.C6353h.b(r3)
            throw r2
        L48:
            boolean r3 = r2.exists()
            if (r3 == 0) goto L57
            boolean r3 = r2.delete()
            if (r3 == 0) goto L57
            r2.getAbsolutePath()
        L57:
            java.util.Map r2 = java.util.Collections.EMPTY_MAP
            return r2
    }

    public final java.lang.String d(java.lang.String r8) {
            r7 = this;
            Bg.g r7 = r7.f83868a
            java.lang.String r0 = "user-data"
            java.io.File r7 = r7.c(r8, r0)
            boolean r8 = r7.exists()
            r0 = 0
            java.lang.String r1 = "FirebaseCrashlytics"
            r2 = 3
            if (r8 == 0) goto L52
            long r3 = r7.length()
            r5 = 0
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 != 0) goto L1d
            goto L52
        L1d:
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            java.lang.String r3 = p443vg.C6353h.j(r8)     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L4c
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L4c
            r4.<init>(r3)     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L4c
            java.lang.String r3 = "userId"
            boolean r5 = r4.isNull(r3)     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L4c
            if (r5 != 0) goto L38
            java.lang.String r3 = r4.optString(r3, r0)     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L4c
            goto L39
        L38:
            r3 = r0
        L39:
            android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L4c
            p443vg.C6353h.b(r8)
            return r3
        L40:
            r0 = r8
            goto L4e
        L42:
            r7 = move-exception
            goto L4e
        L44:
            r8 = r0
        L45:
            f(r7)     // Catch: java.lang.Throwable -> L4c
            p443vg.C6353h.b(r8)
            return r0
        L4c:
            r7 = move-exception
            goto L40
        L4e:
            p443vg.C6353h.b(r0)
            throw r7
        L52:
            android.util.Log.isLoggable(r1, r2)
            f(r7)
            return r0
    }

    public final void g(java.lang.String r4, java.util.Map<java.lang.String, java.lang.String> r5, boolean r6) {
            r3 = this;
            Bg.g r3 = r3.f83868a
            if (r6 == 0) goto Lb
            java.lang.String r6 = "internal-keys"
            java.io.File r3 = r3.c(r4, r6)
            goto L11
        Lb:
            java.lang.String r6 = "keys"
            java.io.File r3 = r3.c(r4, r6)
        L11:
            r4 = 0
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            java.io.BufferedWriter r6 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            java.io.OutputStreamWriter r0 = new java.io.OutputStreamWriter     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            java.nio.charset.Charset r2 = p481xg.h.f83867b     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L3d
            r6.write(r5)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            r6.flush()     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L39
            p443vg.C6353h.b(r6)
            return
        L36:
            r3 = move-exception
            r4 = r6
            goto L44
        L39:
            r4 = r6
            goto L3d
        L3b:
            r3 = move-exception
            goto L44
        L3d:
            f(r3)     // Catch: java.lang.Throwable -> L3b
            p443vg.C6353h.b(r4)
            return
        L44:
            p443vg.C6353h.b(r4)
            throw r3
    }

    public final void h(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            Bg.g r3 = r3.f83868a
            java.lang.String r0 = "user-data"
            java.io.File r3 = r3.c(r4, r0)
            r4 = 0
            xg.g r0 = new xg.g     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3c
            r0.<init>()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3c
            java.lang.String r1 = "userId"
            r0.put(r1, r5)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3c
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3c
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3c
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3c
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3c
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3c
            java.nio.charset.Charset r3 = p481xg.h.f83867b     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3c
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3c
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L3c
            r0.write(r5)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            r0.flush()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            p443vg.C6353h.b(r0)
            return
        L32:
            r3 = move-exception
            r4 = r0
            goto L38
        L35:
            r4 = r0
            goto L3c
        L37:
            r3 = move-exception
        L38:
            p443vg.C6353h.b(r4)
            throw r3
        L3c:
            p443vg.C6353h.b(r4)
            return
    }
}
