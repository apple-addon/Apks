package O2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", f = "PreferenceDataStoreFactory.kt", l = {94}, m = "invokeSuspend")
public final class b extends p150gi.i implements p308oi.p<O2.e, kotlin.coroutines.Continuation<? super O2.e>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<O2.e, kotlin.coroutines.Continuation<? super O2.e>, java.lang.Object> f14419c;

    public b(p308oi.p<? super O2.e, ? super kotlin.coroutines.Continuation<? super O2.e>, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<? super O2.b> r2) {
            r0 = this;
            r0.f14419c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            O2.b r0 = new O2.b
            oi.p<O2.e, kotlin.coroutines.Continuation<? super O2.e>, java.lang.Object> r1 = r1.f14419c
            r0.<init>(r1, r3)
            r0.f14418b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O2.e r1, kotlin.coroutines.Continuation<? super O2.e> r2) {
            r0 = this;
            O2.e r1 = (O2.e) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O2.b r0 = (O2.b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f14417a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L27
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f14418b
            O2.e r4 = (O2.e) r4
            r3.f14417a = r2
            oi.p<O2.e, kotlin.coroutines.Continuation<? super O2.e>, java.lang.Object> r1 = r3.f14419c
            java.lang.Object r4 = r1.invoke(r4, r3)
            if (r4 != r0) goto L27
            return r0
        L27:
            O2.e r4 = (O2.e) r4
            java.lang.String r3 = "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences"
            kotlin.jvm.internal.l.e(r4, r3)
            r3 = r4
            O2.a r3 = (O2.a) r3
            G5.m r3 = r3.f14415b
            java.lang.Object r3 = r3.f5051a
            java.util.concurrent.atomic.AtomicBoolean r3 = (java.util.concurrent.atomic.AtomicBoolean) r3
            r3.set(r2)
            return r4
    }
}
