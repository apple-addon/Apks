package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.lifecycle.BlockRunner$cancel$1", f = "CoroutineLiveData.kt", l = {182}, m = "invokeSuspend", v = 1)
public final class C2903a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C2905c<java.lang.Object> f31522b;

    public C2903a(androidx.lifecycle.C2905c<java.lang.Object> r1, kotlin.coroutines.Continuation<? super androidx.lifecycle.C2903a> r2) {
            r0 = this;
            r0.f31522b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            androidx.lifecycle.a r1 = new androidx.lifecycle.a
            androidx.lifecycle.c<java.lang.Object> r0 = r0.f31522b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.lifecycle.a r0 = (androidx.lifecycle.C2903a) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f31521a
            r2 = 1
            androidx.lifecycle.c<java.lang.Object> r3 = r6.f31522b
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            p020ai.r.b(r7)
            goto L25
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            p020ai.r.b(r7)
            long r4 = r3.f31531c
            r6.f31521a = r2
            java.lang.Object r6 = Nj.S.b(r4, r6)
            if (r6 != r0) goto L25
            return r0
        L25:
            androidx.lifecycle.CoroutineLiveData<T> r6 = r3.f31529a
            boolean r6 = r6.hasActiveObservers()
            if (r6 != 0) goto L37
            Nj.J0 r6 = r3.f31534f
            r7 = 0
            if (r6 == 0) goto L35
            r6.a(r7)
        L35:
            r3.f31534f = r7
        L37:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
