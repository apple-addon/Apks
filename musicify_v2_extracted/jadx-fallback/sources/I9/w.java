package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$sendAnthemEvent$1", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
public final class w extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I9.d f7539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K9.b f7540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.List<G9.c> f7541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.anthem.Edits> f7542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f7543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f7544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ K6.b f7545g;

    public w(I9.d r1, K9.b r2, java.util.List<G9.c> r3, java.util.List<com.apple.android.music.mediaapi.models.anthem.Edits> r4, java.lang.String r5, java.lang.String r6, K6.b r7, kotlin.coroutines.Continuation<? super I9.w> r8) {
            r0 = this;
            r0.f7539a = r1
            r0.f7540b = r2
            r0.f7541c = r3
            r0.f7542d = r4
            r0.f7543e = r5
            r0.f7544f = r6
            r0.f7545g = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            I9.w r0 = new I9.w
            java.lang.String r6 = r9.f7544f
            K6.b r7 = r9.f7545g
            I9.d r1 = r9.f7539a
            K9.b r2 = r9.f7540b
            java.util.List<G9.c> r3 = r9.f7541c
            java.util.List<com.apple.android.music.mediaapi.models.anthem.Edits> r4 = r9.f7542d
            java.lang.String r5 = r9.f7543e
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I9.w r0 = (I9.w) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r8)
            I9.d r8 = r7.f7539a
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r8 = r8.f7400e
            G9.t r0 = new G9.t
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.List<com.apple.android.music.mediaapi.models.anthem.Edits> r1 = r7.f7542d
            java.util.Collection r1 = (java.util.Collection) r1
            r3.<init>(r1)
            java.util.List<G9.c> r2 = r7.f7541c
            java.lang.String r4 = r7.f7543e
            K9.b r1 = r7.f7540b
            java.lang.String r5 = r7.f7544f
            K6.b r6 = r7.f7545g
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.postValue(r0)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
