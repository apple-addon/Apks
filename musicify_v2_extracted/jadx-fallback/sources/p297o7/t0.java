package p297o7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t0 implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f67038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController f67039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.MutableLiveData f67040c;

    public /* synthetic */ t0(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r2, androidx.lifecycle.MutableLiveData r3) {
            r0 = this;
            r0.<init>()
            r0.f67038a = r1
            r0.f67039b = r2
            r0.f67040c = r3
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r7, java.lang.Object r8, int r9) {
            r6 = this;
            r3 = r7
            com.apple.android.music.Z0 r3 = (com.apple.android.music.Z0) r3
            r4 = r8
            com.airbnb.epoxy.l$a r4 = (com.airbnb.epoxy.AbstractC3235l.a) r4
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r6.f67038a
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r1 = r6.f67039b
            androidx.lifecycle.MutableLiveData r2 = r6.f67040c
            r5 = r9
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController.a(r0, r1, r2, r3, r4, r5)
            return
    }
}
