package p384se;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    static {
            java.lang.String r0 = "\\\\."
            java.util.regex.Pattern.compile(r0)
            java.lang.String r0 = "[\\\\\"/\b\f\n\r\t]"
            java.util.regex.Pattern.compile(r0)
            return
    }

    public static boolean a(java.lang.Object r4, java.lang.Object r5) {
            if (r4 != 0) goto L4
            if (r5 == 0) goto L78
        L4:
            r0 = 0
            if (r4 == 0) goto L7f
            if (r5 != 0) goto Lb
            goto L7f
        Lb:
            boolean r1 = r4 instanceof org.json.JSONObject
            if (r1 == 0) goto L4a
            boolean r1 = r5 instanceof org.json.JSONObject
            if (r1 == 0) goto L4a
            org.json.JSONObject r4 = (org.json.JSONObject) r4
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            int r1 = r4.length()
            int r2 = r5.length()
            if (r1 == r2) goto L22
            goto L7f
        L22:
            java.util.Iterator r1 = r4.keys()
        L26:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L78
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = r5.has(r2)
            if (r3 == 0) goto L7f
            p283ne.C5538m.h(r2)     // Catch: org.json.JSONException -> L7f
            java.lang.Object r3 = r4.get(r2)     // Catch: org.json.JSONException -> L7f
            java.lang.Object r2 = r5.get(r2)     // Catch: org.json.JSONException -> L7f
            boolean r2 = a(r3, r2)     // Catch: org.json.JSONException -> L7f
            if (r2 != 0) goto L26
            goto L7f
        L4a:
            boolean r1 = r4 instanceof org.json.JSONArray
            if (r1 == 0) goto L7a
            boolean r1 = r5 instanceof org.json.JSONArray
            if (r1 == 0) goto L7a
            org.json.JSONArray r4 = (org.json.JSONArray) r4
            org.json.JSONArray r5 = (org.json.JSONArray) r5
            int r1 = r4.length()
            int r2 = r5.length()
            if (r1 != r2) goto L7f
            r1 = r0
        L61:
            int r2 = r4.length()
            if (r1 >= r2) goto L78
            java.lang.Object r2 = r4.get(r1)     // Catch: org.json.JSONException -> L7f
            java.lang.Object r3 = r5.get(r1)     // Catch: org.json.JSONException -> L7f
            boolean r2 = a(r2, r3)     // Catch: org.json.JSONException -> L7f
            if (r2 == 0) goto L7f
            int r1 = r1 + 1
            goto L61
        L78:
            r4 = 1
            return r4
        L7a:
            boolean r4 = r4.equals(r5)
            return r4
        L7f:
            return r0
    }
}
