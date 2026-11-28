package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$onLocalQueueItemsRemoved$1$1", f = "WranglerPlayerController.kt", l = {174}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y9.f f26914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26915c;

    public p(Y9.f r1, java.lang.String r2, kotlin.coroutines.Continuation<? super Y9.p> r3) {
            r0 = this;
            r0.f26914b = r1
            r0.f26915c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Y9.p r2 = new Y9.p
            Y9.f r0 = r1.f26914b
            java.lang.String r1 = r1.f26915c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Y9.p r0 = (Y9.p) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f26913a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L29
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            Y9.f r4 = r3.f26914b
            pa.e r4 = r4.f26825f
            if (r4 == 0) goto L29
            r3.f26913a = r2
            java.lang.String r1 = r3.f26915c
            java.lang.Object r3 = r4.o(r1, r3)
            if (r3 != r0) goto L29
            return r0
        L29:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
