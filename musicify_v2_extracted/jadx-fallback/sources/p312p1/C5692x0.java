package p312p1;

/* JADX INFO: renamed from: p1.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1", f = "GlobalSnapshotManager.android.kt", l = {64}, m = "invokeSuspend", v = 1)
public final class C5692x0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Pj.v f68052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Pj.j f68053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Pj.c f68055d;

    public C5692x0(Pj.c r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f68055d = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            p1.x0 r1 = new p1.x0
            Pj.c r0 = r0.f68055d
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p1.x0 r0 = (p312p1.C5692x0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f68054c
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            Pj.j r1 = r6.f68053b
            Pj.v r3 = r6.f68052a
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L11
            goto L33
        L11:
            r6 = move-exception
            goto L6c
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            p020ai.r.b(r7)
            Pj.c r3 = r6.f68055d
            Pj.c$a r7 = new Pj.c$a     // Catch: java.lang.Throwable -> L11
            r7.<init>(r3)     // Catch: java.lang.Throwable -> L11
            r1 = r7
        L26:
            r6.f68052a = r3     // Catch: java.lang.Throwable -> L11
            r6.f68053b = r1     // Catch: java.lang.Throwable -> L11
            r6.f68054c = r2     // Catch: java.lang.Throwable -> L11
            java.lang.Object r7 = r1.a(r6)     // Catch: java.lang.Throwable -> L11
            if (r7 != r0) goto L33
            return r0
        L33:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L11
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L11
            if (r7 == 0) goto L63
            java.lang.Object r7 = r1.next()     // Catch: java.lang.Throwable -> L11
            kotlin.Unit r7 = (kotlin.Unit) r7     // Catch: java.lang.Throwable -> L11
            java.util.concurrent.atomic.AtomicBoolean r7 = p312p1.C5694y0.f68059b     // Catch: java.lang.Throwable -> L11
            r4 = 0
            r7.set(r4)     // Catch: java.lang.Throwable -> L11
            java.lang.Object r7 = M0.n.f11908c     // Catch: java.lang.Throwable -> L11
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L11
            M0.a r5 = M0.n.f11915j     // Catch: java.lang.Throwable -> L58
            F.L<M0.w> r5 = r5.f11869h     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L5a
            boolean r5 = r5.c()     // Catch: java.lang.Throwable -> L58
            if (r5 != r2) goto L5a
            r4 = r2
            goto L5a
        L58:
            r6 = move-exception
            goto L61
        L5a:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L11
            if (r4 == 0) goto L26
            M0.n.a()     // Catch: java.lang.Throwable -> L11
            goto L26
        L61:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L11
            throw r6     // Catch: java.lang.Throwable -> L11
        L63:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L11
            r6 = 0
            r3.a(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L6c:
            throw r6     // Catch: java.lang.Throwable -> L6d
        L6d:
            r7 = move-exception
            Ij.b.c(r3, r6)
            throw r7
    }
}
