package Vd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends java.lang.Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.HashMap f24167a;

    public b(java.util.HashMap r1) {
            r0 = this;
            r0.f24167a = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
            r4 = this;
            java.lang.String r0 = "https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps"
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r0 = r0.buildUpon()
            java.util.HashMap r4 = r4.f24167a
            java.util.Set r1 = r4.keySet()
            java.util.Iterator r1 = r1.iterator()
        L14:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2a
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r4.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            r0.appendQueryParameter(r2, r3)
            goto L14
        L2a:
            android.net.Uri r4 = r0.build()
            java.lang.String r4 = r4.toString()
            java.net.URL r0 = new java.net.URL     // Catch: java.lang.Throwable -> L5c java.lang.IndexOutOfBoundsException -> L5e java.lang.Throwable -> L65
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L5c java.lang.IndexOutOfBoundsException -> L5e java.lang.Throwable -> L65
            java.net.URLConnection r0 = r0.openConnection()     // Catch: java.lang.Throwable -> L5c java.lang.IndexOutOfBoundsException -> L5e java.lang.Throwable -> L65
            java.net.HttpURLConnection r0 = (java.net.HttpURLConnection) r0     // Catch: java.lang.Throwable -> L5c java.lang.IndexOutOfBoundsException -> L5e java.lang.Throwable -> L65
            int r1 = r0.getResponseCode()     // Catch: java.lang.Throwable -> L60
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 < r2) goto L49
            r2 = 300(0x12c, float:4.2E-43)
            if (r1 < r2) goto L58
        L49:
            java.lang.String r1 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L60
            int r1 = r1.length()     // Catch: java.lang.Throwable -> L60
            int r1 = r1 + 65
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L60
        L58:
            r0.disconnect()     // Catch: java.lang.Throwable -> L5c java.lang.Throwable -> L5c java.lang.IndexOutOfBoundsException -> L5e java.lang.Throwable -> L65
            return
        L5c:
            r0 = move-exception
            goto L67
        L5e:
            r0 = move-exception
            goto L7b
        L60:
            r1 = move-exception
            r0.disconnect()     // Catch: java.lang.Throwable -> L5c java.lang.Throwable -> L5c java.lang.IndexOutOfBoundsException -> L5e java.lang.Throwable -> L65
            throw r1     // Catch: java.lang.Throwable -> L5c java.lang.Throwable -> L5c java.lang.IndexOutOfBoundsException -> L5e java.lang.Throwable -> L65
        L65:
            r4 = move-exception
            throw r4
        L67:
            java.lang.String r0 = r0.getMessage()
            r1 = 27
            int r4 = A.c.c(r1, r4)
            int r4 = A.c.c(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            goto L8e
        L7b:
            java.lang.String r0 = r0.getMessage()
            r1 = 32
            int r4 = A.c.c(r1, r4)
            int r4 = A.c.c(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
        L8e:
            return
    }
}
