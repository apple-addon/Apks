package p495y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.network.retrofit.LoggingInterceptor$handleMachineProvisioning$anisetteSignature$1", f = "MediaApiOkHttp.kt", l = {168}, m = "invokeSuspend")
public final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super y9.d.a>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p495y9.d f85113b;

    public f(p495y9.d r1, kotlin.coroutines.Continuation<? super p495y9.f> r2) {
            r0 = this;
            r0.f85113b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            y9.f r1 = new y9.f
            y9.d r0 = r0.f85113b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super y9.d.a> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            y9.f r0 = (p495y9.f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f85112a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            return r4
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f85112a = r2
            y9.d r4 = r3.f85113b
            java.lang.Object r3 = r4.b(r3)
            if (r3 != r0) goto L23
            return r0
        L23:
            return r3
    }
}
