package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.DownloadPreferencesManager$setDownloadedAssetMetadataMigrationCompletedBlocking$1", f = "DownloadPreferencesManager.kt", l = {192}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f60472b;

    public H(boolean r1, kotlin.coroutines.Continuation<? super p202ja.H> r2) {
            r0 = this;
            r0.f60472b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            ja.H r1 = new ja.H
            boolean r0 = r0.f60472b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.H r0 = (p202ja.H) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f60471a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L32
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            ja.J r5 = p202ja.J.f60481a
            r5.getClass()
            ja.E0 r5 = p202ja.J.g()
            O2.e$a<java.lang.Boolean> r1 = p202ja.J.f60485e
            boolean r3 = r4.f60472b
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r4.f60471a = r2
            java.lang.Object r4 = r5.g(r1, r3, r4)
            if (r4 != r0) goto L32
            return r0
        L32:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
