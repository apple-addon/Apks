package B9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$renewAuthToken$2", f = "MediaApiTokenProviderImpl.kt", l = {131}, m = "invokeSuspend")
public final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B9.h f979b;

    public g(B9.h r1, kotlin.coroutines.Continuation<? super B9.g> r2) {
            r0 = this;
            r0.f979b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            B9.g r1 = new B9.g
            B9.h r0 = r0.f979b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            B9.g r0 = (B9.g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f978a
            r2 = 1
            B9.h r3 = r4.f979b
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            p020ai.r.b(r5)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L11
            goto L31
        Lf:
            r4 = move-exception
            goto L39
        L11:
            r4 = move-exception
            goto L41
        L13:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1b:
            p020ai.r.b(r5)
            java.lang.String r5 = r3.f981b
            lb.a r5 = Oc.c.h()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L11
            nb.a r5 = r5.e()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L11
            r4.f978a = r2     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L11
            java.lang.Object r5 = r5.e(r4)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L11
            if (r5 != r0) goto L31
            return r0
        L31:
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L11
            r5.booleanValue()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L11
            java.lang.String r4 = r3.f981b     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L11
            return r5
        L39:
            java.lang.String r5 = r3.f981b
            r4.toString()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L41:
            java.lang.String r5 = r3.f981b
            throw r4
    }
}
