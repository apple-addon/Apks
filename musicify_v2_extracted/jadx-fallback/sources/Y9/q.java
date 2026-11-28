package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$setVolume$1", f = "WranglerPlayerController.kt", l = {887}, m = "invokeSuspend")
public final class q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y9.f f26917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f26918c;

    public q(Y9.f r1, float r2, kotlin.coroutines.Continuation<? super Y9.q> r3) {
            r0 = this;
            r0.f26917b = r1
            r0.f26918c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Y9.q r2 = new Y9.q
            Y9.f r0 = r1.f26917b
            float r1 = r1.f26918c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Y9.q r0 = (Y9.q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f26916a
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
            Y9.f r4 = r3.f26917b
            pa.e r4 = r4.f26825f
            if (r4 == 0) goto L29
            r3.f26916a = r2
            float r1 = r3.f26918c
            java.lang.Object r3 = r4.r(r1, r3)
            if (r3 != r0) goto L29
            return r0
        L29:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
