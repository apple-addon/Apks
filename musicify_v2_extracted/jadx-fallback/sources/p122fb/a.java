package p122fb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.Typed2EpoxyController f58069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f58070c;

    public /* synthetic */ a(com.airbnb.epoxy.Typed2EpoxyController r1, java.lang.Object r2, int r3) {
            r0 = this;
            r0.f58068a = r3
            r0.f58069b = r1
            r0.f58070c = r2
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            int r0 = r1.f58068a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            com.airbnb.epoxy.Typed2EpoxyController r0 = r1.f58069b
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r0
            java.lang.Object r1 = r1.f58070c
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.r(r0, r1, r2)
            return
        L11:
            com.airbnb.epoxy.Typed2EpoxyController r0 = r1.f58069b
            com.apple.android.music.songcredits.SongCreditsEpoxyController r0 = (com.apple.android.music.songcredits.SongCreditsEpoxyController) r0
            java.lang.Object r1 = r1.f58070c
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            com.apple.android.music.songcredits.SongCreditsEpoxyController.b(r0, r1, r2)
            return
    }
}
