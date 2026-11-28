package A6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements G6.d, J4.C1373a3.g, Dh.e, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f332b;

    public /* synthetic */ e(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f331a = r2
            r0.f332b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f331a
            switch(r0) {
                case 2: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f332b
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = (com.apple.android.music.library.LibraryPrimaryViewModel) r1
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            com.apple.android.music.library.LibraryPrimaryViewModel.x(r1, r2)
            return
        Lf:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            java.lang.Object r1 = r1.f332b
            com.apple.android.music.common.a r1 = (com.apple.android.music.common.AbstractC3407a) r1
            com.apple.android.music.model.BaseContentItem r0 = r1.f40724a
            boolean r2 = r2.booleanValue()
            r0.setDownloaded(r2)
            r2 = 1
            r1.setState(r2)
            return
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r1) {
            r0 = this;
            java.lang.Object r0 = r0.f332b
            J4.a3 r0 = (J4.C1373a3) r0
            J4.G2 r0 = r0.f8389f
            J4.n4 r0 = r0.f8095t
            r0.I()
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.Z r1 = (com.apple.android.music.Z) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f332b
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.v(r0, r1, r2, r3)
            return
    }
}
