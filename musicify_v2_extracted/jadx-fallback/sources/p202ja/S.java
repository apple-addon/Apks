package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.EncryptedTokenStore$writeSuspending$3", f = "EncryptedTokenStore.kt", l = {}, m = "invokeSuspend")
public final class S extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f60552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f60553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f60554d;

    public S(java.lang.String r1, byte[] r2, byte[] r3, kotlin.coroutines.Continuation<? super p202ja.S> r4) {
            r0 = this;
            r0.f60552b = r1
            r0.f60553c = r2
            r0.f60554d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            ja.S r0 = new ja.S
            byte[] r1 = r3.f60553c
            byte[] r2 = r3.f60554d
            java.lang.String r3 = r3.f60552b
            r0.<init>(r3, r1, r2, r5)
            r0.f60551a = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O2.a r1 = (O2.a) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.S r0 = (p202ja.S) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f60551a
            O2.a r5 = (O2.a) r5
            ja.T r0 = p202ja.T.f60556a
            r0.getClass()
            java.lang.String r0 = r4.f60552b
            O2.e$a r1 = p202ja.T.a(r0)
            byte[] r2 = r4.f60553c
            r3 = 0
            java.lang.String r2 = android.util.Base64.encodeToString(r2, r3)
            r5.getClass()
            r5.i(r1, r2)
            O2.e$a r0 = p202ja.T.d(r0)
            byte[] r4 = r4.f60554d
            java.lang.String r4 = android.util.Base64.encodeToString(r4, r3)
            r5.i(r0, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
