package Qj;

/* JADX INFO: renamed from: Qj.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1849y implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f16255b;

    /* JADX INFO: renamed from: Qj.y$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {112, 116}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.C1849y f16258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Qj.C1849y f16259d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Qj.InterfaceC1833h f16260e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Rj.w f16261f;

        public a(Qj.C1849y r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f16258c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f16256a = r2
                int r2 = r1.f16257b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f16257b = r2
                Qj.y r2 = r1.f16258c
                r0 = 0
                java.lang.Object r1 = r2.collect(r0, r1)
                return r1
        }
    }

    public C1849y(Qj.InterfaceC1832g r1, p308oi.p r2) {
            r0 = this;
            r0.<init>()
            gi.i r2 = (p150gi.i) r2
            r0.f16254a = r2
            r0.f16255b = r1
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r5 = this;
            boolean r0 = r7 instanceof Qj.C1849y.a
            if (r0 == 0) goto L13
            r0 = r7
            Qj.y$a r0 = (Qj.C1849y.a) r0
            int r1 = r0.f16257b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16257b = r1
            goto L18
        L13:
            Qj.y$a r0 = new Qj.y$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f16256a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16257b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r7)
            goto L72
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            Rj.w r5 = r0.f16261f
            Qj.h r6 = r0.f16260e
            Qj.y r2 = r0.f16259d
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L3c
            goto L5d
        L3c:
            r6 = move-exception
            goto L77
        L3e:
            p020ai.r.b(r7)
            Rj.w r7 = new Rj.w
            ei.e r2 = r0.getContext()
            r7.<init>(r6, r2)
            gi.i r2 = r5.f16254a     // Catch: java.lang.Throwable -> L75
            r0.f16259d = r5     // Catch: java.lang.Throwable -> L75
            r0.f16260e = r6     // Catch: java.lang.Throwable -> L75
            r0.f16261f = r7     // Catch: java.lang.Throwable -> L75
            r0.f16257b = r4     // Catch: java.lang.Throwable -> L75
            java.lang.Object r2 = r2.invoke(r7, r0)     // Catch: java.lang.Throwable -> L75
            if (r2 != r1) goto L5b
            goto L71
        L5b:
            r2 = r5
            r5 = r7
        L5d:
            r5.releaseIntercepted()
            Qj.g r5 = r2.f16255b
            r7 = 0
            r0.f16259d = r7
            r0.f16260e = r7
            r0.f16261f = r7
            r0.f16257b = r3
            java.lang.Object r5 = r5.collect(r6, r0)
            if (r5 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L75:
            r6 = move-exception
            r5 = r7
        L77:
            r5.releaseIntercepted()
            throw r6
    }
}
