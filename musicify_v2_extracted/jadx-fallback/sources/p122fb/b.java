package p122fb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f58072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f58073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.r f58074d;

    public /* synthetic */ b(com.airbnb.epoxy.r r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, int r4) {
            r0 = this;
            r0.f58071a = r4
            r0.f58074d = r1
            r0.f58072b = r2
            r0.f58073c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            int r0 = r2.f58071a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            int r0 = r2.f58073c
            com.airbnb.epoxy.r r1 = r2.f58074d
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r1
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f58072b
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.z(r1, r2, r0, r3)
            return
        L11:
            com.airbnb.epoxy.r r0 = r2.f58074d
            com.apple.android.music.songcredits.SongCreditsEpoxyController r0 = (com.apple.android.music.songcredits.SongCreditsEpoxyController) r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f58072b
            int r2 = r2.f58073c
            com.apple.android.music.songcredits.SongCreditsEpoxyController.h(r0, r1, r2, r3)
            return
    }
}
