package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.SingleRunner$runInIsolation$2", f = "SingleRunner.kt", l = {53, 59, 61, 61}, m = "invokeSuspend")
public final class v0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f21121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T4.r0 f21122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f21124e;

    public v0(T4.r0 r1, int r2, p308oi.l<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super T4.v0> r4) {
            r0 = this;
            r0.f21122c = r1
            r0.f21123d = r2
            gi.i r3 = (p150gi.i) r3
            r0.f21124e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            T4.v0 r0 = new T4.v0
            gi.i r1 = r3.f21124e
            T4.r0 r2 = r3.f21122c
            int r3 = r3.f21123d
            r0.<init>(r2, r3, r1, r5)
            r0.f21121b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            T4.v0 r0 = (T4.v0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f21120a
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            T4.r0 r6 = r8.f21122c
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L34
            if (r1 == r4) goto L2a
            if (r1 == r3) goto L25
            if (r1 == r2) goto L1c
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1c:
            java.lang.Object r8 = r8.f21121b
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            p020ai.r.b(r9)
            goto L94
        L25:
            p020ai.r.b(r9)
            goto L95
        L2a:
            java.lang.Object r1 = r8.f21121b
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L32
            goto L78
        L32:
            r9 = move-exception
            goto L86
        L34:
            java.lang.Object r1 = r8.f21121b
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            p020ai.r.b(r9)
            goto L63
        L3c:
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f21121b
            Nj.G r9 = (Nj.G) r9
            ei.e r9 = r9.getCoroutineContext()
            Nj.r0$a r1 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r9 = r9.get(r1)
            if (r9 == 0) goto L98
            Nj.r0 r9 = (Nj.InterfaceC1721r0) r9
            T4.r0$b r1 = r6.f21060a
            r8.f21121b = r9
            r8.f21120a = r5
            int r5 = r8.f21123d
            java.lang.Object r1 = r1.b(r5, r9, r8)
            if (r1 != r0) goto L60
            goto L92
        L60:
            r7 = r1
            r1 = r9
            r9 = r7
        L63:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L95
            gi.i r9 = r8.f21124e     // Catch: java.lang.Throwable -> L32
            r8.f21121b = r1     // Catch: java.lang.Throwable -> L32
            r8.f21120a = r4     // Catch: java.lang.Throwable -> L32
            java.lang.Object r9 = r9.invoke(r8)     // Catch: java.lang.Throwable -> L32
            if (r9 != r0) goto L78
            goto L92
        L78:
            T4.r0$b r9 = r6.f21060a
            r2 = 0
            r8.f21121b = r2
            r8.f21120a = r3
            java.lang.Object r8 = r9.a(r1, r8)
            if (r8 != r0) goto L95
            goto L92
        L86:
            T4.r0$b r3 = r6.f21060a
            r8.f21121b = r9
            r8.f21120a = r2
            java.lang.Object r8 = r3.a(r1, r8)
            if (r8 != r0) goto L93
        L92:
            return r0
        L93:
            r8 = r9
        L94:
            throw r8
        L95:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L98:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Internal error. coroutineScope should've created a job."
            r8.<init>(r9)
            throw r8
    }
}
