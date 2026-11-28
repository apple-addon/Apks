package O2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", f = "Preferences.kt", l = {358}, m = "invokeSuspend")
public final class i extends p150gi.i implements p308oi.p<O2.e, kotlin.coroutines.Continuation<? super O2.e>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f14427c;

    public i(p308oi.p<? super O2.a, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<? super O2.i> r2) {
            r0 = this;
            gi.i r1 = (p150gi.i) r1
            r0.f14427c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            O2.i r0 = new O2.i
            gi.i r1 = r1.f14427c
            r0.<init>(r1, r3)
            r0.f14426b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.e r1, kotlin.coroutines.Continuation<? super O2.e> r2) {
            r0 = this;
            O2.e r1 = (O2.e) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O2.i r0 = (O2.i) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f14425a
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r3 = r3.f14426b
            O2.a r3 = (O2.a) r3
            p020ai.r.b(r4)
            return r3
        L11:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L19:
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f14426b
            O2.e r4 = (O2.e) r4
            O2.a r4 = r4.d()
            r3.f14426b = r4
            r3.f14425a = r2
            gi.i r1 = r3.f14427c
            java.lang.Object r3 = r1.invoke(r4, r3)
            if (r3 != r0) goto L31
            return r0
        L31:
            return r4
    }
}
