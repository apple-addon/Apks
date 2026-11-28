package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.session.SessionWorkerKt$runSession$6$1", f = "SessionWorker.kt", l = {253}, m = "invokeSuspend", v = 1)
public final class z extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p195j3.C5088h f60154b;

    public z(p195j3.C5088h r1, kotlin.coroutines.Continuation<? super p195j3.z> r2) {
            r0 = this;
            r0.f60154b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            j3.z r1 = new j3.z
            j3.h r0 = r0.f60154b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j3.z r0 = (p195j3.z) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f60153a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L2e
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            r4.f60153a = r2
            j3.h r5 = r4.f60154b
            r5.getClass()
            j3.g r1 = new j3.g
            r2 = 0
            r1.<init>(r5, r2)
            long r2 = r5.f60069d
            java.lang.Object r4 = Nj.S0.d(r2, r1, r4)
            if (r4 != r0) goto L2e
            return r0
        L2e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
