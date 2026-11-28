package X6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.account.AccountCoordinator$signIn$3", f = "AccountCoordinator.kt", l = {224}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.c f25858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25859b;

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            X6.c r0 = new X6.c
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            X6.c r0 = (X6.c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f25859b
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            Zj.c r3 = r3.f25858a
            p020ai.r.b(r4)
            goto L28
        Lf:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L17:
            p020ai.r.b(r4)
            Zj.c r4 = X6.e.f25869g
            r3.f25858a = r4
            r3.f25859b = r2
            java.lang.Object r3 = r4.a(r3)
            if (r3 != r0) goto L27
            return r0
        L27:
            r3 = r4
        L28:
            r4 = 0
            X6.e.f25870h = r4     // Catch: java.lang.Throwable -> L33
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L33
            r3.b(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L33:
            r0 = move-exception
            r3.b(r4)
            throw r0
    }
}
