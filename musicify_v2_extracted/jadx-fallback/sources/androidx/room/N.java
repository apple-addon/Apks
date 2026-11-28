package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$refreshInvalidationAsync$3", f = "InvalidationTracker.kt", l = {389}, m = "invokeSuspend")
public final class N extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.room.I f33671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Sa.C2144s f33672c;

    public N(androidx.room.I r1, Sa.C2144s r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f33671b = r1
            r0.f33672c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.room.N r2 = new androidx.room.N
            androidx.room.I r0 = r1.f33671b
            Sa.s r1 = r1.f33672c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.room.N r0 = (androidx.room.N) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f33670a
            Sa.s r2 = r4.f33672c
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 != r3) goto L11
            p020ai.r.b(r5)     // Catch: java.lang.Throwable -> Lf
            goto L27
        Lf:
            r4 = move-exception
            goto L2f
        L11:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L19:
            p020ai.r.b(r5)
            androidx.room.I r5 = r4.f33671b     // Catch: java.lang.Throwable -> Lf
            r4.f33670a = r3     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r5 = androidx.room.I.b(r5, r4)     // Catch: java.lang.Throwable -> Lf
            if (r5 != r0) goto L27
            return r0
        L27:
            java.util.Set r5 = (java.util.Set) r5     // Catch: java.lang.Throwable -> Lf
            r2.invoke()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L2f:
            r2.invoke()
            throw r4
    }
}
