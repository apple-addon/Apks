package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.lifecycle.BlockRunner$maybeRun$1", f = "CoroutineLiveData.kt", l = {170}, m = "invokeSuspend", v = 1)
public final class C2904b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f31527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C2905c<java.lang.Object> f31528c;

    public C2904b(androidx.lifecycle.C2905c<java.lang.Object> r1, kotlin.coroutines.Continuation<? super androidx.lifecycle.C2904b> r2) {
            r0 = this;
            r0.f31528c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.lifecycle.b r0 = new androidx.lifecycle.b
            androidx.lifecycle.c<java.lang.Object> r1 = r1.f31528c
            r0.<init>(r1, r3)
            r0.f31527b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.lifecycle.b r0 = (androidx.lifecycle.C2904b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f31526a
            r2 = 1
            androidx.lifecycle.c<java.lang.Object> r3 = r5.f31528c
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            p020ai.r.b(r6)
            goto L34
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L17:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f31527b
            Nj.G r6 = (Nj.G) r6
            androidx.lifecycle.J r1 = new androidx.lifecycle.J
            androidx.lifecycle.CoroutineLiveData<T> r4 = r3.f31529a
            ei.e r6 = r6.getCoroutineContext()
            r1.<init>(r4, r6)
            oi.p<androidx.lifecycle.I<T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r6 = r3.f31530b
            r5.f31526a = r2
            java.lang.Object r5 = r6.invoke(r1, r5)
            if (r5 != r0) goto L34
            return r0
        L34:
            I.s0 r5 = r3.f31533e
            r5.invoke()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
