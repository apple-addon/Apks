package p080dc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.util.RequestHelper$requestExtendedAssetUrlsForSong$1", f = "RequestHelper.kt", l = {16}, m = "invokeSuspend")
public final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p455w9.InterfaceC6589a f56738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.playback.model.PlayerMediaItem f56739c;

    public g(p455w9.InterfaceC6589a r1, com.apple.android.music.playback.model.PlayerMediaItem r2, kotlin.coroutines.Continuation<? super p080dc.g> r3) {
            r0 = this;
            r0.f56738b = r1
            r0.f56739c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            dc.g r2 = new dc.g
            w9.a r0 = r1.f56738b
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r1.f56739c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            dc.g r0 = (p080dc.g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f56737a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            return r5
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r1 = "extend"
            java.lang.String r3 = "extendedAssetUrls"
            r5.<init>(r1, r3)
            java.util.Map r5 = p042bi.G.o(r5)
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r4.f56739c
            java.lang.String r1 = r1.getPlaybackStoreId()
            java.lang.String r3 = "getPlaybackStoreId(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            r4.f56737a = r2
            w9.a r2 = r4.f56738b
            java.lang.String r3 = "songs"
            java.lang.Object r4 = r2.b0(r4, r3, r1, r5)
            if (r4 != r0) goto L3d
            return r0
        L3d:
            return r4
    }
}
