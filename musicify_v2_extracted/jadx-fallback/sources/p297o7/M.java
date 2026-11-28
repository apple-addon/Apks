package p297o7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.PlaylistHeaderEditTextHelper$typingFinishedOrPaused$1$1", f = "PlaylistHeaderEditTextHelper.kt", l = {40}, m = "invokeSuspend")
public final class M extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p297o7.N f66900b;

    public M(p297o7.N r1, kotlin.coroutines.Continuation<? super p297o7.M> r2) {
            r0 = this;
            r0.f66900b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            o7.M r1 = new o7.M
            o7.N r0 = r0.f66900b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            o7.M r0 = (p297o7.M) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f66899a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L35
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            o7.N r4 = r3.f66900b
            java.lang.String r1 = r4.f66905e
            if (r1 != 0) goto L20
            java.lang.String r1 = ""
        L20:
            r3.f66899a = r2
            Qj.o0 r4 = r4.f66903c
            if (r4 == 0) goto L30
            java.lang.Object r3 = r4.emit(r1, r3)
            if (r3 != r0) goto L2d
            goto L32
        L2d:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L32
        L30:
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L32:
            if (r3 != r0) goto L35
            return r0
        L35:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
