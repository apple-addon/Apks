package p297o7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.AlbumPageController f67020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity[] f67021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f67022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.Map f67023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.Album f67024e;

    public /* synthetic */ r(int r1, com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2, com.apple.android.music.mediaapi.models.Album r3, java.util.Map r4, com.apple.android.music.mediaapi.models.MediaEntity[] r5) {
            r0 = this;
            r0.<init>()
            r0.f67020a = r2
            r0.f67021b = r5
            r0.f67022c = r1
            r0.f67023d = r4
            r0.f67024e = r3
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r9, java.lang.Object r10, int r11) {
            r8 = this;
            r5 = r9
            com.apple.android.music.J r5 = (com.apple.android.music.J) r5
            r6 = r10
            com.airbnb.epoxy.l$a r6 = (com.airbnb.epoxy.AbstractC3235l.a) r6
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = r8.f67020a
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r8.f67021b
            com.apple.android.music.mediaapi.models.Album r4 = r8.f67024e
            int r2 = r8.f67022c
            java.util.Map r3 = r8.f67023d
            r7 = r11
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.p(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }
}
