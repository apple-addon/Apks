package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.session.SessionWorkerKt$runSession$3", f = "SessionWorker.kt", l = {201, 205}, m = "invokeSuspend", v = 1)
public final class w extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Throwable f60125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f60126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.A f60127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p195j3.AbstractC5090j f60128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f60129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.U0 f60130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p195j3.G f60131g;

    public w(p506z0.A r1, p195j3.AbstractC5090j r2, android.content.Context r3, p506z0.U0 r4, p195j3.G r5, kotlin.coroutines.Continuation r6) {
            r0 = this;
            r0.f60127c = r1
            r0.f60128d = r2
            r0.f60129e = r3
            r0.f60130f = r4
            r0.f60131g = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            j3.w r0 = new j3.w
            z0.U0 r4 = r7.f60130f
            z0.A r1 = r7.f60127c
            j3.j r2 = r7.f60128d
            android.content.Context r3 = r7.f60129e
            j3.G r5 = r7.f60131g
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j3.w r0 = (p195j3.w) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f60126b
            r2 = 1
            android.content.Context r3 = r6.f60129e
            j3.j r4 = r6.f60128d
            r5 = 2
            if (r1 == 0) goto L24
            if (r1 == r2) goto L1e
            if (r1 != r5) goto L16
            java.lang.Throwable r0 = r6.f60125a
            p020ai.r.b(r7)
            goto L53
        L16:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1e:
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            goto L5a
        L22:
            r7 = move-exception
            goto L3b
        L24:
            p020ai.r.b(r7)
            z0.A r7 = r6.f60127c     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            H0.h r1 = r4.f(r3)     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            r7.c(r1)     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            z0.U0 r7 = r6.f60130f     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            r6.f60126b = r2     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            java.lang.Object r6 = r7.P(r6)     // Catch: java.lang.Throwable -> L22 java.util.concurrent.CancellationException -> L5a
            if (r6 != r0) goto L5a
            goto L51
        L3b:
            r6.f60125a = r7
            r6.f60126b = r5
            java.util.concurrent.atomic.AtomicBoolean r1 = r4.f60084c
            r1.set(r2)
            kotlin.Unit r1 = r4.c(r3, r7)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L4d
            goto L4f
        L4d:
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L4f:
            if (r1 != r0) goto L52
        L51:
            return r0
        L52:
            r0 = r7
        L53:
            j3.G r6 = r6.f60131g
            java.lang.String r7 = "Error in recomposition coroutine"
            Nj.H.c(r6, r7, r0)
        L5a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
