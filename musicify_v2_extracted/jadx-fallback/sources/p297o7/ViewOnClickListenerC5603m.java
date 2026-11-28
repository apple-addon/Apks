package p297o7;

/* JADX INFO: renamed from: o7.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC5603m implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f66993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f66994c;

    public /* synthetic */ ViewOnClickListenerC5603m(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f66992a = r2
            r0.f66993b = r1
            r0.f66994c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            int r0 = r2.f66992a
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Object r3 = r2.f66994c
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            r0 = 1
            java.lang.Object r2 = r2.f66993b
            android.content.Context r2 = (android.content.Context) r2
            r1 = 8
            com.apple.android.music.download.controller.a.d(r2, r3, r0, r1)
            return
        L14:
            java.lang.Object r0 = r2.f66993b
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r0
            java.lang.Object r2 = r2.f66994c
            com.apple.android.music.mediaapi.models.Album r2 = (com.apple.android.music.mediaapi.models.Album) r2
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.v(r0, r2, r3)
            return
    }
}
