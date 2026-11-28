package p405tg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements p405tg.b, ug.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ug.a f76282a;

    public static java.lang.String c(java.lang.String r5, android.os.Bundle r6) throws org.json.JSONException {
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.util.Set r2 = r6.keySet()
            java.util.Iterator r2 = r2.iterator()
        L12:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L26
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r6.get(r3)
            r1.put(r3, r4)
            goto L12
        L26:
            java.lang.String r6 = "name"
            r0.put(r6, r5)
            java.lang.String r5 = "parameters"
            r0.put(r5, r1)
            java.lang.String r5 = r0.toString()
            return r5
    }

    @Override // ug.b
    public final void a(ug.a r1) {
            r0 = this;
            r0.f76282a = r1
            java.lang.String r0 = "FirebaseCrashlytics"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            return
    }

    @Override // p405tg.b
    public final void b(java.lang.String r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "$A$:"
            ug.a r2 = r2.f76282a
            if (r2 == 0) goto L19
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L19
            r1.<init>(r0)     // Catch: org.json.JSONException -> L19
            java.lang.String r3 = c(r3, r4)     // Catch: org.json.JSONException -> L19
            r1.append(r3)     // Catch: org.json.JSONException -> L19
            java.lang.String r3 = r1.toString()     // Catch: org.json.JSONException -> L19
            r2.a(r3)     // Catch: org.json.JSONException -> L19
        L19:
            return
    }
}
