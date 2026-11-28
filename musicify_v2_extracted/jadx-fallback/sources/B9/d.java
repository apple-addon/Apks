package B9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getDeveloperTokenAsync$1", f = "MediaApiTokenProviderImpl.kt", l = {123}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B9.h f972b;

    public d(B9.h r1, kotlin.coroutines.Continuation<? super B9.d> r2) {
            r0 = this;
            r0.f972b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            B9.d r1 = new B9.d
            B9.h r0 = r0.f972b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            B9.d r0 = (B9.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f971a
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
            r3.f971a = r2
            B9.h r4 = r3.f972b
            java.lang.Object r3 = r4.b(r3)
            if (r3 != r0) goto L23
            return r0
        L23:
            return r3
    }
}
