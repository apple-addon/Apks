package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.concerts.ConcertRemoteDataSource$fetchAllGenres$2", f = "ConcertRemoteDataSource.kt", l = {93}, m = "invokeSuspend")
public final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.MediaEntity[]>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60320a;

    public m() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            j8.m r0 = new j8.m
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.MediaEntity[]> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j8.m r0 = (p200j8.m) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r7.f60320a
            if (r2 == 0) goto L15
            if (r2 != r0) goto Ld
            p020ai.r.b(r8)
            goto L29
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r8 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r8 = r8.getMediaApiWithHTTPCache()
            r7.f60320a = r0
            bi.y r2 = p042bi.y.f36259a
            java.lang.Object r8 = r8.V(r2, r7)
            if (r8 != r1) goto L29
            return r1
        L29:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            if (r8 == 0) goto L59
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r8.getData()
            if (r7 == 0) goto L59
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            int r1 = r7.length
            r2 = 0
            r3 = r2
        L3b:
            if (r3 >= r1) goto L50
            r4 = r7[r3]
            java.lang.String r5 = r4.getId()
            java.lang.String r6 = "34"
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 != 0) goto L4e
            r8.add(r4)
        L4e:
            int r3 = r3 + r0
            goto L3b
        L50:
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = new com.apple.android.music.mediaapi.models.MediaEntity[r2]
            java.lang.Object[] r7 = r8.toArray(r7)
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r7
            goto L5a
        L59:
            r7 = 0
        L5a:
            if (r7 == 0) goto L62
            int r8 = r7.length
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r8)
        L62:
            return r7
    }
}
