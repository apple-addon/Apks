package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.PreferencesManagerBridge$getString$1", f = "PreferencesManagerBridge.kt", l = {159}, m = "invokeSuspend")
public final class G0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O2.e.a<java.lang.String> f60470b;

    public G0(O2.e.a r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f60470b = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            ja.G0 r0 = new ja.G0
            O2.e$a<java.lang.String> r1 = r1.f60470b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super java.lang.String> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            ja.G0 r0 = (p202ja.G0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f60469a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L32
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            ja.I0 r4 = p202ja.I0.f60480a
            r4.getClass()
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r4 = r4.e()
            r3.f60469a = r2
            O2.e$a<java.lang.String> r1 = r3.f60470b
            java.lang.Object r4 = r4.f(r1, r3)
            if (r4 != r0) goto L32
            return r0
        L32:
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L38
            r3 = 0
            return r3
        L38:
            return r4
    }
}
