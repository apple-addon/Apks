package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$onLocalQueueItemsMoved$1", f = "WranglerPlayerController.kt", l = {187}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y9.f f26910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26912d;

    public o(Y9.f r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation<? super Y9.o> r4) {
            r0 = this;
            r0.f26910b = r1
            r0.f26911c = r2
            r0.f26912d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Y9.o r3 = new Y9.o
            java.lang.String r0 = r2.f26911c
            java.lang.String r1 = r2.f26912d
            Y9.f r2 = r2.f26910b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Y9.o r0 = (Y9.o) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f26909a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L2b
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            Y9.f r4 = r3.f26910b
            pa.e r4 = r4.f26825f
            if (r4 == 0) goto L2b
            r3.f26909a = r2
            java.lang.String r1 = r3.f26911c
            java.lang.String r2 = r3.f26912d
            java.lang.Object r3 = r4.i(r1, r2, r3)
            if (r3 != r0) goto L2b
            return r0
        L2b:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
