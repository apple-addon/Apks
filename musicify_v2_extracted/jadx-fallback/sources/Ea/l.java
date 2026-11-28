package Ea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Dh.e, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3350c;

    public /* synthetic */ l(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f3348a = r2
            r0.f3349b = r1
            r0.f3350c = r3
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f3348a
            switch(r0) {
                case 0: goto L27;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.Object r3 = r2.f3349b
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.util.Iterator r3 = r3.iterator()
        Lf:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.next()
            M6.d r0 = (M6.d) r0
            r0.d()
            goto Lf
        L1f:
            java.lang.Object r2 = r2.f3350c
            java.util.concurrent.CountDownLatch r2 = (java.util.concurrent.CountDownLatch) r2
            r2.countDown()
            return
        L27:
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r0 = r2.f3349b
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r3.get(r0)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            java.lang.Object r2 = r2.f3350c
            Ea.b$b r2 = (Ea.b.InterfaceC0038b) r2
            if (r1 == 0) goto L45
            if (r2 == 0) goto L4f
            java.lang.Object r3 = r3.get(r0)
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            r2.a(r3)
            goto L4f
        L45:
            Ea.b r3 = Ea.b.f3295a
            java.lang.String r0 = Ea.b.f3297c
            r3.getClass()
            Ea.b.k(r0, r2)
        L4f:
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            int r0 = r1.f3348a
            switch(r0) {
                case 2: goto L15;
                default: goto L5;
            }
        L5:
            com.apple.android.music.v1 r2 = (com.apple.android.music.v1) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f3349b
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r0
            java.lang.Object r1 = r1.f3350c
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.i(r0, r1, r2, r3, r4)
            return
        L15:
            com.apple.android.music.C1 r2 = (com.apple.android.music.C1) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f3349b
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r0
            java.lang.Object r1 = r1.f3350c
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.E(r0, r1, r2, r3, r4)
            return
    }
}
