package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionPlaybackHelper$playInAddMusicMode$1", f = "CollectionPlaybackHelper.kt", l = {90}, m = "invokeSuspend")
public final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J9.a f3222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity[] f3223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.Album f3224d;

    public h(J9.a r1, com.apple.android.music.mediaapi.models.MediaEntity[] r2, com.apple.android.music.mediaapi.models.Album r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f3222b = r1
            r0.f3223c = r2
            r0.f3224d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            E7.h r3 = new E7.h
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r2.f3223c
            com.apple.android.music.mediaapi.models.Album r1 = r2.f3224d
            J9.a r2 = r2.f3222b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            E7.h r0 = (E7.h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f3221a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L31
            goto L37
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            J9.a r1 = r9.f3222b     // Catch: java.lang.Exception -> L31
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r9.f3223c     // Catch: java.lang.Exception -> L31
            java.util.ArrayList r10 = p042bi.n.p0(r10)     // Catch: java.lang.Exception -> L31
            com.apple.android.music.mediaapi.models.Album r3 = r9.f3224d     // Catch: java.lang.Exception -> L31
            r9.f3221a = r2     // Catch: java.lang.Exception -> L31
            r6 = -1
            r7 = 1
            r4 = 0
            r5 = -1
            r8 = r9
            r2 = r10
            java.lang.Object r9 = r1.m(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L31
            if (r9 != r0) goto L37
            return r0
        L31:
            r0 = move-exception
            r9 = r0
            boolean r10 = r9 instanceof java.util.concurrent.CancellationException
            if (r10 != 0) goto L3a
        L37:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L3a:
            throw r9
    }
}
