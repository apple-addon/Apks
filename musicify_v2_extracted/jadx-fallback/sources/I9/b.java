package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$1", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
public final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I9.d f7390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f7391b;

    public b(I9.d r1, com.apple.android.music.mediaapi.models.MediaEntity r2, kotlin.coroutines.Continuation<? super I9.b> r3) {
            r0 = this;
            r0.f7390a = r1
            r0.f7391b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            I9.b r2 = new I9.b
            I9.d r0 = r1.f7390a
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f7391b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I9.b r0 = (I9.b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            I9.d r4 = r3.f7390a
            Uj.d r0 = r4.f7409o
            I9.i r1 = new I9.i
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f7391b
            r2 = 0
            r1.<init>(r4, r3, r2)
            r3 = 3
            Nj.J0 r3 = Nj.C1699g.c(r0, r2, r2, r1, r3)
            r4.f7412r = r3
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
