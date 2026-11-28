package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class K0 implements java.util.concurrent.Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.G0 f17444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.String f17445b;

    @Override // java.util.concurrent.Callable
    public final java.lang.Object call() {
            r4 = this;
            Re.G0 r0 = r4.f17444a
            Re.o r0 = r0.i()
            java.lang.String r4 = r4.f17445b
            Re.P r0 = r0.h0(r4)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r2 = "platform"
            java.lang.String r3 = "android"
            r1.put(r2, r3)
            java.lang.String r2 = "package_name"
            r1.put(r2, r4)
            r2 = 118003(0x1ccf3, double:5.8301E-319)
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            java.lang.String r2 = "gmp_version"
            r1.put(r2, r4)
            if (r0 == 0) goto L50
            java.lang.String r4 = r0.h()
            if (r4 == 0) goto L36
            java.lang.String r2 = "app_version"
            r1.put(r2, r4)
        L36:
            long r2 = r0.y()
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            java.lang.String r2 = "app_version_int"
            r1.put(r2, r4)
            long r2 = r0.N()
            java.lang.Long r4 = java.lang.Long.valueOf(r2)
            java.lang.String r0 = "dynamite_version"
            r1.put(r0, r4)
        L50:
            return r1
    }
}
