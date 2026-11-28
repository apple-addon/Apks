package p116f5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.coroutines.ConnectionPoolImpl$acquireWithTimeout$2", f = "ConnectionPoolImpl.kt", l = {171}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.F f57903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p116f5.e> f57905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p116f5.h f57906d;

    public c(kotlin.jvm.internal.F<p116f5.e> r1, p116f5.h r2, kotlin.coroutines.Continuation<? super p116f5.c> r3) {
            r0 = this;
            r0.f57905c = r1
            r0.f57906d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            f5.c r2 = new f5.c
            kotlin.jvm.internal.F<f5.e> r0 = r1.f57905c
            f5.h r1 = r1.f57906d
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            f5.c r0 = (p116f5.c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f57904b
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.jvm.internal.F r4 = r4.f57903a
            p020ai.r.b(r5)
            goto L2c
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L17:
            p020ai.r.b(r5)
            kotlin.jvm.internal.F<f5.e> r5 = r4.f57905c
            r4.f57903a = r5
            r4.f57904b = r2
            f5.h r1 = r4.f57906d
            java.lang.Object r4 = r1.a(r4)
            if (r4 != r0) goto L29
            return r0
        L29:
            r3 = r5
            r5 = r4
            r4 = r3
        L2c:
            r4.f62969a = r5
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
