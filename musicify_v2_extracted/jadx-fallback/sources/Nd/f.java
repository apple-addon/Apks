package Nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Nd.l f13390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Hd.l f13391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Runnable f13393d;

    public /* synthetic */ f(Nd.l r1, Hd.l r2, int r3, java.lang.Runnable r4) {
            r0 = this;
            r0.<init>()
            r0.f13390a = r1
            r0.f13391b = r2
            r0.f13392c = r3
            r0.f13393d = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            Hd.l r0 = r6.f13391b
            int r1 = r6.f13392c
            java.lang.Runnable r2 = r6.f13393d
            Nd.l r6 = r6.f13390a
            Pd.b r3 = r6.f13413f
            Od.d r4 = r6.f13410c     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
            java.util.Objects.requireNonNull(r4)     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
            J4.n1 r5 = new J4.n1     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
            r3.b(r5)     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
            android.content.Context r4 = r6.f13408a     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
            java.lang.String r5 = "connectivity"
            java.lang.Object r4 = r4.getSystemService(r5)     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
            android.net.ConnectivityManager r4 = (android.net.ConnectivityManager) r4     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
            android.net.NetworkInfo r4 = r4.getActiveNetworkInfo()     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
            if (r4 == 0) goto L31
            boolean r4 = r4.isConnected()     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
            if (r4 == 0) goto L31
            r6.a(r0, r1)     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
            goto L39
        L31:
            Nd.g r4 = new Nd.g     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
            r4.<init>(r6, r1, r0)     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
            r3.b(r4)     // Catch: java.lang.Throwable -> L3d Pd.a -> L3f
        L39:
            r2.run()
            return
        L3d:
            r6 = move-exception
            goto L4a
        L3f:
            Nd.q r6 = r6.f13411d     // Catch: java.lang.Throwable -> L3d
            int r1 = r1 + 1
            r6.b(r0, r1)     // Catch: java.lang.Throwable -> L3d
            r2.run()
            return
        L4a:
            r2.run()
            throw r6
    }
}
