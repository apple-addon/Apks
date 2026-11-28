package p104ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends android.os.AsyncTask {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p146ge.C4993b f57252c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p104ee.g f57253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p104ee.b f57254b;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "FetchBitmapTask"
            r0.<init>(r2, r1)
            p104ee.d.f57252c = r0
            return
    }

    public d(android.content.Context r7, int r8, int r9, p104ee.b r10) {
            r6 = this;
            r6.<init>()
            r6.f57254b = r10
            android.content.Context r7 = r7.getApplicationContext()
            ee.c r3 = new ee.c
            r3.<init>(r6)
            ge.b r10 = com.google.android.gms.internal.cast.G.f52907a
            android.content.Context r10 = r7.getApplicationContext()     // Catch: java.lang.Throwable -> L42
            com.google.android.gms.internal.cast.L r0 = com.google.android.gms.internal.cast.G.a(r10)     // Catch: java.lang.Throwable -> L42
            android.content.Context r7 = r7.getApplicationContext()     // Catch: java.lang.Throwable -> L42
            ve.b r1 = new ve.b     // Catch: java.lang.Throwable -> L42
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L42
            int r7 = r0.d()     // Catch: java.lang.Throwable -> L42
            r10 = 233700000(0xdedfaa0, float:1.46665885E-30)
            if (r7 < r10) goto L36
            ve.b r2 = new ve.b     // Catch: java.lang.Throwable -> L42
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L42
            r4 = r8
            r5 = r9
            ee.g r7 = r0.J0(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L42
            goto L56
        L36:
            r4 = r8
            r5 = r9
            ve.b r7 = new ve.b     // Catch: java.lang.Throwable -> L42
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L42
            ee.g r7 = r0.R2(r7, r3, r4, r5)     // Catch: java.lang.Throwable -> L42
            goto L56
        L42:
            java.lang.Class<com.google.android.gms.internal.cast.L> r7 = com.google.android.gms.internal.cast.L.class
            java.lang.String r7 = r7.getSimpleName()
            java.lang.String r8 = "newFetchBitmapTaskImpl"
            java.lang.Object[] r7 = new java.lang.Object[]{r8, r7}
            java.lang.String r8 = "Unable to call %s on %s."
            ge.b r9 = com.google.android.gms.internal.cast.G.f52907a
            r9.b(r8, r7)
            r7 = 0
        L56:
            r6.f57253a = r7
            return
    }

    public static /* synthetic */ void a(p104ee.d r0, java.lang.Object[] r1) {
            r0.publishProgress(r1)
            return
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ java.lang.Object doInBackground(java.lang.Object[] r3) {
            r2 = this;
            android.net.Uri[] r3 = (android.net.Uri[]) r3
            int r0 = r3.length
            r1 = 1
            if (r0 != r1) goto L29
            r0 = 0
            r3 = r3[r0]
            if (r3 != 0) goto Lc
            goto L29
        Lc:
            ee.g r2 = r2.f57253a
            if (r2 != 0) goto L11
            goto L29
        L11:
            android.graphics.Bitmap r2 = r2.W(r3)     // Catch: android.os.RemoteException -> L16
            return r2
        L16:
            java.lang.Class<ee.g> r2 = p104ee.g.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r3 = "doFetch"
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r2}
            java.lang.String r3 = "Unable to call %s on %s."
            ge.b r0 = p104ee.d.f57252c
            r0.b(r3, r2)
        L29:
            r2 = 0
            return r2
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(java.lang.Object r2) {
            r1 = this;
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            ee.b r1 = r1.f57254b
            if (r1 == 0) goto L10
            ee.a r0 = r1.f57250e
            if (r0 == 0) goto Ld
            r0.b(r2)
        Ld:
            r2 = 0
            r1.f57249d = r2
        L10:
            return
    }
}
