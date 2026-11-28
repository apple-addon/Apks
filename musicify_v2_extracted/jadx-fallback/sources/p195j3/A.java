package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.session.SessionWorkerKt$runSession$effectExceptionHandler$1$1", f = "SessionWorker.kt", l = {185}, m = "invokeSuspend", v = 1)
public final class A extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p195j3.AbstractC5090j f60002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f60003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Throwable f60004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p195j3.G f60005e;

    public A(p195j3.AbstractC5090j r1, android.content.Context r2, java.lang.Throwable r3, p195j3.G r4, kotlin.coroutines.Continuation<? super p195j3.A> r5) {
            r0 = this;
            r0.f60002b = r1
            r0.f60003c = r2
            r0.f60004d = r3
            r0.f60005e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            j3.A r0 = new j3.A
            java.lang.Throwable r3 = r6.f60004d
            j3.G r4 = r6.f60005e
            j3.j r1 = r6.f60002b
            android.content.Context r2 = r6.f60003c
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j3.A r0 = (p195j3.A) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f60001a
            r2 = 1
            java.lang.Throwable r3 = r4.f60004d
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            p020ai.r.b(r5)
            goto L31
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L17:
            p020ai.r.b(r5)
            r4.f60001a = r2
            j3.j r5 = r4.f60002b
            java.util.concurrent.atomic.AtomicBoolean r1 = r5.f60084c
            r1.set(r2)
            android.content.Context r1 = r4.f60003c
            kotlin.Unit r5 = r5.c(r1, r3)
            if (r5 != r0) goto L2c
            goto L2e
        L2c:
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L2e:
            if (r5 != r0) goto L31
            return r0
        L31:
            j3.G r4 = r4.f60005e
            java.lang.String r5 = "Error in composition effect coroutine"
            Nj.H.c(r4, r5, r3)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
