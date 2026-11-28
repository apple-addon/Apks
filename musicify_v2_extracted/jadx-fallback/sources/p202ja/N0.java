package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.SearchPreferencesManager$cachedSearchNonsubUpsellCloseTime$2$initial$1", f = "SearchPreferencesManager.kt", l = {133}, m = "invokeSuspend")
public final class N0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Long>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60537a;

    public N0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            ja.N0 r0 = new ja.N0
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Long> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.N0 r0 = (p202ja.N0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f60537a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            return r6
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            ja.M0 r6 = p202ja.M0.f60526a
            r6.getClass()
            ja.E0 r6 = p202ja.M0.c()
            r3 = 0
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            O2.e$a<java.lang.Long> r3 = p202ja.M0.f60528c
            Qj.g r6 = r6.c(r3, r1)
            ja.R0 r1 = new ja.R0
            r3 = 2
            r4 = 0
            r1.<init>(r3, r4)
            Qj.b0 r3 = new Qj.b0
            r3.<init>(r6, r1)
            r5.f60537a = r2
            java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r3, r5)
            if (r5 != r0) goto L42
            return r0
        L42:
            return r5
    }
}
