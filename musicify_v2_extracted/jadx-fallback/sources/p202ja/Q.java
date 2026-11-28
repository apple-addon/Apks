package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.EncryptedTokenStore$writeSuspending$2", f = "EncryptedTokenStore.kt", l = {}, m = "invokeSuspend")
public final class Q extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f60548b;

    public Q(java.lang.String r1, kotlin.coroutines.Continuation<? super p202ja.Q> r2) {
            r0 = this;
            r0.f60548b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            ja.Q r0 = new ja.Q
            java.lang.String r1 = r1.f60548b
            r0.<init>(r1, r3)
            r0.f60547a = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O2.a r1 = (O2.a) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.Q r0 = (p202ja.Q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.lang.Object r2 = r1.f60547a
            O2.a r2 = (O2.a) r2
            ja.T r0 = p202ja.T.f60556a
            r0.getClass()
            java.lang.String r1 = r1.f60548b
            O2.e$a r0 = p202ja.T.a(r1)
            r2.g(r0)
            O2.e$a r1 = p202ja.T.d(r1)
            r2.g(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
