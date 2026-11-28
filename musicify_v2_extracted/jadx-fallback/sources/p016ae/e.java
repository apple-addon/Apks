package p016ae;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements java.lang.Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p343qe.a f29060c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f29061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p245le.C5410o f29062b;

    static {
            qe.a r0 = new qe.a
            r1 = 0
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.String r2 = "RevokeAccessOperation"
            r0.<init>(r2, r1)
            p016ae.e.f29060c = r0
            return
    }

    public e(java.lang.String r2) {
            r1 = this;
            r1.<init>()
            p283ne.C5538m.e(r2)
            r1.f29061a = r2
            le.o r2 = new le.o
            r0 = 0
            r2.<init>(r0)
            r1.f29062b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            qe.a r0 = p016ae.e.f29060c
            java.lang.String r1 = "Response Code: "
            java.lang.String r2 = "https://accounts.google.com/o/oauth2/revoke?token="
            com.google.android.gms.common.api.Status r3 = com.google.android.gms.common.api.Status.f52824g
            r4 = 0
            java.net.URL r5 = new java.net.URL     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            java.lang.String r6 = r8.f29061a     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            r7.<init>(r2)     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            r7.append(r6)     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            java.lang.String r2 = r7.toString()     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            r5.<init>(r2)     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            java.net.URLConnection r2 = r5.openConnection()     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            java.lang.String r5 = "Content-Type"
            java.lang.String r6 = "application/x-www-form-urlencoded"
            r2.setRequestProperty(r5, r6)     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            int r2 = r2.getResponseCode()     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            r5 = 200(0xc8, float:2.8E-43)
            if (r2 != r5) goto L34
            com.google.android.gms.common.api.Status r3 = com.google.android.gms.common.api.Status.f52822e     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            goto L3b
        L34:
            java.lang.String r5 = "Unable to revoke access!"
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            r0.a(r5, r6)     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
        L3b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            r5.<init>(r1)     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            r5.append(r2)     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            int r5 = r0.f74294c     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            r6 = 3
            if (r5 > r6) goto L7d
            r0.a(r1, r2)     // Catch: java.lang.Exception -> L52 java.io.IOException -> L54
            goto L7d
        L52:
            r1 = move-exception
            goto L56
        L54:
            r1 = move-exception
            goto L6a
        L56:
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.String r4 = "Exception when revoking access: "
            java.lang.String r1 = r4.concat(r1)
            r0.a(r1, r2)
            goto L7d
        L6a:
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[r4]
            java.lang.String r4 = "IOException when revoking access: "
            java.lang.String r1 = r4.concat(r1)
            r0.a(r1, r2)
        L7d:
            le.o r8 = r8.f29062b
            r8.g(r3)
            return
    }
}
