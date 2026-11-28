package Qj;

/* JADX INFO: renamed from: Qj.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1847w implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f16235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16236b;

    /* JADX INFO: renamed from: Qj.w$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {110, 118}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.C1847w f16239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Object f16240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Qj.InterfaceC1833h f16241e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public kotlin.jvm.internal.B f16242f;

        public a(Qj.C1847w r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f16239c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f16237a = r2
                int r2 = r1.f16238b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f16238b = r2
                Qj.w r2 = r1.f16239c
                r0 = 0
                java.lang.Object r1 = r2.collect(r0, r1)
                return r1
        }
    }

    public C1847w(Qj.InterfaceC1832g r1, p308oi.p r2) {
            r0 = this;
            r0.<init>()
            r0.f16235a = r1
            gi.i r2 = (p150gi.i) r2
            r0.f16236b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r5 = this;
            boolean r0 = r7 instanceof Qj.C1847w.a
            if (r0 == 0) goto L13
            r0 = r7
            Qj.w$a r0 = (Qj.C1847w.a) r0
            int r1 = r0.f16238b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16238b = r1
            goto L18
        L13:
            Qj.w$a r0 = new Qj.w$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f16237a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16238b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.f16240d
            Rj.w r5 = (Rj.w) r5
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L2e
            goto L85
        L2e:
            r6 = move-exception
            goto L89
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.jvm.internal.B r5 = r0.f16242f
            Qj.h r6 = r0.f16241e
            java.lang.Object r2 = r0.f16240d
            Qj.w r2 = (Qj.C1847w) r2
            p020ai.r.b(r7)
            goto L66
        L44:
            p020ai.r.b(r7)
            kotlin.jvm.internal.B r7 = new kotlin.jvm.internal.B
            r7.<init>()
            r7.f62965a = r4
            Qj.x r2 = new Qj.x
            r2.<init>(r7, r6)
            r0.f16240d = r5
            r0.f16241e = r6
            r0.f16242f = r7
            r0.f16238b = r4
            Qj.g r4 = r5.f16235a
            java.lang.Object r2 = r4.collect(r2, r0)
            if (r2 != r1) goto L64
            goto L84
        L64:
            r2 = r5
            r5 = r7
        L66:
            boolean r5 = r5.f62965a
            if (r5 == 0) goto L8d
            Rj.w r5 = new Rj.w
            ei.e r7 = r0.getContext()
            r5.<init>(r6, r7)
            gi.i r6 = r2.f16236b     // Catch: java.lang.Throwable -> L2e
            r0.f16240d = r5     // Catch: java.lang.Throwable -> L2e
            r7 = 0
            r0.f16241e = r7     // Catch: java.lang.Throwable -> L2e
            r0.f16242f = r7     // Catch: java.lang.Throwable -> L2e
            r0.f16238b = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r6 = r6.invoke(r5, r0)     // Catch: java.lang.Throwable -> L2e
            if (r6 != r1) goto L85
        L84:
            return r1
        L85:
            r5.releaseIntercepted()
            goto L8d
        L89:
            r5.releaseIntercepted()
            throw r6
        L8d:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
