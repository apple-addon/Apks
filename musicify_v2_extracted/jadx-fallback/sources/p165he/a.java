package p165he;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p146ge.C4993b f59224a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String[] f59225b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f59226c = null;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "MetadataUtils"
            r0.<init>(r2, r1)
            p165he.a.f59224a = r0
            java.lang.String r0 = "+hhmm"
            java.lang.String r1 = "+hh:mm"
            java.lang.String r2 = "Z"
            java.lang.String r3 = "+hh"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            p165he.a.f59225b = r0
            r1 = 0
            r0 = r0[r1]
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "yyyyMMdd'T'HHmmss"
            java.lang.String r0 = r1.concat(r0)
            p165he.a.f59226c = r0
            return
    }

    public static void a(java.util.ArrayList r3, org.json.JSONArray r4) {
            r3.clear()     // Catch: org.json.JSONException -> L19
            r0 = 0
        L4:
            int r1 = r4.length()     // Catch: org.json.JSONException -> L19
            if (r0 >= r1) goto L19
            org.json.JSONObject r1 = r4.getJSONObject(r0)     // Catch: org.json.JSONException -> L19
            me.a r2 = new me.a     // Catch: java.lang.IllegalArgumentException -> L16 org.json.JSONException -> L19
            r2.<init>(r1)     // Catch: java.lang.IllegalArgumentException -> L16 org.json.JSONException -> L19
            r3.add(r2)     // Catch: java.lang.IllegalArgumentException -> L16 org.json.JSONException -> L19
        L16:
            int r0 = r0 + 1
            goto L4
        L19:
            return
    }

    public static org.json.JSONArray b(java.util.ArrayList r5) {
            r5.getClass()
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        Lc:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r5.next()
            me.a r1 = (p265me.a) r1
            r1.getClass()
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r3 = "url"
            android.net.Uri r4 = r1.f65467b     // Catch: org.json.JSONException -> L39
            java.lang.String r4 = r4.toString()     // Catch: org.json.JSONException -> L39
            r2.put(r3, r4)     // Catch: org.json.JSONException -> L39
            java.lang.String r3 = "width"
            int r4 = r1.f65468c     // Catch: org.json.JSONException -> L39
            r2.put(r3, r4)     // Catch: org.json.JSONException -> L39
            java.lang.String r3 = "height"
            int r1 = r1.f65469d     // Catch: org.json.JSONException -> L39
            r2.put(r3, r1)     // Catch: org.json.JSONException -> L39
        L39:
            r0.put(r2)
            goto Lc
        L3d:
            return r0
    }

    public static java.util.Calendar c(java.lang.String r9) {
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            java.lang.String r1 = "Input string is empty or null"
            r2 = 0
            r3 = 0
            ge.b r4 = p165he.a.f59224a
            if (r0 == 0) goto L12
            java.lang.Object[] r9 = new java.lang.Object[r3]
            r4.a(r1, r9)
            return r2
        L12:
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            r5 = 8
            if (r0 != 0) goto L28
            java.lang.String r0 = r9.substring(r3, r5)     // Catch: java.lang.IndexOutOfBoundsException -> L1f
            goto L2e
        L1f:
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r1 = "Error extracting the date"
            r4.c(r1, r0)
        L26:
            r0 = r2
            goto L2e
        L28:
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r4.a(r1, r0)
            goto L26
        L2e:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L3c
            java.lang.Object[] r9 = new java.lang.Object[r3]
            java.lang.String r0 = "Invalid date format"
            r4.a(r0, r9)
            return r2
        L3c:
            boolean r1 = android.text.TextUtils.isEmpty(r9)
            r6 = 1
            r7 = 6
            if (r1 == 0) goto L4e
            java.lang.Object[] r9 = new java.lang.Object[r3]
            java.lang.String r1 = "string is empty or null"
            r4.a(r1, r9)
        L4b:
            r9 = r2
            goto Ld3
        L4e:
            r1 = 84
            int r1 = r9.indexOf(r1)
            int r8 = r1 + 1
            if (r1 == r5) goto L60
            java.lang.Object[] r9 = new java.lang.Object[r3]
            java.lang.String r1 = "T delimeter is not found"
            r4.a(r1, r9)
            goto L4b
        L60:
            java.lang.String r9 = r9.substring(r8)     // Catch: java.lang.IndexOutOfBoundsException -> Lca
            int r1 = r9.length()
            if (r1 != r7) goto L6b
            goto Ld3
        L6b:
            char r1 = r9.charAt(r7)
            r5 = 43
            java.lang.String[] r8 = p165he.a.f59225b
            if (r1 == r5) goto La0
            r5 = 45
            if (r1 == r5) goto La0
            r5 = 90
            if (r1 == r5) goto L7e
            goto L4b
        L7e:
            int r1 = r9.length()
            r5 = r8[r3]
            int r5 = r5.length()
            int r5 = r5 + r7
            if (r1 != r5) goto L4b
            int r1 = r9.length()
            int r1 = r1 + (-1)
            java.lang.String r9 = r9.substring(r3, r1)
            java.lang.String r9 = java.lang.String.valueOf(r9)
            java.lang.String r1 = "+0000"
            java.lang.String r9 = r9.concat(r1)
            goto Ld3
        La0:
            int r1 = r9.length()
            r5 = r8[r6]
            int r5 = r5.length()
            int r5 = r5 + r7
            if (r1 == r5) goto Lc1
            r5 = 2
            r5 = r8[r5]
            int r5 = r5.length()
            int r5 = r5 + r7
            if (r1 == r5) goto Lc1
            r5 = 3
            r5 = r8[r5]
            int r5 = r5.length()
            int r5 = r5 + r7
            if (r1 != r5) goto L4b
        Lc1:
            java.lang.String r1 = "([\\+\\-]\\d\\d):(\\d\\d)"
            java.lang.String r5 = "$1$2"
            java.lang.String r9 = r9.replaceAll(r1, r5)
            goto Ld3
        Lca:
            java.lang.Object[] r9 = new java.lang.Object[r3]
            java.lang.String r1 = "Error extracting the time substring: %s"
            r4.c(r1, r9)
            goto L4b
        Ld3:
            boolean r1 = android.text.TextUtils.isEmpty(r9)
            if (r1 != 0) goto L102
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            java.lang.String r5 = java.lang.String.valueOf(r9)
            int r1 = r1 + r6
            int r5 = r5.length()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            int r1 = r1 + r5
            r6.<init>(r1)
            java.lang.String r1 = "T"
            java.lang.String r0 = F9.k.c(r6, r0, r1, r9)
            int r9 = r9.length()
            if (r9 != r7) goto Lff
            java.lang.String r9 = "yyyyMMdd'T'HHmmss"
            goto L104
        Lff:
            java.lang.String r9 = p165he.a.f59226c
            goto L104
        L102:
            java.lang.String r9 = "yyyyMMdd"
        L104:
            java.util.Calendar r1 = java.util.Calendar.getInstance()
            java.text.SimpleDateFormat r5 = new java.text.SimpleDateFormat     // Catch: java.text.ParseException -> L115
            r5.<init>(r9)     // Catch: java.text.ParseException -> L115
            java.util.Date r9 = r5.parse(r0)     // Catch: java.text.ParseException -> L115
            r1.setTime(r9)
            return r1
        L115:
            java.lang.Object[] r9 = new java.lang.Object[r3]
            java.lang.String r0 = "Error parsing string"
            r4.c(r0, r9)
            return r2
    }
}
