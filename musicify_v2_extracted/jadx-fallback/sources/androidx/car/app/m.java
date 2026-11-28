package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements p152h.b, com.airbnb.epoxy.b0, p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f29879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f29880b;

    public /* synthetic */ m(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f29879a = r1
            r0.f29880b = r2
            r0.<init>()
            return
    }

    @Override // p152h.b
    public void c(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = r5.f29880b
            androidx.car.app.IOnRequestPermissionsListener r0 = (androidx.car.app.IOnRequestPermissionsListener) r0
            java.util.Map r6 = (java.util.Map) r6
            int r1 = androidx.car.app.CarAppPermissionActivity.f29863W
            java.lang.Object r5 = r5.f29879a
            androidx.car.app.CarAppPermissionActivity r5 = (androidx.car.app.CarAppPermissionActivity) r5
            r5.getClass()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L21:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L4f
            java.lang.Object r3 = r6.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            if (r4 == 0) goto L45
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L45
            java.lang.Object r3 = r3.getKey()
            java.lang.String r3 = (java.lang.String) r3
            r1.add(r3)
            goto L21
        L45:
            java.lang.Object r3 = r3.getKey()
            java.lang.String r3 = (java.lang.String) r3
            r2.add(r3)
            goto L21
        L4f:
            r6 = 0
            java.lang.String[] r3 = new java.lang.String[r6]     // Catch: android.os.RemoteException -> L63
            java.lang.Object[] r1 = r1.toArray(r3)     // Catch: android.os.RemoteException -> L63
            java.lang.String[] r1 = (java.lang.String[]) r1     // Catch: android.os.RemoteException -> L63
            java.lang.String[] r6 = new java.lang.String[r6]     // Catch: android.os.RemoteException -> L63
            java.lang.Object[] r6 = r2.toArray(r6)     // Catch: android.os.RemoteException -> L63
            java.lang.String[] r6 = (java.lang.String[]) r6     // Catch: android.os.RemoteException -> L63
            r0.onRequestPermissionsResult(r1, r6)     // Catch: android.os.RemoteException -> L63
        L63:
            r5.finish()
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            Fa.g r2 = (Fa.g) r2
            Fa.c r3 = (Fa.c) r3
            java.lang.Object r0 = r1.f29879a
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.Object r1 = r1.f29880b
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1 = (com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController) r1
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.c(r0, r1, r2, r3, r4)
            return
    }

    @Override // p522zh.p
    public void subscribe(p522zh.n r5) {
            r4 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            kb.J r1 = new kb.J
            java.lang.Object r2 = r4.f29880b
            java.util.HashMap r2 = (java.util.HashMap) r2
            Mh.a$a r5 = (Mh.a.C0120a) r5
            java.lang.Object r4 = r4.f29879a
            java.lang.String r4 = (java.lang.String) r4
            r3 = 0
            r1.<init>(r4, r2, r5, r3)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r3, r3, r1, r4)
            kb.F r0 = new kb.F
            r0.<init>(r4)
            r5.b(r0)
            return
    }
}
