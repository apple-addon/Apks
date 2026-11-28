package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.WorkerWrapper$runWorker$result$1", f = "WorkerWrapper.kt", l = {300, 311}, m = "invokeSuspend")
public final class n0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super androidx.work.c.a>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N5.j0 f13092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.work.c f13093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.utils.u f13094d;

    public n0(N5.j0 r1, androidx.work.c r2, androidx.work.impl.utils.u r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f13092b = r1
            r0.f13093c = r2
            r0.f13094d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            N5.n0 r3 = new N5.n0
            androidx.work.c r0 = r2.f13093c
            androidx.work.impl.utils.u r1 = r2.f13094d
            N5.j0 r2 = r2.f13092b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super androidx.work.c.a> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            N5.n0 r0 = (N5.n0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f13091a
            N5.j0 r2 = r10.f13092b
            androidx.work.c r4 = r10.f13093c
            r9 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r9) goto L14
            p020ai.r.b(r11)
            return r11
        L14:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1c:
            p020ai.r.b(r11)
            goto L5a
        L20:
            p020ai.r.b(r11)
            U5.z r5 = r2.f13051a
            V5.c r11 = r2.f13055e
            r10.f13091a = r3
            int r1 = androidx.work.impl.utils.s.f34123a
            boolean r1 = r5.f22184q
            if (r1 == 0) goto L55
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r1 < r3) goto L36
            goto L55
        L36:
            java.lang.String r1 = "getMainThreadExecutor(...)"
            V5.c$a r11 = r11.f23502d
            kotlin.jvm.internal.l.f(r11, r1)
            Nj.C r11 = Ei.N.d(r11)
            androidx.work.impl.utils.r r3 = new androidx.work.impl.utils.r
            androidx.work.impl.utils.u r6 = r10.f13094d
            android.content.Context r7 = r2.f13052b
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            java.lang.Object r11 = Nj.C1699g.f(r11, r3, r10)
            if (r11 != r0) goto L52
            goto L57
        L52:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            goto L57
        L55:
            kotlin.Unit r11 = kotlin.Unit.f62964a
        L57:
            if (r11 != r0) goto L5a
            goto L74
        L5a:
            int r11 = N5.p0.f13110a
            M5.r r11 = M5.r.a()
            r11.getClass()
            Zf.q r11 = r4.startWork()
            java.lang.String r1 = "startWork(...)"
            kotlin.jvm.internal.l.f(r11, r1)
            r10.f13091a = r9
            java.lang.Object r10 = N5.p0.a(r11, r4, r10)
            if (r10 != r0) goto L75
        L74:
            return r0
        L75:
            return r10
    }
}
