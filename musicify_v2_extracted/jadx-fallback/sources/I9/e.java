package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$applyAnthemData$1$1", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I9.d f7458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity> f7459b;

    public e(I9.d r1, java.util.Map<java.lang.String, ? extends com.apple.android.music.mediaapi.models.MediaEntity> r2, kotlin.coroutines.Continuation<? super I9.e> r3) {
            r0 = this;
            r0.f7458a = r1
            r0.f7459b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            I9.e r2 = new I9.e
            I9.d r0 = r1.f7458a
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f7459b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I9.e r0 = (I9.e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity> r2 = r1.f7459b
            java.util.Collection r2 = r2.values()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r2 = p042bi.v.M0(r2)
            I9.d r1 = r1.f7458a
            I9.d.M(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
