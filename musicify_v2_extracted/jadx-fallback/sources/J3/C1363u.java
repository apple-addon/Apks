package J3;

/* JADX INFO: renamed from: J3.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1363u implements C3.C1004w.a, Dh.e, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7973b;

    public /* synthetic */ C1363u(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f7972a = r1
            r0.f7973b = r2
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r5) {
            r4 = this;
            com.apple.android.mediaservices.utils.b r5 = (com.apple.android.mediaservices.utils.b) r5
            if (r5 == 0) goto L35
            boolean r0 = r5.b()
            if (r0 != 0) goto L35
            java.lang.Object r5 = r5.a()
            com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
            int r0 = r5.getItemCount()
            r1 = 0
            java.lang.Object r2 = r4.f7972a
            int[] r2 = (int[]) r2
            r1 = r2[r1]
            int r0 = r0 - r1
            lh.b r1 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r2 = new com.apple.android.music.events.SnackBarEvent
            W7.d$c r3 = W7.d.c.ADD_TO_PLAYLIST_SONGS
            java.lang.Object r4 = r4.f7973b
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            java.lang.String r4 = r4.getTitle()
            r2.<init>(r3, r4, r0)
            r1.f(r2)
            r5.release()
        L35:
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            J3.b r2 = (J3.InterfaceC1328b) r2
            java.lang.Object r0 = r1.f7972a
            J3.b$a r0 = (J3.InterfaceC1328b.a) r0
            java.lang.Object r1 = r1.f7973b
            R3.t r1 = (R3.C1869t) r1
            r2.b(r0, r1)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            com.apple.android.music.C1 r2 = (com.apple.android.music.C1) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f7972a
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r0
            java.lang.Object r1 = r1.f7973b
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.J(r0, r1, r2, r3, r4)
            return
    }
}
