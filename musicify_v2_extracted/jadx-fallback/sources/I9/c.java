package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$2", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> f7392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I9.d f7393b;

    public c(I9.d r1, java.util.ArrayList r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f7392a = r2
            r0.f7393b = r1
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            I9.c r2 = new I9.c
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r1.f7392a
            I9.d r1 = r1.f7393b
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I9.c r0 = (I9.c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r9)
            java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> r9 = r8.f7392a
            java.util.Iterator r9 = r9.iterator()
        Lb:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r9.next()
            r3 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            I9.d r2 = r8.f7393b
            r2.getClass()
            I9.d.Q(r2)
            Nj.j0 r0 = r2.f7405j
            I9.v r1 = new I9.v
            r5 = 1
            r6 = -1
            r4 = 0
            r7 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            Uj.d r2 = r2.f7409o
            r3 = 2
            Nj.C1699g.c(r2, r0, r4, r1, r3)
            goto Lb
        L32:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
