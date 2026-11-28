package p297o7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q0 implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.PlaylistPageController f67016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f67017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f67018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.Playlist f67019d;

    public /* synthetic */ q0(com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, com.apple.android.music.mediaapi.models.Playlist r4) {
            r0 = this;
            r0.<init>()
            r0.f67016a = r1
            r0.f67017b = r2
            r0.f67018c = r3
            r0.f67019d = r4
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r8, java.lang.Object r9, int r10) {
            r7 = this;
            r4 = r8
            com.apple.android.music.Q0 r4 = (com.apple.android.music.Q0) r4
            r5 = r9
            com.airbnb.epoxy.l$a r5 = (com.airbnb.epoxy.AbstractC3235l.a) r5
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r0 = r7.f67016a
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r7.f67017b
            com.apple.android.music.mediaapi.models.Playlist r3 = r7.f67019d
            int r2 = r7.f67018c
            r6 = r10
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.d0(r0, r1, r2, r3, r4, r5, r6)
            return
    }
}
